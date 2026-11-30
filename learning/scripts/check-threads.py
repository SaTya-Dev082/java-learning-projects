"""Compile and check three small thread demos without timing/order guesses."""
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parents[1]
package = "com.datajpa.learning.runtime.threads"
sources = list((root / "src/main/java/com/datajpa/learning/runtime/threads").glob("*.java"))
expected = {
    "StartJoinDemo": [
        "Before start: NEW", "Task runs on: main", "After direct run: NEW",
        "Task runs on: report-worker", "After join: TERMINATED",
        "Expected: cannot start the same thread twice", "Daemon flag: true", "Daemon task ran",
    ],
    "InterruptDemo": [
        "Worker caught InterruptedException", "Status cleared by sleep: true",
        "Status restored: true", "Worker cleanup ran",
        "Worker finished after cooperative cancellation: true",
    ],
    "WorkerFailureDemo": [
        "Handler received from failing-worker: Report generation failed",
        "Main catch received worker failure: false", "Handler recorded failure: true",
        "Join completed, but job succeeded: false",
    ],
}

with tempfile.TemporaryDirectory(prefix="threads-lesson-") as output:
    subprocess.run(["javac", "--release", "21", "-encoding", "UTF-8", "-Xlint:all", "-Werror",
                    "-d", output, *map(str, sources)], check=True, timeout=30)
    for main, lines in expected.items():
        result = subprocess.run(["java", "-cp", output, f"{package}.{main}"],
                                text=True, capture_output=True, check=True, timeout=15)
        print(result.stdout, end="")
        actual = result.stdout.splitlines()
        for line in lines:
            if line not in actual:
                raise SystemExit(f"FAIL {main}: missing {line!r}")
        if result.stderr:
            raise SystemExit(f"Unexpected stderr from {main}: {result.stderr}")
        print(f"PASS: {main}")
print("All thread basics checks passed.")
