package com.datajpa.learning.runtime.threads;

import java.util.concurrent.atomic.AtomicReference;

public class WorkerFailureDemo {
    public static void main(String[] args) throws InterruptedException {
        // Thread-safe result holder for this teaching example; atomics are a later topic.
        AtomicReference<Throwable> failure = new AtomicReference<>();
        Thread worker = new Thread(() -> {
            throw new IllegalStateException("Report generation failed");
        }, "failing-worker");
        worker.setUncaughtExceptionHandler((thread, error) -> {
            failure.set(error);
            System.out.println("Handler received from " + thread.getName() + ": " + error.getMessage());
        }); // Always configure before start().

        boolean mainCaughtWorkerFailure = false;
        try {
            worker.start();
            worker.join();
        } catch (IllegalStateException exception) {
            // Worker exception does NOT travel through start()/join() into this catch.
            mainCaughtWorkerFailure = true;
        }
        System.out.println("Main catch received worker failure: " + mainCaughtWorkerFailure); // false
        System.out.println("Handler recorded failure: " + (failure.get() instanceof IllegalStateException)); // true
        System.out.println("Join completed, but job succeeded: " + (failure.get() == null)); // false
    }
}
