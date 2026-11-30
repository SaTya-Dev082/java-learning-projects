package com.datajpa.learning.runtime.safety;

public class LockOrderDemo {
    private final Object first = new Object();
    private final Object second = new Object();
    private int completed;

    private void operationA() {
        synchronized (first) {
            synchronized (second) { completed++; }
        }
    }

    private void operationB() {
        // Same acquisition order as A. Do NOT reverse second -> first.
        synchronized (first) {
            synchronized (second) { completed++; }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        LockOrderDemo demo = new LockOrderDemo();
        DemoThreads.run(2, () -> {
            for (int i = 0; i < 100; i++) {
                demo.operationA();
                demo.operationB();
            }
        });
        // Read after successful joins: completed writes are visible.
        DemoThreads.check(demo.completed == 400, "Consistent lock ordering must complete both operations");
        System.out.println("Consistent lock order completed: " + demo.completed);
        // This avoids the opposing-lock cycle. It does not intentionally create a stuck JVM.
    }
}
