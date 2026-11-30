package com.datajpa.learning.modern;

import java.util.Locale;

// Record accessors: code(), name(), category(), priceCents(), stock().
public record ProductSummary(String code, String name, String category, long priceCents, int stock)
        implements HasCode {
    // Compact constructor: validate/normalize PARAMETERS; Java assigns fields afterwards.
    public ProductSummary {
        if (code == null || code.isBlank() || name == null || name.isBlank()
                || category == null || category.isBlank() || priceCents < 0 || stock < 0) {
            throw new IllegalArgumentException("Code/name/category required; price and stock must not be negative.");
        }
        code = code.trim().toUpperCase(Locale.ROOT);
        name = name.trim();
        category = category.trim();
    }

    public ProductSummary(String code, String name) {
        this(code, name, "Uncategorized", 0, 0);
    }

    public String displayLabel() {
        return code + " - " + name;
    }
}
