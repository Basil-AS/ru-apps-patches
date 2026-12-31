import unittest
from unittest.mock import patch

from select_main_ci_artifact import select, select_artifact, select_run

SOURCE = "a" * 40


def run(**changes):
    return {
        "id": 101, "run_number": 10, "head_sha": SOURCE, "head_branch": "main",
        "event": "push", "status": "completed", "conclusion": "success", **changes,
    }


def artifact(**changes):
    return {
        "id": 201, "name": f"patch-bundle-{SOURCE}", "expired": False,
        "workflow_run": {"id": 101, "head_sha": SOURCE}, **changes,
    }


class MainCiArtifactTests(unittest.TestCase):
    def test_queries_by_head_sha_instead_of_full_history(self):
        repository = "owner/repo"
        runs_path = f"repos/owner/repo/actions/workflows/ci.yml/runs?head_sha={SOURCE}&per_page=100"
        artifacts_path = f"repos/owner/repo/actions/runs/101/artifacts?name=patch-bundle-{SOURCE}&per_page=100"

        def response(path):
            if path == runs_path:
                return {"workflow_runs": [run(id=102, head_branch="dev"), run()]}
            if path == artifacts_path:
                return {"artifacts": [artifact()]}
            self.fail(f"Unexpected API request: {path}")

        with patch("select_main_ci_artifact.api_json", side_effect=response) as api_mock:
            selected_run, selected_artifact = select(repository, SOURCE)
        self.assertEqual(101, selected_run["id"])
        self.assertEqual(201, selected_artifact["id"])
        self.assertEqual([runs_path, artifacts_path], [call.args[0] for call in api_mock.call_args_list])

    def test_selects_latest_successful_main_push_deterministically(self):
        selected = select_run(
            [
                run(id=101, run_number=10),
                run(id=105, run_number=12),
                run(id=104, run_number=12),
                run(id=102, head_branch="beta", run_number=99),
            ],
            SOURCE,
        )
        self.assertEqual(105, selected["id"])

    def test_wrong_sha_branch_event_failure_or_incomplete_cannot_be_fallback(self):
        for change in ({"head_sha": "b" * 40}, {"head_branch": "dev"}, {"event": "pull_request"},
                       {"conclusion": "failure"}, {"status": "in_progress"}):
            with self.subTest(change=change), self.assertRaisesRegex(ValueError, "No successful"):
                select_run([run(**change)], SOURCE)

    def test_returns_exact_immutable_artifact_id(self):
        selected = select_artifact([artifact(id=202, name="jvm-test-results"), artifact()], SOURCE, 101)
        self.assertEqual(201, selected["id"])

    def test_wrong_name_expired_missing_and_duplicate_artifacts_are_rejected(self):
        for items in ([], [artifact(name="other")], [artifact(expired=True)], [artifact(), artifact(id=202)]):
            with self.subTest(items=items), self.assertRaisesRegex(ValueError, "exactly one"):
                select_artifact(items, SOURCE, 101)

    def test_artifact_origin_must_match_selected_run_and_commit(self):
        for origin in ({"id": 102, "head_sha": SOURCE}, {"id": 101, "head_sha": "b" * 40}):
            with self.subTest(origin=origin), self.assertRaisesRegex(ValueError, "origin"):
                select_artifact([artifact(workflow_run=origin)], SOURCE, 101)


if __name__ == "__main__":
    unittest.main()
