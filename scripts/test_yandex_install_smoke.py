import unittest
import yandex_install_smoke as smoke


class YandexInstallSmokeTest(unittest.TestCase):
    def test_conflict_requires_exact_permission_owner_and_non_timeout_failure(self):
        expected = {'exit_code': 1, 'timeout': False, 'output':
                    'Failure [INSTALL_FAILED_DUPLICATE_PERMISSION: redeclare ' + smoke.PERMISSION +
                    ' already owned by ' + smoke.MUSIC + ']'}
        self.assertTrue(smoke.duplicate_permission(expected))
        for changed in [dict(expected, exit_code=0), dict(expected, timeout=True),
                        dict(expected, output=expected['output'].replace(smoke.PERMISSION, 'unrelated.permission')),
                        dict(expected, output=expected['output'].replace(smoke.MUSIC, 'unrelated.owner')),
                        dict(expected, output='Failure [INSTALL_FAILED_UPDATE_INCOMPATIBLE]')]:
            self.assertFalse(smoke.duplicate_permission(changed))

    def test_install_success_does_not_accept_missing_or_timed_out_confirmation(self):
        good = {'exit_code': 0, 'timeout': False, 'output': 'Performing Streamed Install\nSuccess\n'}
        self.assertTrue(smoke.success(good))
        self.assertFalse(smoke.success(dict(good, output='')))
        self.assertFalse(smoke.success(dict(good, timeout=True)))
        self.assertFalse(smoke.success(dict(good, exit_code=1)))

    def test_export_redacts_context_values_and_detects_actual_native_process_marker(self):
        raw = 'https://example.test/?secret=1 person@example.test token=secret android_id=abc /data/app/private/base.apk'
        safe = smoke.sanitized(raw)
        for value in ['https://', 'person@', 'secret', 'android_id=abc', '/data/app/']:
            self.assertNotIn(value, safe)
        self.assertFalse(smoke.crash_indicators('Unrelated failure mentions ' + smoke.WEATHER)['weather_named'])
        self.assertTrue(smoke.crash_indicators('Process: ' + smoke.WEATHER + ', PID: 123')['weather_named'])
        native = smoke.crash_indicators('pid: 123 >>> ' + smoke.WEATHER + ' <<<\nsignal 11 (SIGSEGV), libnative.so')
        self.assertTrue(native['weather_named'])
        self.assertEqual(native['signals'], ['SIGSEGV'])


if __name__ == '__main__':
    unittest.main()
