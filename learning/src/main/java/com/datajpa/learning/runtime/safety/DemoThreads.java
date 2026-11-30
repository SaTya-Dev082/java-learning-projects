package com.datajpa.learning.runtime.safety;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/** Coordination/check helpers only; read the business demos first. */
public final class DemoThreads {
    private DemoThreads() { }

    public static void await(CountDownLatch latch) {
        try {
            latch.await();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Demo task interrupted", exception);
        }
    }

    public static void run(int count, Runnable task) throws InterruptedException {
        CountDownLatch start = new CountDownLatch(1);
        AtomicReference<Throwable> failure = new AtomicReference<>();
        List<Thread> workers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Thread worker = new Thread(() -> {
                try {
                    await(start);
                    task.run();
                } catch (Throwable error) {
                    // Test harness records worker failures; do not silently lose assertions.
                    failure.compareAndSet(null, error);
                }
            }, "demo-worker-" + i);
            workers.add(worker);
            worker.start();
        }
        start.countDown();
        try {
            for (Thread worker : workers) worker.join();
        } finally {
            for (Thread worker : workers) worker.interrupt();
            for (Thread worker : workers) worker.join();
        }
        if (failure.get() != null) throw new AssertionError("Worker failed", failure.get());
    }

    public static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
