package com.datajpa.learning.runtime.executors;

import java.util.concurrent.*;

public class TimeoutCancelDemo {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        CountDownLatch entered = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        CountDownLatch exited = new CountDownLatch(1);
        try (ExecutorService executor = Executors.newSingleThreadExecutor()) {
            Future<String> future = executor.submit(() -> {
                entered.countDown();
                try {
                    release.await();
                    return "Released normally";
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    System.out.println("Worker cooperates with interruption");
                    throw exception;
                } finally {
                    exited.countDown();
                }
            });
            try {
                entered.await(); // Task cannot finish until release or interrupt.
                try {
                    future.get(0, TimeUnit.MILLISECONDS); // Deterministic timeout, not a timing guess.
                    throw new AssertionError("Expected timeout");
                } catch (TimeoutException expected) {
                    System.out.println("After timeout, future done: " + future.isDone()); // false
                }
                System.out.println("Cancellation accepted: " + future.cancel(true));
                try {
                    future.get();
                    throw new AssertionError("Expected cancellation");
                } catch (CancellationException expected) {
                    System.out.println("get after cancel: CancellationException");
                }
                exited.await(); // cancel returning true alone does not prove the worker exited.
                System.out.println("Worker cleanup completed");
            } finally {
                release.countDown();
                future.cancel(true); // Also clean up if main is interrupted during the demo.
            }
        }
    }
}
