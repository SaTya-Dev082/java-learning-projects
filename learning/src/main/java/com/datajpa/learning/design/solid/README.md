# Practical SOLID — a small checkout quote

Read ProductReader/ProductWriter -> InMemoryProducts -> ShippingPolicy/implementations ->
CheckoutService -> SolidDemo. Run SolidDemo in VS Code. No Spring/DB/network needed.

- SRP: storage handles lookup/upsert; policies calculate fees; checkout orchestrates a quote.
- OCP: Standard/Express/Pickup work without editing quoteCents. Wiring still chooses the policy.
- LSP: readers must return a non-null Optional; missing means empty. Policies require positive
  weight and return nonnegative cents. Shared contract checks exercise implementations and fake.
- ISP: checkout accepts ProductReader, not the unused write contract. Storage implements both.
- DIP: checkout depends on contracts; SolidDemo constructs concrete dependencies (manual DI).

Flow: validate code/weight -> lookup -> reject missing -> calculate fee -> reject invalid fee ->
add price and fee with overflow protection. Product 1000 cents gives Standard 1300, Express 1700,
Pickup 1000. All fees are teaching constants. No payment, persistence or full order is performed.

SolidChecks includes an intentionally broken reader returning null, showing a signature can compile
while violating LSP. It verifies that this breaks the caller; do not use that implementation in production.
Defensive negative-fee checking does not replace a correct policy contract.

From learning:

```sh
javac --release 21 -d target/solid src/main/java/com/datajpa/learning/design/solid/*.java src/test/java/com/datajpa/learning/design/solid/SolidChecks.java
java -cp target/solid com.datajpa.learning.design.solid.SolidDemo
java -cp target/solid com.datajpa.learning.design.solid.SolidChecks
```

These interfaces model meaningful variation and read/write roles, not a requirement to create an
interface for every class. HTTP controller and JPA adapters are deferred to Spring lessons.
Next: selected Design Patterns useful for Spring Boot.
