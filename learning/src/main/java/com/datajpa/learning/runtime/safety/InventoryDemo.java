package com.datajpa.learning.runtime.safety;

import java.util.concurrent.atomic.AtomicInteger;

public class InventoryDemo {
    public static void main(String[] args) throws InterruptedException {
        Inventory inventory = new Inventory(10);
        AtomicInteger accepted = new AtomicInteger();
        AtomicInteger rejected = new AtomicInteger();
        DemoThreads.run(16, () -> {
            if (inventory.reserve(1)) accepted.incrementAndGet();
            else rejected.incrementAndGet();
        });
        DemoThreads.check(accepted.get() == 10 && rejected.get() == 6 && inventory.getStock() == 0,
                "Check and subtraction must not oversell");
        System.out.println("One shared inventory: accepted=" + accepted.get()
                + ", rejected=" + rejected.get() + ", stock=" + inventory.getStock());
        try {
            inventory.reserve(0);
            throw new AssertionError("Invalid quantity accepted");
        } catch (IllegalArgumentException expected) {
            DemoThreads.check(inventory.getStock() == 0, "Invalid input must preserve stock");
            System.out.println("Invalid quantity rejected; stock unchanged");
        }

        // Independent objects stand in for independent state/locks; NOT actual server processes.
        Inventory serverA = new Inventory(10);
        Inventory serverB = new Inventory(10);
        boolean a = serverA.reserve(10);
        boolean b = serverB.reserve(10);
        System.out.println("Independent inventory objects both approve: " + (a && b));
        System.out.println("A local synchronized lock is not a cross-server database transaction.");
    }
}
