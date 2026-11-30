package com.datajpa.learning.runtime.safety;

/** One object, one JVM only. Not protection for stock stored on multiple servers. */
public final class Inventory {
    private int stock;

    public Inventory(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Initial stock must not be negative.");
        this.stock = stock;
    }

    // Instance synchronized method locks this: check AND update share the same lock.
    public synchronized boolean reserve(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        if (quantity > stock) return false; // Expected business rejection in this small example.
        stock -= quantity;
        return true;
    }

    public synchronized int getStock() {
        return stock;
    }
}
