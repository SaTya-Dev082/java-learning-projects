package com.datajpa.learning.runtime.threads;

public class StartJoinDemo {
    public static void main(String[] args) throws InterruptedException {
        String caller = Thread.currentThread().getName();
        Runnable task = () -> System.out.println("Task runs on: " + Thread.currentThread().getName());
        Thread worker = new Thread(task, "report-worker");

        System.out.println("Before start: " + worker.getState()); // NEW
        System.out.println("Calling run() from: " + caller);
        worker.run(); // Ordinary call on caller thread. Does not start worker.
        System.out.println("After direct run: " + worker.getState()); // Still NEW

        worker.start(); // Starts the actual worker thread, once only.
        worker.join(); // Wait for worker; do not use sleep to guess completion.
        System.out.println("After join: " + worker.getState()); // TERMINATED

        try {
            worker.start();
        } catch (IllegalThreadStateException expected) {
            System.out.println("Expected: cannot start the same thread twice");
        }

        Thread daemon = new Thread(() -> System.out.println("Daemon task ran"), "demo-daemon");
        daemon.setDaemon(true); // Set before start.
        System.out.println("Daemon flag: " + daemon.isDaemon());
        daemon.start();
        daemon.join(); // Explicitly wait so this demo does not depend on JVM shutdown timing.
    }
}
