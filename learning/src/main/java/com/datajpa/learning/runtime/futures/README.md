# CompletableFuture — small demos

Run CompositionDemo then FailureTimeoutDemo in VS Code.
CompositionDemo uses an explicitly owned executor: independent product/fee tasks combine;
thenApply transforms the result, thenCompose flattens a dependent asynchronous task.
thenAccept consumes the value; thenRun has no input. allOf waits without collecting results.

FailureTimeoutDemo shows exceptionally recovery, handle transformation, whenComplete observation,
CompletionException.getCause, timeouts, manual completion, cancellation and failure-first anyOf.
The zero timeout applies to an incomplete promise deterministically; no sleep or external I/O is used.
Timeout methods change the same future, not a copy. Cancelled result does not imply worker interruption.
These examples do not launch a background operation for their timeout promises.

Non-Async continuations have no guaranteed thread name. Async without explicit executor generally
uses the common pool. get blocks and reports ExecutionException/InterruptedException; join can also
block but reports CompletionException instead of checked failure. Neither is an async callback.
Avoid blocking inside saturated pools, hidden fallback success and assuming rollback on timeout.
Executor close waits; only close executors you own. Examples are finite local tasks, not durable jobs.
