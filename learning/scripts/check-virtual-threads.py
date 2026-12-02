"""Compile for Java 21, verify virtual-thread identity, limits and cooperative cancellation."""
from pathlib import Path
import subprocess
import tempfile
root = Path(__file__).resolve().parents[1]
sources = list((root / 'src/main/java/com/datajpa/learning/runtime/virtualthreads').glob('*.java'))
expected = {
    'VirtualThreadDemo': ['Virtual: true', 'Before start: NEW', 'Daemon: true', 'Named task: report-task', 'After join: TERMINATED'],
    'LimitedTasksDemo': ['Peak permitted tasks: 2', 'Permits restored: 2'] + [f'Report {i}' for i in range(6)],
    'CancellationDemo': ['Cancellation accepted: true', 'Virtual task cooperated with interrupt', 'Cleanup confirmed'],
}
with tempfile.TemporaryDirectory(prefix='virtual-threads-') as output:
    subprocess.run(['javac', '--release', '21', '-Xlint:all', '-Werror', '-d', output, *map(str, sources)], check=True, timeout=30)
    for main, lines in expected.items():
        result = subprocess.run(['java', '-cp', output, f'com.datajpa.learning.runtime.virtualthreads.{main}'],
                                capture_output=True, text=True, check=True, timeout=15)
        print(result.stdout, end='')
        assert all(line in result.stdout.splitlines() for line in lines), main
        assert not result.stderr, result.stderr
        print(f'PASS: {main}')
