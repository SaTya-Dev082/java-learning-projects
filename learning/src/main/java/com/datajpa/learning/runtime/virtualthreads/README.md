# Virtual Threads — stage 4 final practice

Run VirtualThreadDemo, LimitedTasksDemo, CancellationDemo separately in VS Code.
From learning: `python3 scripts/check-virtual-threads.py`.

VirtualThreadDemo demonstrates immediate start, named/unstarted construction, daemon status and join.
LimitedTasksDemo submits six tasks, each on a virtual thread. A Semaphore allows only two into the
simulated resource section. A latch holds the first pair until both arrive; no sleep-based scheduling
assumption or external I/O is involved. finally decrements active count and releases acquired permits.
Assertions verify peak=2, active=0 and both permits restored. This limits resource access, not the
number of submitted tasks; production admission/memory limits still need separate design.
CancellationDemo uses an Executor Future (not CompletableFuture): cancel(true) requests interruption;
the virtual task cooperates and signals cleanup. Cancellation acceptance alone is not cleanup proof.

Virtual threads suit many waiting tasks, not automatic CPU speedups. They do not fix shared-state
races or increase database/API capacity. Use lifecycle management: virtual threads are daemon.
Pinning behavior depends on the running JVM: Java 21 can pin during blocking in synchronized;
newer runtimes can differ. Compilation targets Java 21; validation used the installed JVM, not a
claim that tests ran on JDK 21. No pinning benchmark is performed.

## Stage 4 review: choose the mechanism

| Requirement | Consider |
|---|---|
| Understand allocation/references | memory/ReferenceDemo and CacheDemo |
| Understand execution/cancellation | threads demos |
| Shared compound invariant in one JVM | same shared lock; safety/Inventory |
| Atomic counter / per-key map update | AtomicInteger / ConcurrentHashMap.compute |
| Bounded worker and waiting capacity | ThreadPoolExecutor with bounded queue and rejection policy |
| Results and task failure | Callable / Future.get / ExecutionException.getCause |
| Compose async results | CompletableFuture thenApply/thenCompose/thenCombine |
| Many blocking tasks | virtual-thread-per-task executor, resource limits separately |
| Durable jobs / multi-server inventory | external persistence and database/distributed design |

Recall: GC is not close(); volatile is not atomic increment; different locks do not exclude;
join/isDone do not prove success; timeout is not cancellation; interruption is cooperative;
CompletableFuture.cancel is not an automatic interrupt; no local lock protects another JVM.

Compile/run checks cover finite teaching examples, not formal concurrency proofs or benchmarks.
Stage 4's agreed teaching scope is implemented; learner practice/understanding is not automatically
marked complete. Advanced synchronizers/locks can be revisited when a project needs them.
