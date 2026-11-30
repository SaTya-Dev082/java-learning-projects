package com.datajpa.learning.runtime.memory;

public class ReferenceDemo {
    public static void main(String[] args) {
        Product first = new Product("Coffee");
        Product second = first; // Copy reference, not object.

        System.out.println("Same object: " + (first == second)); // true
        rename(first);
        System.out.println("After rename: " + second.getName()); // Tea

        replace(first);
        System.out.println("After replace: " + first.getName()); // Still Tea

        int quantity = 10;
        changeQuantity(quantity);
        System.out.println("Caller quantity: " + quantity); // Still 10

        first = null;
        System.out.println("Second still works: " + second.getName()); // Tea
        // Object remains reachable via second; first = null does not delete it.
    }

    private static void rename(Product product) {
        product.setName("Tea"); // Mutates the shared object.
    }

    private static void replace(Product product) {
        product = new Product("Milk"); // Only changes this parameter's reference.
        System.out.println("Inside replace: " + product.getName()); // Milk
    }

    private static void changeQuantity(int value) {
        value = 99; // Changes only the copied primitive value.
        System.out.println("Inside changeQuantity: " + value);
    }
}
