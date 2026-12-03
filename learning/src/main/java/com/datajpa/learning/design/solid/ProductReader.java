package com.datajpa.learning.design.solid;

import java.util.Optional;

// ISP: checkout only needs reading. Never return null; missing -> Optional.empty().
public interface ProductReader {
    Optional<Product> findByCode(String code);
}
