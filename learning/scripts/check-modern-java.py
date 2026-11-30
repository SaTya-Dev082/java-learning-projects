"""Verify all six Modern Java sections and isolated expected compile errors."""
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parents[1]
package = "com.datajpa.learning.modern"
sources = list((root / "src/main/java/com/datajpa/learning/modern").glob("*.java"))
sources += list((root / "src/test/java/com/datajpa/learning/modern").glob("*.java"))

with tempfile.TemporaryDirectory(prefix="modern-java-checks-") as temporary:
    output = Path(temporary)
    subprocess.run(["javac", "--release", "21", "-encoding", "UTF-8", "-Xlint:all", "-Werror",
                    "-d", str(output), *map(str, sources)], check=True)
    for main in ["ModernJavaDemo", "ModernJavaChecks"]:
        subprocess.run(["java", "-cp", str(output), f"{package}.{main}"], check=True)

    snippets = {
        "MissingReturn": 'Predicate<Integer> p = n -> { n.toString(); };',
        "WrongReturn": 'Predicate<Integer> p = n -> { return n; };',
        "ReassignedCapture": 'void test() { int min = 5; Predicate<Integer> p = n -> n > min; min = 10; }',
        "MissingTarget": 'void test() { var p = n -> n; }',
        "WrongBoundReference": 'void test() { String text = "A"; Function<String, Integer> f = text::length; }',
        "CheckedException": 'Function<Path, String> f = p -> Files.readString(p);',
        "NotFunctional": 'interface Two { void a(); void b(); } Two f = () -> {};',
        "ExtendRecord": 'static class Child extends ProductSummary { Child() { super("A", "A"); } }',
        "RecordInstanceField": 'record Value(int n) { private int extra; }',
        "CompactFieldAssignment": 'record Value(int n) { Value { this.n = n; } }',
    }
    for name, body in snippets.items():
        source = output / f"{name}.java"
        source.write_text(f"import java.util.function.*; import java.nio.file.*; import {package}.*;\nclass {name} {{ {body} }}\n")
        result = subprocess.run(["javac", "--release", "21", "-cp", str(output), "-d", str(output), str(source)],
                                capture_output=True, text=True)
        if result.returncode == 0:
            raise SystemExit(f"FAIL: expected compiler rejection for {name}")
        print(f"PASS compile rejection: {name}", flush=True)

print("All Modern Java checks passed.")
