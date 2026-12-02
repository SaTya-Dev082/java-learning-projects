# ExecutorService, Callable and Future — four small demos

Run each main in VS Code, in this order, or from `learning`:

```sh
python3 scripts/check-executors.py
```

Java 21 is required for ExecutorService try-with-resources. The script compiles with warnings
treated as errors, verifies expected results and imposes a process timeout. These are local tasks,
not durable background jobs; no database or network services are called.

## 1. ResultsDemo

execute accepts Runnable and returns no Future. submit accepts Runnable/Callable and returns Future.
Callable returns `Report ready`; submit(Runnable) has a null success result for this overload.
A failed Callable is retained by Future; get throws ExecutionException and getCause returns
IllegalStateException. isDone is true even though the job failed. Main propagates interruption
rather than silently swallowing it. Log ordering between independent tasks is not asserted.

## 2. TimeoutCancelDemo

A latch tells main the task entered; another latch blocks the task, making get(0, MILLISECONDS)
time out deterministically. No real-time scheduling guess or Thread.sleep is used.
The Future is not done after timeout: only the get call stopped waiting.
cancel(true) marks the Future cancelled and requests interruption. The worker catches interruption,
restores status and exits through finally. A separate latch confirms worker cleanup;
cancel returning true alone would not prove that. get after cancellation throws CancellationException.
The release/cancel finally ensures cleanup even if main is interrupted before the normal cancellation.

## 3. BulkTasksDemo

invokeAll returns Futures in input order after tasks complete. Reading each Future reports that
Report A succeeded and the second task failed. Failure is obtained from that Future's get, not
automatically thrown from invokeAll. invokeAny returns the successful Report A even when another
task fails; remaining unnecessary tasks are cancelled as specified by the API.
Timeout overloads are summarized in the note; no production deadline policy is implied here.

## 4. ShutdownDemo

shutdown rejects new tasks but the accepted task still completes. awaitTermination waits after
shutdown and returns whether termination occurred within the requested timeout.
The second pool has one worker and one queue slot. With the worker held on a latch and one queued
task, another submit is rejected by AbortPolicy. shutdownNow interrupts the running task and
returns one never-started queued wrapper. We explicitly cancel the drained Future: removal from
the executor queue does NOT automatically finish/cancel that Future.
Finally releases the task and cleans up outstanding futures before Java 21 close waits for exit.

## Concepts to retain

- Future.get blocks the caller, not the submitting worker by definition.
- ExecutionException = task failed; getCause = original error.
- InterruptedException = the waiting caller was interrupted, not automatic worker cancellation.
- TimeoutException = wait expired; CancellationException = Future cancelled.
- Cancellation/interruption and shutdownNow are cooperative, not forced termination or rollback.
- close can wait indefinitely for a task that never finishes; these tasks are finite/cooperative.
- FixedThreadPool limits workers but uses an unbounded waiting queue; bounded queues need an
  explicit rejection/backpressure policy suitable for the application's resources.
- Do not wait inside a saturated pool for child tasks queued to the same pool (starvation deadlock).
- Executors do not make shared mutable state thread-safe. Do not retry side effects blindly.
- Only close an executor whose lifecycle you own, not a shared/framework-managed pool per request.

Khmer definitions, syntax and pitfalls: SHORT_DEFINITIONS_KH.md section 20.
