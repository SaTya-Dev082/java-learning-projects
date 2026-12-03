package com.datajpa.learning.design.solid;

// A separate write contract, not forced on checkout.
public interface ProductWriter {
    void save(Product product);
}
