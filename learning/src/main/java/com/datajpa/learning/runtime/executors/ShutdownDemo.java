package com.datajpa.learning.runtime.executors;

import java.util.List;
import java.util.concurrent.*;

public class ShutdownDemo {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        try (ExecutorService executor = Executors.newFixedThreadPool(1)) {
            Future<String> accepted = executor.submit(() -> "Accepted task completed");
            executor.shutdown(); // Already accepted tasks still run.
            System.out.println(accepted.get());
            try {
                executor.submit(() -> "Too late");
                throw new AssertionError("Expected rejection");
            } catch (RejectedExecutionException expected) {
                System.out.println("New task after shutdown: rejected");
            }
            System.out.println("Graceful termination: " + executor.awaitTermination(5, TimeUnit.SECONDS));
        }

        // A bounded queue makes saturation and its rejection policy explicit.
        CountDownLatch entered = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        ThreadPoolExecutor bounded = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<>(1), new ThreadPoolExecutor.AbortPolicy());
        try (bounded) {
            Future<?> running = bounded.submit(() -> {
                entered.countDown();
                try { release.await(); }
                catch (InterruptedException exception) { Thread.currentThread().interrupt(); }
            });
            Future<String> queued = null;
            try {
                entered.await();
                queued = bounded.submit(() -> "Queued task"); // Single queue slot is now full.
                try {
                    bounded.submit(() -> "Overflow");
                    throw new AssertionError("Expected bounded-queue rejection");
                } catch (RejectedExecutionException expected) {
                    System.out.println("Saturated bounded pool: rejected");
                }
                List<Runnable> neverStarted = bounded.shutdownNow();
                System.out.println("shutdownNow drained tasks: " + neverStarted.size()); // 1
                // Draining queued wrappers does not automatically cancel their Future objects.
                queued.cancel(false);
                System.out.println("Drained future explicitly cancelled: " + queued.isCancelled());
                System.out.println("After shutdownNow termination: " + bounded.awaitTermination(5, TimeUnit.SECONDS));
            } finally {
                release.countDown();
                running.cancel(true);
                if (queued != null) queued.cancel(false);
            }
        }
    }
}
