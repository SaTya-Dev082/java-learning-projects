package com.datajpa.learning.runtime.virtualthreads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class LimitedTasksDemo {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Semaphore permits = new Semaphore(2);
        AtomicInteger active = new AtomicInteger();
        AtomicInteger peak = new AtomicInteger();
        // Hold the first two permitted tasks until both entered, without timing guesses.
        CountDownLatch firstPair = new CountDownLatch(2);
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<String>> results = new ArrayList<>();
            for (int i = 0; i < 6; i++) {
                int id = i;
                results.add(executor.submit(() -> {
                    if (!Thread.currentThread().isVirtual()) throw new AssertionError("Not virtual");
                    permits.acquire(); // If acquisition fails, do not release an unacquired permit.
                    try {
                        int now = active.incrementAndGet();
                        peak.accumulateAndGet(now, Math::max);
                        try {
                            firstPair.countDown();
                            firstPair.await(); // Simulates waiting; no real API or database call.
                            return "Report " + id;
                        } finally {
                            active.decrementAndGet();
                        }
                    } finally {
                        permits.release();
                    }
                }));
            }
            for (Future<String> result : results) System.out.println(result.get());
        }
        if (peak.get() != 2 || active.get() != 0 || permits.availablePermits() != 2) {
            throw new AssertionError("Concurrency limit or cleanup failed");
        }
        System.out.println("Peak permitted tasks: " + peak.get());
        System.out.println("Permits restored: " + permits.availablePermits());
    }
}
