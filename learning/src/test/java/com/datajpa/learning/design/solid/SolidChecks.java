package com.datajpa.learning.design.solid;

import java.util.Optional;

public class SolidChecks {
    public static void main(String[] args) {
        Product product = new Product("P001", 1000);
        InMemoryProducts storage = new InMemoryProducts();
        storage.save(product);
        ProductReader fake = code -> "P001".equals(code) ? Optional.of(product) : Optional.empty();
        // LSP: use the SAME behavior contract checks for real storage and test fake.
        for (ProductReader reader : new ProductReader[] {storage, fake}) {
            if (!reader.findByCode("P001").orElseThrow().equals(product)
                    || !reader.findByCode("MISSING").isEmpty()) throw new AssertionError("Reader contract violated");
            for (ShippingPolicy policy : new ShippingPolicy[] {new StandardShipping(), new ExpressShipping()}) {
                if (policy.feeCents(1) < 0) throw new AssertionError("Negative fee");
                rejects(IllegalArgumentException.class, () -> policy.feeCents(0));
                rejects(IllegalArgumentException.class, () -> policy.feeCents(-1));
                long quote = new CheckoutService(reader, policy).quoteCents("P001", 500);
                if (quote != 1000 + policy.feeCents(500)) throw new AssertionError("Wrong quote");
            }
        }
        CheckoutService checkout = new CheckoutService(storage, new StandardShipping());
        rejects(IllegalArgumentException.class, () -> checkout.quoteCents("MISSING", 500));
        rejects(IllegalArgumentException.class, () -> checkout.quoteCents("P001", 0));
        rejects(NullPointerException.class, () -> new CheckoutService(null, new StandardShipping()));
        // Deliberately broken implementation: method signature compiles, behavior violates LSP.
        ProductReader broken = code -> null;
        rejects(NullPointerException.class, () -> new CheckoutService(broken, new StandardShipping()).quoteCents("P001", 500));
        rejects(IllegalStateException.class, () -> new CheckoutService(storage, weight -> -1).quoteCents("P001", 500));
        ProductReader expensive = code -> Optional.of(new Product(code, Long.MAX_VALUE));
        rejects(ArithmeticException.class, () -> new CheckoutService(expensive, new StandardShipping()).quoteCents("P001", 500));
        System.out.println("PASS: reader/policy substitution, quote results, missing product, validation, broken contracts and overflow");
    }

    private static void rejects(Class<? extends RuntimeException> type, Runnable action) {
        try { action.run(); }
        catch (RuntimeException actual) {
            if (type.isInstance(actual)) return;
            throw actual;
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
