# Shared state / thread safety — small demos

Run each main separately in VS Code. From the repository's `learning` folder:

```sh
python3 scripts/check-thread-safety.py
```

The script compiles Java 21 with warnings treated as errors, checks expected output and enforces
process timeouts. Each demo also asserts its invariants and records unexpected worker failures.
Latches deliberately coordinate interleavings; there are no sleep-based timing guesses.

## 1. CounterDemo: visibility is not atomicity

`UnsafeCounter.value` is volatile. Both workers read 0 before either writes, then each writes 1.
This models the read/modify/write steps of value++ and deterministically demonstrates a lost update.
It does not claim that a particular uncoordinated run of value++ must always lose updates.

The second example uses one new lock per caller. Both callers can hold their own locks at once;
again the result is 1. This is intentionally WRONG, teaching why lock identity matters.
The latch inside those different locks exists only to expose that mistake; do not copy this into
a correctly shared lock, where waiting for the other lock-holder would deadlock.

`LockedCounter` uses one private final lock for BOTH increments and reads. Two workers each perform
1000 increments; the result is 2000. Mutual exclusion protects the whole read/modify/write operation,
and unlocking/locking the same monitor establishes visibility under Java's memory model.

## 2. InventoryDemo: check and update together

`Inventory.reserve` is synchronized on this. Validation, availability check and subtraction are
inside that one critical section. Insufficient stock returns false; invalid quantities throw.
Sixteen workers each request 1 from stock 10: exactly 10 succeed, 6 reject and stock stays at 0.
The synchronized getter uses the same object's monitor. Exceptions release the monitor, but do
not automatically roll back any state already changed; here validation occurs before mutation.

Two independent Inventory instances both approve their own stock. They only illustrate independent
state/locks: this is NOT a simulation or test of actual database/server concurrency.
Cross-JVM stock protection requires database/distributed design, not a Java monitor in one server.

## 3. AtomicMapDemo: atomic methods vs atomic workflows

- incrementAndGet: atomic increment, return new; two workers produce 2000.
- getAndIncrement: return old 2000, then increment to 2001; addAndGet(5) produces 2006.
- compareAndSet(10,7) succeeds once; another expected=10 update fails when current=7.
- Separately calling get/check and incrementAndGet is deliberately coordinated so both approve
  a limit of 1 and the result becomes 2. Atomic calls do not make a multi-call workflow atomic.
- ConcurrentHashMap.compute protects one key's availability check/update: 10 approvals, 6 rejections.
  A throwing remapping function leaves the mapping unchanged. Keep it short; do not perform slow
  external I/O or recursive map updates inside it. It is not a multi-key or database transaction.

## 4. VolatileStopDemo: a visibility flag

Main writes running=false; the worker observes it and exits. join waits for completion.
The tiny spin loop only illustrates a visible flag; it is not a production idle-worker pattern.
A volatile flag does not wake a blocked/sleeping worker. Interruption is covered in the preceding
Threads lesson. Volatile also does not make a referenced collection's mutations thread-safe.

## 5. LockOrderDemo: avoid the opposing-lock cycle

Both operations acquire first then second, so neither introduces the classic A→B vs B→A cycle.
Two workers complete 400 operations in total. No deliberate deadlock is started.
Consistent ordering only addresses these locks; unrelated locks/callbacks could introduce other cycles.
Do not hold a required worker lock while joining that worker; do not do slow I/O while holding locks.

## Helper and limitations

`DemoThreads` contains coordination/test infrastructure; start reading the demos, not the helper.
It uses CountDownLatch as a gate/barrier and AtomicReference to record worker errors for the main
thread to report. Those helpers are not a general-purpose production executor.

Prefer thread confinement or immutable shared values where possible. Use volatile for appropriate
visibility flags, atomics for single-value operations and a shared lock for compound invariants.
These finite demonstrations are not formal proofs, stress tests or performance benchmarks.
No Spring/database calls or cross-server locking are implemented. Executors/Futures remain later lessons.

Khmer definitions/syntax: `SHORT_DEFINITIONS_KH.md` section 19.
