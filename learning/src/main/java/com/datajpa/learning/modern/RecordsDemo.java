package com.datajpa.learning.modern;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class RecordsDemo {
    // Deliberately unsafe teaching carriers: records do not deep-copy their components.
    public record SharedList(List<String> codes) { }
    public record ArrayValue(int[] values) { }

    public static void main(String[] args) {
        System.out.println("\n=== 6. Records / validation / defensive copies / equality ===");
        ProductSummary first = new ProductSummary(" p001 ", " Coffee ", "Drinks", 300, 10);
        ProductSummary second = new ProductSummary("P001", "Coffee", "Drinks", 300, 10);
        System.out.println("Accessor=" + first.name() + "; label=" + first.displayLabel());
        System.out.println("identity=" + (first == second) + "; equality=" + first.equals(second));
        System.out.println("Generated toString: " + first);
        HasCode coded = first; // Record implements interface via generated code() accessor.
        System.out.println("Interface code=" + coded.code());
        System.out.println("Extra constructor=" + new ProductSummary("P999", "Draft"));
        try { new ProductSummary("", "Coffee", "Drinks", 300, 1); }
        catch (IllegalArgumentException expected) { System.out.println("Expected invalid record rejection"); }

        List<String> source = new ArrayList<>(List.of("P001"));
        SharedList shared = new SharedList(source);
        source.add("P002");
        System.out.println("Shallow record without copy: " + shared.codes());
        List<ProductSummary> items = new ArrayList<>(List.of(first));
        OrderSummary order = new OrderSummary("ORD-001", items, Instant.parse("2026-11-28T03:00:00Z"));
        items.clear();
        System.out.println("Defensive copy survives source clear: items=" + order.items().size());
        try { order.items().clear(); }
        catch (UnsupportedOperationException expected) { System.out.println("Expected unmodifiable item list rejection"); }
        ApiResponse<List<ProductSummary>> response = new ApiResponse<>("Success", order.items());
        System.out.println("Generic record response: " + response.data());
        System.out.println("Same code, different price equality=" + first.equals(
                new ProductSummary("P001", "Coffee", "Drinks", 400, 10)));
        System.out.println("Arrays are not deep-compared by default="
                + new ArrayValue(new int[] {1}).equals(new ArrayValue(new int[] {1})));
    }
}
