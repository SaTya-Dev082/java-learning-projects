package com.datajpa.learning.design.solid;

import java.util.Objects;

// SRP: quote workflow. DIP: depends on reader/policy contracts, not storage/courier details.
public final class CheckoutService {
    private final ProductReader products;
    private final ShippingPolicy shipping;

    public CheckoutService(ProductReader products, ShippingPolicy shipping) {
        this.products = Objects.requireNonNull(products);
        this.shipping = Objects.requireNonNull(shipping);
    }

    public long quoteCents(String code, long weightGrams) {
        if (code == null || code.isBlank() || weightGrams <= 0) {
            throw new IllegalArgumentException("Code and positive weight required");
        }
        Product product = products.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + code));
        long fee = shipping.feeCents(weightGrams);
        if (fee < 0) throw new IllegalStateException("Shipping contract violated: negative fee");
        return Math.addExact(product.priceCents(), fee);
    }
}
