package com.datajpa.learning.design.solid;

// Positive weight -> nonnegative fee in USD cents. Invalid weight -> IllegalArgumentException.
@FunctionalInterface
public interface ShippingPolicy {
    long feeCents(long weightGrams);
}
