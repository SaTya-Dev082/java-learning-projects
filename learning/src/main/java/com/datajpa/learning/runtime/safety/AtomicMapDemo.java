package com.datajpa.learning.runtime.safety;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicMapDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger count = new AtomicInteger();
        DemoThreads.run(2, () -> {
            for (int i = 0; i < 1000; i++) count.incrementAndGet();
        });
        DemoThreads.check(count.get() == 2000, "Atomic increment lost updates");
        System.out.println("Atomic counter: " + count.get());
        int old = count.getAndIncrement();
        int updated = count.addAndGet(5);
        DemoThreads.check(old == 2000 && updated == 2006, "Old/new atomic return values");
        System.out.println("getAndIncrement returned=" + old + "; after addAndGet(5)=" + updated);

        AtomicInteger stock = new AtomicInteger(10);
        boolean changed = stock.compareAndSet(10, 7);
        boolean stale = stock.compareAndSet(10, 5);
        DemoThreads.check(changed && !stale && stock.get() == 7, "CAS must reject stale expected value");
        System.out.println("CAS success=" + changed + "; stale CAS=" + stale + "; stock=" + stock.get());

        AtomicInteger limited = new AtomicInteger();
        CountDownLatch bothChecked = new CountDownLatch(2);
        DemoThreads.run(2, () -> {
            boolean allowed = limited.get() < 1;
            bothChecked.countDown();
            DemoThreads.await(bothChecked);
            if (allowed) limited.incrementAndGet(); // Two atomic calls do not form one atomic workflow.
        });
        DemoThreads.check(limited.get() == 2, "Deliberate check/update race must exceed limit 1");
        System.out.println("Separate atomic check/update: limit=1, actual=" + limited.get());

        ConcurrentHashMap<String, Integer> stocks = new ConcurrentHashMap<>();
        stocks.put("P001", 10);
        AtomicInteger accepted = new AtomicInteger();
        AtomicInteger rejected = new AtomicInteger();
        DemoThreads.run(16, () -> {
            try {
                stocks.compute("P001", (code, current) -> {
                    if (current == null || current <= 0) throw new IllegalArgumentException("Not enough stock");
                    return current - 1;
                });
                accepted.incrementAndGet();
            } catch (IllegalArgumentException expected) {
                rejected.incrementAndGet();
            }
        });
        DemoThreads.check(accepted.get() == 10 && rejected.get() == 6 && stocks.get("P001") == 0,
                "Atomic per-key compute must preserve stock rule");
        System.out.println("Concurrent map compute: accepted=" + accepted.get()
                + ", rejected=" + rejected.get() + ", stock=" + stocks.get("P001"));
    }
}
