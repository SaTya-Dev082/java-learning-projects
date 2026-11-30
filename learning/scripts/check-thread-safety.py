"""Verify small thread-safety demos; fail fast on deadlocks or unexpected worker failures."""
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parents[1]
package = "com.datajpa.learning.runtime.safety"
sources = list((root / "src/main/java/com/datajpa/learning/runtime/safety").glob("*.java"))
expected = {
    "CounterDemo": ["Volatile read/modify/write: expected 2, actual 1",
                    "Different locks: expected 2, actual 1", "Same shared lock: 2000"],
    "InventoryDemo": ["One shared inventory: accepted=10, rejected=6, stock=0",
                      "Invalid quantity rejected; stock unchanged", "Independent inventory objects both approve: true"],
    "AtomicMapDemo": ["Atomic counter: 2000", "getAndIncrement returned=2000; after addAndGet(5)=2006",
                      "CAS success=true; stale CAS=false; stock=7",
                      "Separate atomic check/update: limit=1, actual=2",
                      "Concurrent map compute: accepted=10, rejected=6, stock=0"],
    "VolatileStopDemo": ["Worker observed volatile stop flag", "Worker finished: true"],
    "LockOrderDemo": ["Consistent lock order completed: 400"],
}
with tempfile.TemporaryDirectory(prefix="thread-safety-") as output:
    subprocess.run(["javac", "--release", "21", "-encoding", "UTF-8", "-Xlint:all", "-Werror",
                    "-d", output, *map(str, sources)], check=True, timeout=30)
    for main, lines in expected.items():
        result = subprocess.run(["java", "-cp", output, f"{package}.{main}"],
                                capture_output=True, text=True, check=True, timeout=15)
        print(result.stdout, end="")
        for line in lines:
            if line not in result.stdout.splitlines():
                raise SystemExit(f"FAIL {main}: missing {line!r}")
        if result.stderr:
            raise SystemExit(result.stderr)
        print(f"PASS: {main}")
print("All shared-state thread-safety checks passed.")
