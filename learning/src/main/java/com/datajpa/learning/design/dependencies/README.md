# Dependency, coupling/cohesion and constructor injection

Read NotificationService -> ConsoleNotification -> OrderService -> DependencyDemo.
Run DependencyDemo in VS Code. No Spring context or actual email is used.

OrderService requires a NotificationService through its constructor. Objects.requireNonNull rejects
missing dependencies immediately; final prevents reassignment, not mutation of the dependency.
confirmOrder validates its inputs, builds the business message and delegates sending.
ConsoleNotification only handles the simulated delivery. This separates responsibilities (cohesion).
OrderService does not construct a concrete provider, reducing coupling to implementation details.
DependencyDemo is the composition root: it chooses and wires the implementation manually.

DependencyChecks provides a recording fake without changing OrderService. It checks the exact
recipient/message, one send, invalid-input rejection before sending, null dependency rejection and
propagation of provider failure. Interface defines the contract; injection enables outside selection.
Concrete-class injection is also valid; do not create interfaces/layers without a useful purpose.

From learning:

```sh
javac --release 21 -d target/dependencies src/main/java/com/datajpa/learning/design/dependencies/*.java src/test/java/com/datajpa/learning/design/dependencies/DependencyChecks.java
java -cp target/dependencies com.datajpa.learning.design.dependencies.DependencyDemo
java -cp target/dependencies com.datajpa.learning.design.dependencies.DependencyChecks
```

This demo does not persist/validate a complete order or guarantee delivery. In Spring Boot the
container will wire beans later; HTTP belongs at the controller boundary, business orchestration
in services and data access in repositories. No empty layers were added just to imitate that shape.
DI does not provide thread safety, transactions or automatic retries.
Next: practical SOLID principles.
