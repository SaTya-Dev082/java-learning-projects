package com.datajpa.learning.design.solid;

public final class StandardShipping implements ShippingPolicy {
    @Override
    public long feeCents(long weightGrams) {
        if (weightGrams <= 0) throw new IllegalArgumentException("Weight must be positive");
        return 300; // Teaching flat rate, not a real courier price.
    }
}
