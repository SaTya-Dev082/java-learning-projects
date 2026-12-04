package com.datajpa.learning.design.patterns;

import com.datajpa.learning.design.solid.*;
import java.util.HashMap;
import java.util.Map;

public class PatternsChecks {
    public static void main(String[] args) {
        Map<ShippingResolver.Type, ShippingPolicy> source = new HashMap<>();
        ShippingPolicy standard = new StandardShipping();
        source.put(ShippingResolver.Type.STANDARD, standard);
        ShippingResolver resolver = new ShippingResolver(source);
        source.clear();
        if (resolver.resolve(ShippingResolver.Type.STANDARD) != standard) throw new AssertionError("Resolver snapshot lost");
        rejects(() -> resolver.resolve(ShippingResolver.Type.EXPRESS));
        for (int invalid : new int[] {0, -1}) {
            rejects(() -> new ReportOptions("Sales", invalid));
            rejects(() -> ReportOptions.builder().title("Sales").maxRows(invalid).build());
        }
        rejects(() -> ReportOptions.builder().build());
        rejects(() -> new ReportOptions(" ", 10));
        ReportOptions.Builder builder = ReportOptions.builder().title(" Sales ");
        ReportOptions first = builder.build();
        ReportOptions second = builder.maxRows(50).build();
        if (!first.title().equals("Sales") || first.maxRows() != 100 || second.maxRows() != 50) {
            throw new AssertionError("Builder defaults, normalization or independent results incorrect");
        }
        System.out.println("PASS: strategy selection, defensive map, unsupported type and both construction paths");
    }

    private static void rejects(Runnable action) {
        try { action.run(); }
        catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Invalid operation accepted");
    }
}
