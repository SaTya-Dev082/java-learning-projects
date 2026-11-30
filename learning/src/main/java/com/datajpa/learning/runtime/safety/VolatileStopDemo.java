package com.datajpa.learning.runtime.safety;

import java.util.concurrent.CountDownLatch;

public class VolatileStopDemo {
    private volatile boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        VolatileStopDemo control = new VolatileStopDemo();
        CountDownLatch entered = new CountDownLatch(1);
        Thread worker = new Thread(() -> {
            entered.countDown();
            // Tiny CPU-loop visibility illustration only; not a production idle worker.
            while (control.running) Thread.onSpinWait();
            System.out.println("Worker observed volatile stop flag");
        }, "flag-worker");
        worker.start();
        try {
            entered.await();
        } finally {
            control.running = false;
            worker.join();
        }
        System.out.println("Worker finished: " + !worker.isAlive());
        // A volatile flag does not wake a sleeping/blocked thread. See InterruptDemo for that case.
    }
}
