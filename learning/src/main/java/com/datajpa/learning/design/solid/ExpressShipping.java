package com.datajpa.learning.design.solid;

public final class ExpressShipping implements ShippingPolicy {
    @Override
    public long feeCents(long weightGrams) {
        if (weightGrams <= 0) throw new IllegalArgumentException("Weight must be positive");
        return 700;
    }
}
