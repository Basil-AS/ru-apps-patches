#!/usr/bin/env python3
"""Differential Android launch diagnosis. APKs/keystores never become CI artifacts."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import re
import secrets
import subprocess
import time
import urllib.request
import zipfile

ROOT = Path(__file__).resolve().parents[1]
WORK = ROOT / 'runtime-private'
REPORT = ROOT / 'runtime-report'
MORPHE_URL = 'https://github.com/MorpheApp/morphe-desktop/releases/download/v2.6.0/morphe-desktop-2.6.0-all.jar'
MORPHE_SHA = '273abfc788ea82aaab682827c9c7d79de9366d7b9dff5d57b2bcaf94c574b8b4'
BUNDLE_URL = 'https://github.com/Basil-AS/ru-apps-patches/releases/download/v1.5.0-beta.2/patches-1.5.0-beta.2.mpp'
BUNDLE_SHA = '4819995d57f73128e3fab83b0b3f68b6addffb1c3c3a3a5a25f96082046d4ebb'
PACKAGE = 'ru.aliexpress.buyer'
PATCHES = ['Disable AppsFlyer', 'Disable analytics libraries', 'Spoof VPN status', 'Spoof VPN telemetry field']


def sha(path):
    with path.open('rb') as stream:
        return hashlib.file_digest(stream, 'sha256').hexdigest()


def payload_sha(path):
    digest = hashlib.sha256()
    with zipfile.ZipFile(path) as archive:
        for name in sorted(archive.namelist()):
            if name.upper().startswith('META-INF/') or name.endswith('/'):
                continue
            data = archive.read(name)
            digest.update(name.encode() + b'\0' + hashlib.sha256(data).digest())
    return digest.hexdigest()


def download(url, target, expected):
    if target.exists() and sha(target) == expected:
        return
    temp = target.with_suffix(target.suffix + '.download')
    with urllib.request.urlopen(url, timeout=90) as response, temp.open('wb') as stream:
        while chunk := response.read(1024 * 1024):
            stream.write(chunk)
    if sha(temp) != expected:
        raise ValueError(f'Original/tool SHA mismatch: {target.name}')
    temp.replace(target)


def command(args, *, check=True, timeout=180, log=None):
    result = subprocess.run([str(x) for x in args], cwd=ROOT, text=True, stdout=subprocess.PIPE,
                            stderr=subprocess.STDOUT, timeout=timeout)
    if log is not None:
        log.write_text(result.stdout)
    if check and result.returncode:
        raise RuntimeError(f'{Path(str(args[0])).name} failed ({result.returncode}); see private work log')
    return result


def inspect(*args, log=None):
    return command(['java', '-Xmx2g', '-cp', f'{WORK / "classes"}:{WORK / "morphe.jar"}',
                    'ApkInspection', *args], log=log)


def prepare():
    WORK.mkdir(mode=0o700, exist_ok=True)
    REPORT.mkdir(exist_ok=True)
    originals = WORK / 'originals'
    originals.mkdir(exist_ok=True)
    inventory = json.loads((ROOT / 'docs/ru/beta-apk-inputs.json').read_text())
    app = next(a for a in inventory['applications'] if a['package'] == PACKAGE)
    for part in app['parts']:
        download(part['source_url'], originals / part['file'], part['sha256'])
    download(MORPHE_URL, WORK / 'morphe.jar', MORPHE_SHA)
    download(BUNDLE_URL, WORK / 'patches.mpp', BUNDLE_SHA)
    (WORK / 'classes').mkdir(exist_ok=True)
    command(['javac', '-cp', WORK / 'morphe.jar', '-d', WORK / 'classes', ROOT / 'scripts/java/ApkInspection.java'])
    verified = inspect('verify', *sorted(originals.glob('*.apk')), log=WORK / 'original-signatures.jsonl')
    signatures = [json.loads(line) for line in verified.stdout.splitlines() if line.startswith('{')]
    assert len(signatures) == len(app['parts']) and all(s['verified'] for s in signatures)
    assert len({tuple(s['certificates']) for s in signatures}) == 1, 'Split signers differ'
    password = WORK / 'password'
    if not password.exists():
        password.write_text(secrets.token_hex(24)); password.chmod(0o600)
    key = WORK / 'ephemeral.p12'
    if not key.exists():
        command(['keytool', '-genkeypair', '-keystore', key, '-storetype', 'PKCS12',
                 '-storepass:file', password, '-keypass:file', password, '-alias', 'ru-apps-beta',
                 '-keyalg', 'RSA', '-keysize', '3072', '-validity', '7', '-dname', 'CN=Ephemeral APK launch diagnosis'])
    resigned = WORK / 'resigned-splits'; resigned.mkdir(exist_ok=True)
    for part in sorted(originals.glob('*.apk')):
        inspect('sign', part, resigned / part.name, key, password, log=WORK / (part.stem + '-signature.json'))
    inspect('merge', originals, WORK / 'merged-unsigned.apk', 'false', log=WORK / 'merge.log')
    inspect('sign', WORK / 'merged-unsigned.apk', WORK / 'merged-signed.apk', key, password,
            log=WORK / 'merged-signature.json')
    patch_args = ['java', '-Xmx4g', '-jar', WORK / 'morphe.jar', 'patch', '--exclusive', '--unsigned',
                  '--validate', '--save-original', 'OFF', '-p', WORK / 'patches.mpp',
                  '-o', WORK / 'patched-unsigned.apk', '-r', WORK / 'patch-result.json', '-t', WORK / 'patch-work']
    for patch in PATCHES:
        patch_args += ['-e', patch]
    patch_args.append(WORK / 'merged-unsigned.apk')
    result = command(patch_args, log=WORK / 'patch.log', timeout=360)
    patched = json.loads((WORK / 'patch-result.json').read_text())
    assert patched['success'] and set(patched['appliedPatches']) == set(PATCHES) and not patched['failedPatches']
    assert 'ERROR:' not in result.stdout
    inspect('sign', WORK / 'patched-unsigned.apk', WORK / 'patched-signed.apk', key, password,
            log=WORK / 'patched-signature.json')
    metadata = {'package': PACKAGE, 'version_name': app['version_name'], 'version_code': app['version_code'],
                'source_commit': os.environ.get('GITHUB_SHA'), 'morphe_sha256': MORPHE_SHA,
                'bundle_sha256': BUNDLE_SHA, 'originals': [{k: p[k] for k in ['file', 'sha256', 'split']} for p in app['parts']],
                'original_signatures': signatures,
                'merged_input_sha256': sha(WORK / 'merged-unsigned.apk'),
                'merged_payload_sha256': payload_sha(WORK / 'merged-signed.apk'),
                'patched_payload_sha256': payload_sha(WORK / 'patched-signed.apk'),
                'signing': 'Ephemeral CI certificate, shared between resigned/merged/patched cases. No user key uploaded.',
                'selected_patches': PATCHES, 'forced_version': False}
    (REPORT / 'preparation.json').write_text(json.dumps(metadata, indent=2) + '\n')
    print(json.dumps({'prepared': PACKAGE, 'version': app['version_name'], 'bundle_sha256': BUNDLE_SHA}), flush=True)


def adb(*args, check=True, timeout=120):
    return command(['adb', *args], check=check, timeout=timeout)


def sanitize(text):
    text = re.sub(r'https?://\S+', '<url>', text)
    text = re.sub(r'[\w.+-]+@[\w.-]+\.[A-Za-z]{2,}', '<email>', text)
    text = re.sub(r'eyJ[A-Za-z0-9_-]+\.[A-Za-z0-9_-]+(?:\.[A-Za-z0-9_-]+)?', '<token>', text)
    return text[:24000]


def launch_case(name, files):
    adb('shell', 'am', 'force-stop', PACKAGE, check=False)
    adb('uninstall', PACKAGE, check=False)
    install = adb('install-multiple' if len(files) > 1 else 'install', *files, check=False)
    output = {'name': name, 'install_exit_code': install.returncode, 'install_result': sanitize(install.stdout),
              'file_sha256': {Path(p).name: sha(Path(p)) for p in files}, 'checks': []}
    if install.returncode:
        output['classification'] = 'install_failed'
        return output
    resolved = adb('shell', 'cmd', 'package', 'resolve-activity', '--brief', '-a', 'android.intent.action.MAIN',
                   '-c', 'android.intent.category.LAUNCHER', PACKAGE, check=False)
    activities = [line.strip() for line in resolved.stdout.splitlines() if '/' in line and line.strip().startswith(PACKAGE)]
    if not activities:
        output.update(classification='no_launcher',resolve_activity=sanitize(resolved.stdout))
        return output
    component = activities[-1]
    output['component'] = component
    adb('logcat', '-c')
    adb('logcat', '-b', 'crash', '-c')
    for attempt in range(2):
        started = adb('shell', 'am', 'start', '-W', '-n', component, check=False)
        samples = []
        observation_started = time.monotonic()
        # The reported native SIGSEGV starts around 25 seconds after installation.
        # A 20-second check could falsely call that variant a surviving launch.
        for delay in (10, 20, 30):
            time.sleep(delay)
            pid = adb('shell', 'pidof', PACKAGE, check=False).stdout.strip()
            samples.append({'after_wait_seconds': delay,
                            'elapsed_observation_seconds': round(time.monotonic() - observation_started, 2),
                            'process_present': bool(pid)})
        crash = adb('logcat', '-b', 'crash', '-d', '-v', 'brief', check=False).stdout
        activity = adb('shell', 'dumpsys', 'activity', 'activities', check=False).stdout
        resumed = [line.strip() for line in activity.splitlines() if PACKAGE in line and ('ResumedActivity' in line or 'topResumedActivity' in line)]
        output['checks'].append({'attempt': attempt + 1, 'launch_exit_code': started.returncode,
                                 'launch_result': sanitize(started.stdout), 'samples': samples,
                                 'resumed_activity': resumed, 'crash_excerpt': sanitize(crash)})
        adb('shell', 'am', 'force-stop', PACKAGE, check=False)
    own_crash = any(PACKAGE in c['crash_excerpt'] or 'VerifyError' in c['crash_excerpt'] for c in output['checks'])
    alive = all(all(s['process_present'] for s in c['samples']) for c in output['checks'])
    output['classification'] = 'crash' if own_crash else ('process_survived' if alive else 'process_exited')
    output['functional_tested'] = False
    return output


def run():
    preparation = json.loads((REPORT / 'preparation.json').read_text())
    environment = {key: adb('shell', 'getprop', key).stdout.strip() for key in [
        'ro.build.version.release', 'ro.build.version.sdk', 'ro.product.cpu.abilist', 'ro.dalvik.vm.native.bridge']}
    cases = [('official_splits', sorted((WORK / 'originals').glob('*.apk'))),
             ('resigned_splits', sorted((WORK / 'resigned-splits').glob('*.apk'))),
             ('merged_unpatched', [WORK / 'merged-signed.apk']),
             ('beta2_patched', [WORK / 'patched-signed.apk'])]
    report = {'preparation': preparation, 'environment': environment, 'cases': [],
              'scope': 'Installation, first launch and repeat launch, each observed for at least 60 seconds in a clean emulator; no login, payment, VPN traffic or device-stability proof.'}
    for name, files in cases:
        print('LAUNCH', name, flush=True)
        result = launch_case(name, files);report['cases'].append(result)
        (REPORT / 'launches.json').write_text(json.dumps(report, indent=2) + '\n')
        print(json.dumps({'case': name, 'classification': result['classification']}), flush=True)
    states = {c['name']: c['classification'] for c in report['cases']}
    if states['official_splits'] != 'process_survived':
        verdict = 'original_did_not_survive; emulator/backend/environment limitation, patched regression not isolated'
    elif states['resigned_splits'] != 'process_survived':
        verdict = 'failure_starts_after_resigning_before_merging_or_patching'
    elif states['merged_unpatched'] != 'process_survived':
        verdict = 'failure_starts_after_split_merge_before_patching'
    elif states['beta2_patched'] != 'process_survived':
        verdict = 'failure_starts_after_beta2_patches'
    else:
        verdict = 'all_four_variants_survived_emulator_launch; user_device_failure_not_reproduced'
    report['verdict'] = verdict
    (REPORT / 'launches.json').write_text(json.dumps(report, indent=2) + '\n')
    print('DIAGNOSIS', verdict, flush=True)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('stage', choices=['prepare', 'run'])
    arguments = parser.parse_args()
    prepare() if arguments.stage == 'prepare' else run()
