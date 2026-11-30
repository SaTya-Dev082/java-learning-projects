package com.datajpa.learning.modern;

import java.util.List;

public final class DemoData {
    private DemoData() { }

    public static List<ProductSummary> products() {
        return List.of(
                new ProductSummary("P001", "Coffee", "Drinks", 300, 10),
                new ProductSummary("P002", "Tea", "Drinks", 200, 5),
                new ProductSummary("P003", "Cake", "Food", 500, 0),
                new ProductSummary("P004", "Milk", "Drinks", 200, 3));
    }
}
