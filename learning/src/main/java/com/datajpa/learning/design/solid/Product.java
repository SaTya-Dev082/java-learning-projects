package com.datajpa.learning.design.solid;

public record Product(String code, long priceCents) {
    public Product {
        if (code == null || code.isBlank() || priceCents < 0) {
            throw new IllegalArgumentException("Code required; price must not be negative");
        }
    }
}
