# Strategy, factory-like resolver and Builder

Run PatternsDemo in VS Code. It reuses the SOLID lesson's shipping strategies/checkout instead
of copying them. ShippingResolver selects an already-created implementation; CheckoutService uses
that Strategy to calculate the quote. The resolver snapshots the map; Spring wiring is a later lesson.
It is not an Abstract Factory or inheritance-based Factory Method example.

ReportOptions.Builder collects parameters and returns this for chaining. build delegates to the
record constructor, so direct construction and Builder both enforce title/maxRows validation.
The builder is mutable and local; built records are separate immutable values here.

From learning:

```sh
javac --release 21 -d target/patterns src/main/java/com/datajpa/learning/design/solid/*.java src/main/java/com/datajpa/learning/design/patterns/*.java src/test/java/com/datajpa/learning/design/patterns/PatternsChecks.java
java -cp target/patterns com.datajpa.learning.design.patterns.PatternsDemo
java -cp target/patterns com.datajpa.learning.design.patterns.PatternsChecks
```

Expected quote is 1700 cents; report options are Sales/50. Checks cover missing strategy,
map snapshot, defaults, normalization and invalid input through BOTH constructor and Builder.
No real shipping, report generation, database or Spring server is involved.
Adapter/Decorator/Observer/Singleton were introduced by name only; not implemented unnecessarily.
