package com.datajpa.learning.runtime.threads;

import java.util.concurrent.CountDownLatch;

public class InterruptDemo {
    public static void main(String[] args) throws InterruptedException {
        // Coordination helper: tells main the task entered. Not a timed guess.
        CountDownLatch entered = new CountDownLatch(1);
        Thread worker = new Thread(() -> {
            try {
                entered.countDown();
                // Simulates an idle worker waiting; sleep is NOT used to coordinate main.
                Thread.sleep(Long.MAX_VALUE);
            } catch (InterruptedException exception) {
                System.out.println("Worker caught InterruptedException");
                System.out.println("Status cleared by sleep: " + !Thread.currentThread().isInterrupted());
                Thread.currentThread().interrupt(); // Restore status before leaving task.
                System.out.println("Status restored: " + Thread.currentThread().isInterrupted());
            } finally {
                System.out.println("Worker cleanup ran");
            }
        }, "interruptible-worker");

        worker.start();
        try {
            entered.await(); // Even if interrupt precedes sleep, sleep detects the status.
            System.out.println("Main requests interruption");
        } finally {
            worker.interrupt(); // Request, not a forced kill.
            worker.join(); // Worker cooperates; then main can confirm completion.
        }
        System.out.println("Worker finished after cooperative cancellation: " + !worker.isAlive());
    }
}
