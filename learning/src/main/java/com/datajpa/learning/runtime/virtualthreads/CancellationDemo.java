package com.datajpa.learning.runtime.virtualthreads;

import java.util.concurrent.*;

public class CancellationDemo {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch entered = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        CountDownLatch cleaned = new CountDownLatch(1);
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<?> task = executor.submit(() -> {
                entered.countDown();
                try { release.await(); }
                catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    System.out.println("Virtual task cooperated with interrupt");
                } finally { cleaned.countDown(); }
            });
            try {
                entered.await();
                System.out.println("Cancellation accepted: " + task.cancel(true));
                cleaned.await();
                System.out.println("Cleanup confirmed");
            } finally {
                release.countDown();
                task.cancel(true);
            }
        }
    }
}
