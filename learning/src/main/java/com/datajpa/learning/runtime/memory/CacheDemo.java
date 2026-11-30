package com.datajpa.learning.runtime.memory;

import java.util.ArrayList;
import java.util.List;

public class CacheDemo {
    // Deliberately small teaching cache. No unbounded loop or forced OutOfMemoryError.
    private static final List<Product> CACHE = new ArrayList<>();

    public static void main(String[] args) {
        try {
            addToCache();
            System.out.println("After method returned, cached count: " + CACHE.size()); // 1
            System.out.println("Cached product: " + CACHE.get(0).getName()); // Coffee
            CACHE.clear();
            System.out.println("After clear, cached count: " + CACHE.size()); // 0
            // No promise that the product is collected now. CACHE list itself remains referenced.
        } finally {
            CACHE.clear(); // Leave no entries if this demo is run again in the same JVM.
        }
    }

    private static void addToCache() {
        Product local = new Product("Coffee");
        CACHE.add(local); // Class-held collection keeps a reference after this method returns.
    }
}
