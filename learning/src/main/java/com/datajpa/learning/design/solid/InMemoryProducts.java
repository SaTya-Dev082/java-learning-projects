package com.datajpa.learning.design.solid;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

// SRP: storage only, no shipping calculations or HTTP.
public final class InMemoryProducts implements ProductReader, ProductWriter {
    private final Map<String, Product> products = new HashMap<>();

    @Override
    public Optional<Product> findByCode(String code) {
        return Optional.ofNullable(products.get(Objects.requireNonNull(code)));
    }

    @Override
    public void save(Product product) {
        Objects.requireNonNull(product);
        products.put(product.code(), product); // Explicit upsert semantics for this demo.
    }
}
