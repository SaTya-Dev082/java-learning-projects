"""Check small executor demos with process timeouts and coordinated task states."""
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parents[1]
sources = list((root / "src/main/java/com/datajpa/learning/runtime/executors").glob("*.java"))
expected = {
    "ResultsDemo": ["Callable result: Report ready", "Runnable result: null",
                    "getCause: IllegalStateException: Report failed", "Failed future isDone: true"],
    "TimeoutCancelDemo": ["After timeout, future done: false", "Cancellation accepted: true",
                          "get after cancel: CancellationException", "Worker cooperates with interruption",
                          "Worker cleanup completed"],
    "BulkTasksDemo": ["invokeAll[0]: Report A", "invokeAll[1] cause: Bad report input",
                      "invokeAny successful result: Report A"],
    "ShutdownDemo": ["Accepted task completed", "New task after shutdown: rejected",
                     "Graceful termination: true", "Saturated bounded pool: rejected",
                     "shutdownNow drained tasks: 1", "Drained future explicitly cancelled: true",
                     "After shutdownNow termination: true"],
}
with tempfile.TemporaryDirectory(prefix="executor-lesson-") as output:
    subprocess.run(["javac", "--release", "21", "-encoding", "UTF-8", "-Xlint:all", "-Werror",
                    "-d", output, *map(str, sources)], check=True, timeout=30)
    for main, lines in expected.items():
        result = subprocess.run(["java", "-cp", output, f"com.datajpa.learning.runtime.executors.{main}"],
                                capture_output=True, text=True, check=True, timeout=15)
        print(result.stdout, end="")
        for line in lines:
            if line not in result.stdout.splitlines():
                raise SystemExit(f"FAIL {main}: missing {line!r}")
        if result.stderr:
            raise SystemExit(result.stderr)
        print(f"PASS: {main}")
print("All executor checks passed.")
