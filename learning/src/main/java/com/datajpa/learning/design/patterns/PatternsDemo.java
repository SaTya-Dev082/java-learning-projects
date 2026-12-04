package com.datajpa.learning.design.patterns;

import com.datajpa.learning.design.solid.*;
import java.util.Map;

public class PatternsDemo {
    public static void main(String[] args) {
        ShippingResolver resolver = new ShippingResolver(Map.of(
                ShippingResolver.Type.STANDARD, new StandardShipping(),
                ShippingResolver.Type.EXPRESS, new ExpressShipping()));
        InMemoryProducts products = new InMemoryProducts();
        products.save(new Product("P001", 1000));
        // Resolver selects; the selected Strategy calculates; checkout orchestrates.
        CheckoutService checkout = new CheckoutService(products, resolver.resolve(ShippingResolver.Type.EXPRESS));
        System.out.println("Express total cents: " + checkout.quoteCents("P001", 500));
        System.out.println(ReportOptions.builder().title("Sales").maxRows(50).build());
    }
}
