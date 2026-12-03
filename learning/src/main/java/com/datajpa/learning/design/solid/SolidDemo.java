package com.datajpa.learning.design.solid;

public class SolidDemo {
    public static void main(String[] args) {
        InMemoryProducts storage = new InMemoryProducts();
        storage.save(new Product("P001", 1000));
        System.out.println("Standard quote cents: " + new CheckoutService(storage, new StandardShipping()).quoteCents("P001", 500));
        System.out.println("Express quote cents: " + new CheckoutService(storage, new ExpressShipping()).quoteCents("P001", 500));
        // OCP: another implementation selected here without editing CheckoutService.
        ShippingPolicy pickup = weight -> {
            if (weight <= 0) throw new IllegalArgumentException("Weight must be positive");
            return 0;
        };
        System.out.println("Pickup quote cents: " + new CheckoutService(storage, pickup).quoteCents("P001", 500));
        System.out.println("Missing lookup is empty: " + storage.findByCode("MISSING").isEmpty());
    }
}
