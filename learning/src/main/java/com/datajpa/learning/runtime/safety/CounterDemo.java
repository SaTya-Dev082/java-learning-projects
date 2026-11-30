package com.datajpa.learning.runtime.safety;

import java.util.concurrent.CountDownLatch;

public class CounterDemo {
    private static class UnsafeCounter {
        private volatile int value; // Visibility does not make read/modify/write atomic.
    }

    private static class LockedCounter {
        private final Object lock = new Object();
        private int value;

        public void increment() {
            synchronized (lock) { value++; }
        }

        public int get() {
            synchronized (lock) { return value; }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        UnsafeCounter unsafe = new UnsafeCounter();
        CountDownLatch bothRead = new CountDownLatch(2);
        DemoThreads.run(2, () -> {
            int old = unsafe.value; // Both deliberately read 0 before either writes.
            bothRead.countDown();
            DemoThreads.await(bothRead);
            unsafe.value = old + 1; // Equivalent read/modify/write steps of value++.
        });
        DemoThreads.check(unsafe.value == 1, "Expected deterministic lost update");
        System.out.println("Volatile read/modify/write: expected 2, actual " + unsafe.value);

        UnsafeCounter wrongLocks = new UnsafeCounter();
        CountDownLatch readUnderDifferentLocks = new CountDownLatch(2);
        DemoThreads.run(2, () -> {
            Object privateLock = new Object(); // Each caller has a DIFFERENT lock.
            synchronized (privateLock) {
                int old = wrongLocks.value;
                readUnderDifferentLocks.countDown();
                DemoThreads.await(readUnderDifferentLocks);
                wrongLocks.value = old + 1;
            }
        });
        DemoThreads.check(wrongLocks.value == 1, "Different locks do not exclude each other");
        System.out.println("Different locks: expected 2, actual " + wrongLocks.value);

        LockedCounter safe = new LockedCounter();
        DemoThreads.run(2, () -> {
            for (int i = 0; i < 1000; i++) safe.increment();
        });
        DemoThreads.check(safe.get() == 2000, "Shared-lock counter must preserve increments");
        System.out.println("Same shared lock: " + safe.get());
    }
}
