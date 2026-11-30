# Threads basics — three small demos

Scope: Runnable, start/run, join, lifecycle, cooperative interruption, daemon flag and worker failures.
Shared-state locks, executors, futures and virtual threads are separate lessons, not implemented here.

## Run in VS Code

Open `java-learning-projects/learning` and run each main in order:

1. StartJoinDemo
2. InterruptDemo
3. WorkerFailureDemo

Or from `learning`:

```sh
python3 scripts/check-threads.py
```

The script compiles Java 21 with warnings treated as errors, runs each demo with a timeout,
and checks results. No assertions depend on intermediate thread-state polling or sleep-based guesses.

## 1. StartJoinDemo

- Runnable is the task. A new Thread object starts in NEW.
- Calling worker.run() invokes the task on main. The worker is still NEW afterwards.
- Calling worker.start() runs the task on report-worker.
- join waits for that worker to terminate; afterwards the state is TERMINATED.
- Starting the same thread again throws IllegalThreadStateException, caught as an expected example.
- setDaemon(true) happens before start. We join the tiny daemon explicitly so its output is reliable.
  Without waiting, a daemon must not be relied upon to finish important work at JVM shutdown.

Frames belong to each thread; objects can be shared. start/join do not guarantee any general ordering
between unrelated threads. Java's successful termination/join relationship provides visibility of
the completed worker's actions; join does not itself mean the task succeeded.

## 2. InterruptDemo

- CountDownLatch is only a coordination helper: main waits until the worker enters its task.
  Latches will be explained in a later concurrency topic.
- The worker sleeps to simulate idle blocking, not to synchronize scheduling.
- Main calls interrupt. If already sleeping, sleep throws InterruptedException; if the status is set
  just before sleep, sleep still detects it. No timed race assumption is required.
- sleep clears the interrupt status when throwing. catch restores it using currentThread().interrupt().
- The task exits instead of continuing its loop; finally runs cleanup. Main joins and verifies termination.

Interruption is a request. The task chose how to respond. A task that ignores it might continue.
No Thread.stop or forced termination is used. Restoring status is not a substitute for actually
leaving the task when cancellation is intended. The main demo declares InterruptedException
rather than silently swallowing an interruption of its own waits.

## 3. WorkerFailureDemo

- The worker deliberately throws IllegalStateException.
- Its UncaughtExceptionHandler records the error and prints the worker name.
- Main's catch around start/join does NOT receive that worker exception.
- AtomicReference provides a thread-safe teaching result holder; atomics are a later topic.
- join confirms termination, then main reports the recorded failure. It does not report success.

Production task systems commonly use Future or another result contract to communicate failure;
those are later lessons. Do not infer success just because join returned.

## Lifecycle and diagnostic states

NEW → start → RUNNABLE → TERMINATED is a simplified successful flow.
During execution a thread may enter BLOCKED (monitor), WAITING (indefinite wait/join),
or TIMED_WAITING (sleep/timed wait). RUNNABLE includes running and eligible-to-run states.
getState is a transient diagnostic snapshot, not a synchronization protocol.
sleep does not release held monitor locks and does not guarantee another task completed.

These are local teaching tasks, not a background-job service or a concurrency-safe business workflow.
Definitions/syntax: SHORT_DEFINITIONS_KH.md section 18.
