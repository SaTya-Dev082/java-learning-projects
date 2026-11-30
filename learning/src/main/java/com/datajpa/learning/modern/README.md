# Modern Java — all six sections

## Start in VS Code

Open the repository copy at `java-learning-projects/learning`.
Run `ModernJavaDemo.main()` for all six sections, or run each section's own main.
No Spring context, database, external API, email, or payment service is used.

From the `learning` directory:

```sh
python3 scripts/check-modern-java.py
```

This compiles Java 21 with `-Xlint:all -Werror`, runs all demos and runtime checks,
then verifies 10 isolated examples that are supposed to fail compilation.
Invalid examples live only in a temporary directory and do not break the project.

Khmer definitions, syntax and pitfalls: `learning/SHORT_DEFINITIONS_KH.md`, sections 11–16.

## Reading order / responsibilities

| File | Purpose |
|---|---|
| ProductSummary | Validated record; normalization, interface, extra constructor and custom method |
| OrderSummary | Defensive list copy and event timestamp |
| ApiResponse | Generic record; does not deep-freeze its data |
| DemoData | Four deterministic product fixtures |
| ProductCatalog | In-memory lookup returns Optional; duplicate codes rejected |
| ExpiryService | Clock injection and exact expiry boundary |
| LambdaDemo | Syntax, target typing, returns, capture and collection callbacks |
| FunctionalInterfacesDemo | Standard/custom contracts, composition and four method-reference forms |
| StreamDemo | Transformations, collectors, grouping, reductions and lifecycle |
| OptionalDemo | Presence/absence, eager/lazy fallback, transformations, exceptions and streams |
| DateTimeDemo | Types, zones, DST, parsing, durations, periods and testing clocks |
| RecordsDemo | Generated behavior, shallow immutability, defensive copies and limitations |
| ModernJavaChecks | Runtime behavior and boundary assertions across all six sections |

## 1. Lambda flow

`Predicate<Integer> expression = number -> number > 0` supplies logic; `test(5)` invokes it.
The block form must `return number > 0`, because Predicate returns boolean, not Integer.
`minimum` is captured but never reassigned, so it is effectively final.
`logs.add` shows a side effect on a captured mutable object, not reassignment of its reference.
Collection methods decide what lambda results mean: removeIf true removes, whereas filter true retains.

## 2. Functional interfaces flow

- `notNull.and(notBlank)` skips the second predicate when the first is false.
- `trim.andThen(length)` and `length.compose(trim)` both trim before measuring.
- `Consumer.andThen` runs both actions with the same input; exceptions skip the second.
- Supplier body runs when get is invoked. It is neither asynchronous nor automatically cached.
- UnaryOperator preserves the type; BinaryOperator combines two values of the same type.
- Bi-interfaces accept two inputs; primitive variants avoid some boxing.
- `String::length` is an unbound instance reference: the input String becomes the receiver.
- `fixedText::length` is bound to an existing object and works as a no-input Supplier.
- `Integer::parseInt` is static; `ArrayList::new` references a constructor.
- CheckedLoader demonstrates a contract that declares IOException. Standard Function does not.

## 3. Stream flow — product search

```java
products.stream()
        .filter(product -> product.stock() > 0)
        .sorted(Comparator.comparingLong(ProductSummary::priceCents).thenComparing(ProductSummary::code))
        .limit(2)
        .map(ProductSummary::name)
        .toList();
```

Fixtures contain Coffee 300 cents/10 stock, Tea 200/5, Cake 500/0 and Milk 200/3.
Filter removes Cake from the result, sorting puts Tea before Milk using code as the tie-breaker,
limit takes two, map extracts names, toList collects `[Tea, Milk]` without changing the source.

Other examples cover sources, flatMap, distinct/skip, match/find/min/max, mutable collectors,
joining, toMap duplicate handling, grouping/partitioning, primitive totals/statistics and reduction.
Stock total is 18, and group counts are Drinks=3 and Food=1. Hash-map/set print order is not guaranteed.

The lazy example has no visits before toList; the reused stream example is rejected deliberately.
Do not rely on peek side effects: count may avoid traversal when the source size is known.
The parallel example is a pure associative sum, not a recommendation to parallelize I/O workflows.
Files.lines is closed with try-with-resources; the temporary file is deleted afterwards.

## 4. Optional flow — lookup and fallback

`findByCode` wraps the map result using ofNullable; missing code becomes empty.
The service boundary uses orElseThrow for the use case where a product is required.
It does not translate infrastructure failures into absence.

`present.orElse(loadDefault())` prints "Loading fallback" even though the result remains Dara.
`present.orElseGet(OptionalDemo::loadDefault)` returns Dara without calling the loader.
Empty Optional invokes the supplier. Blank normalization returns Unknown after trim/filter.
map returning null becomes empty; flatMap must return a non-null Optional.
or provides an Optional fallback; Optional.stream removes empty results from the flattened list.
Empty primitive average is not a measured zero average.

## 5. Date/time flow — expiry and local display

The fixed demo Instant is `2026-11-28T03:00:00Z`. It displays as 10:00 in Asia/Phnom_Penh.
This is fixture data, not the current time. Changing zones preserves the Instant;
ZonedDateTime.isEqual is true across the displayed zones while equals is false.

`date.plusDays(3)` returns December 1 while the original remains November 28.
Strict parsing rejects February 31. Period Jan 1 → Mar 5 is 2 months/4 days; total days is 63.
New York examples inspect JDK zone rules for DST gaps and overlaps; calendar +1 day can be 23 hours.
The default atZone resolution is shown, not prescribed as a business scheduling policy.

ExpiryService uses `!now.isBefore(expiresAt)`: before=false, equal=true, after=true.
Clock.fixed makes all three boundary tests deterministic without sleep or changing the machine clock.
Database timestamp mappings and future scheduling policies require their own design later.

## 6. Record flow — validated data carriers

ProductSummary's compact constructor validates and normalizes parameters, then Java assigns fields.
Accessors are name()/code(), not getName()/getCode(). Two equal summaries have different identity
but equal generated values/hashes. Changing price changes equality even if code stays the same.

OrderSummary uses List.copyOf: clearing the source list does not clear order.items(), and mutation
through the accessor is rejected. The deliberately unsafe SharedList demonstrates why a record alone
does not copy mutable components. ArrayValue shows default array component equality is by reference.
ProductSummary components here are immutable values; generic record data need not be deeply immutable.
Record declarations are final, may implement interfaces, and may not add instance fields.
Do not log records with secrets. These are DTO-style examples, not JPA entities.

## Verification scope

Runtime checks cover function composition/short-circuiting, skipped Consumer actions, overflow,
pipeline output/source preservation, laziness/single use, collectors/duplicate keys, file-stream use,
Optional eager/lazy evaluation and null behavior, strict dates/DST, expiry boundaries, record validation,
value equality, array identity, generic types and defensive copies.

Compiler checks reject missing/wrong lambda return, reassigned capture, missing target type,
bound reference with wrong signature, unhandled checked exception, non-functional interface,
record inheritance, additional record instance field and compact-constructor field assignment.

This is an in-memory teaching suite. It does not persist orders, reserve stock, call a courier,
or provide a production backend. Standalone checks validate this suite; a full Spring build is not
part of this change. Stage-2 detailed equals/hashCode and Immutability remain deferred by user choice.
