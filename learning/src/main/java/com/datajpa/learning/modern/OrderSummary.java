package com.datajpa.learning.modern;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

public record OrderSummary(String id, List<ProductSummary> items, Instant createdAt) {
    public OrderSummary {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Order ID required.");
        items = List.copyOf(items); // Defensive structural copy; rejects null list/elements.
        Objects.requireNonNull(createdAt);
    }
}
