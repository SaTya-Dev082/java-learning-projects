package com.datajpa.learning.modern;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import java.util.stream.IntStream;

public class OptionalDemo {
    public static class ProductNotFoundException extends RuntimeException {
        private static final long serialVersionUID = 1L;
        public ProductNotFoundException(String code) { super("Product not found: " + code); }
    }

    private static String loadDefault() {
        System.out.println("Loading fallback");
        return "Unknown";
    }

    public static void main(String[] args) {
        System.out.println("\n=== 4. Optional: absence / lazy fallback / transformations ===");
        Optional<String> present = Optional.of("Dara");
        Optional<String> empty = Optional.ofNullable(null);
        System.out.println("present=" + present.isPresent() + "; empty=" + empty.isEmpty());
        try { Optional.of(null); }
        catch (NullPointerException expected) { System.out.println("Expected Optional.of(null) rejection"); }
        present.ifPresent(System.out::println);
        empty.ifPresentOrElse(System.out::println, () -> System.out.println("Nothing found"));
        System.out.println("orElse result: " + present.orElse(loadDefault())); // Fallback runs even though unused.
        System.out.println("orElseGet result: " + present.orElseGet(OptionalDemo::loadDefault)); // Does not run.
        System.out.println("Empty fallback: " + empty.orElseGet(OptionalDemo::loadDefault));
        System.out.println("Blank normalization: " + Optional.of("   ").map(String::trim)
                .filter(value -> !value.isEmpty()).orElse("Unknown"));
        Optional<String> mappedNull = present.map(value -> null);
        System.out.println("map null becomes empty: " + mappedNull.isEmpty());
        Optional<Optional<String>> nested = present.map(value -> Optional.of(value.trim()));
        Optional<String> flat = present.flatMap(value -> Optional.of(value.trim()));
        System.out.println("map nested=" + nested + "; flatMap=" + flat);
        Supplier<Optional<String>> secondSource = () -> Optional.of("Database result");
        System.out.println("Optional.or fallback: " + empty.or(secondSource));
        ProductCatalog catalog = new ProductCatalog(DemoData.products());
        System.out.println("Lookup name: " + catalog.findByCode("P001").map(ProductSummary::name).orElse("Unknown"));
        try {
            catalog.findByCode("MISSING").orElseThrow(() -> new ProductNotFoundException("MISSING"));
        } catch (ProductNotFoundException expected) {
            System.out.println("Service boundary: " + expected.getMessage());
        }
        try { empty.get(); }
        catch (NoSuchElementException expected) { System.out.println("Expected empty get rejection"); }
        try { empty.orElseThrow(); }
        catch (NoSuchElementException expected) { System.out.println("Expected empty orElseThrow rejection"); }
        List<String> found = List.of(Optional.of("Coffee"), Optional.<String>empty(), Optional.of("Tea"))
                .stream().flatMap(Optional::stream).toList();
        System.out.println("Optional stream: " + found);
        OptionalDouble average = IntStream.of(10, 20, 30).average();
        System.out.println("Average=" + average.orElse(0) + "; no data=" + IntStream.empty().average().isEmpty());
    }
}
