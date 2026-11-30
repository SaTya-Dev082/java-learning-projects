package com.datajpa.learning.modern;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class ProductCatalog {
    private final Map<String, ProductSummary> products = new LinkedHashMap<>();

    public ProductCatalog(List<ProductSummary> initial) {
        for (ProductSummary product : initial) {
            if (products.putIfAbsent(product.code(), product) != null) {
                throw new IllegalArgumentException("Duplicate code: " + product.code());
            }
        }
    }

    public Optional<ProductSummary> findByCode(String code) {
        return Optional.ofNullable(products.get(code)); // Empty means not found, not a failed database call.
    }
}
