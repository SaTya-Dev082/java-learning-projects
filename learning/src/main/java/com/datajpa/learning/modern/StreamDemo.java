package com.datajpa.learning.modern;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class StreamDemo {
    public static List<String> availableNames(List<ProductSummary> products, int limit) {
        return products.stream()
                .filter(product -> product.stock() > 0)
                .sorted(Comparator.comparingLong(ProductSummary::priceCents).thenComparing(ProductSummary::code))
                .limit(limit)
                .map(ProductSummary::name)
                .toList();
    }

    public static void main(String[] args) throws IOException {
        System.out.println("\n=== 3. Stream pipelines / collectors / lifecycle ===");
        List<ProductSummary> products = DemoData.products();
        System.out.println("Available cheapest 2: " + availableNames(products, 2));
        System.out.println("Array source: " + Arrays.stream(new String[] {"A", "B"}).toList());
        System.out.println("Empty count: " + Stream.empty().count());
        System.out.println("Filter/map: " + Stream.of(0, 5, 10, -1).filter(n -> n > 0).map(n -> n * 2).toList());
        List<List<String>> groups = List.of(List.of("Coffee", "Tea"), List.of("Milk"));
        System.out.println("flatMap: " + groups.stream().flatMap(List::stream).toList());
        System.out.println("distinct/skip/limit: " + Stream.of("A", "A", "B", "C").distinct().skip(1).limit(2).toList());
        System.out.println("count=" + products.stream().count()
                + "; any sold out=" + products.stream().anyMatch(p -> p.stock() == 0)
                + "; all nonnegative=" + products.stream().allMatch(p -> p.stock() >= 0)
                + "; none negative=" + products.stream().noneMatch(p -> p.stock() < 0));
        System.out.println("Empty matches: any=" + Stream.<Integer>empty().anyMatch(n -> n > 0)
                + ", all=" + Stream.<Integer>empty().allMatch(n -> n > 0)
                + ", none=" + Stream.<Integer>empty().noneMatch(n -> n > 0));
        products.stream().findFirst().ifPresent(p -> System.out.println("First: " + p.name()));
        products.stream().findAny().ifPresent(p -> System.out.println("Any: " + p.name()));
        products.stream().min(Comparator.comparingLong(ProductSummary::priceCents))
                .ifPresent(p -> System.out.println("Min price: " + p.name()));
        products.stream().max(Comparator.comparingLong(ProductSummary::priceCents))
                .ifPresent(p -> System.out.println("Max price: " + p.name()));
        List<String> mutable = products.stream().map(ProductSummary::name)
                .collect(Collectors.toCollection(ArrayList::new));
        mutable.add("Extra");
        Set<String> categories = products.stream().map(ProductSummary::category).collect(Collectors.toSet());
        Set<String> ordered = products.stream().map(ProductSummary::category)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println("Mutable list=" + mutable + "; categories(no order guarantee)=" + categories + "; ordered=" + ordered);
        System.out.println("Joining: " + products.stream().map(ProductSummary::name).collect(Collectors.joining(", ")));
        Map<String, ProductSummary> lookup = products.stream().collect(Collectors.toMap(
                ProductSummary::code, Function.identity()));
        System.out.println("toMap lookup: " + lookup.get("P001").name());
        List<ProductSummary> duplicates = List.of(products.get(0), products.get(0));
        try {
            duplicates.stream().collect(Collectors.toMap(ProductSummary::code, Function.identity()));
        } catch (IllegalStateException expected) {
            System.out.println("Expected duplicate-key rejection");
        }
        Map<String, ProductSummary> keepFirst = duplicates.stream().collect(Collectors.toMap(
                ProductSummary::code, Function.identity(), (first, duplicate) -> first, LinkedHashMap::new));
        System.out.println("Explicit keep-first rule: " + keepFirst.keySet());
        System.out.println("Group lists: " + products.stream().collect(Collectors.groupingBy(ProductSummary::category)));
        System.out.println("Group counts: " + products.stream().collect(Collectors.groupingBy(
                ProductSummary::category, Collectors.counting())));
        System.out.println("Partitions: " + products.stream().collect(Collectors.partitioningBy(p -> p.stock() > 0)));
        System.out.println("Stock total=" + products.stream().mapToLong(ProductSummary::stock).sum());
        IntSummaryStatistics statistics = products.stream().mapToInt(ProductSummary::stock).summaryStatistics();
        System.out.println("Statistics: " + statistics);
        System.out.println("Reduce: " + Stream.of(10, 20, 30).reduce(0, Integer::sum));
        List<String> visits = new ArrayList<>();
        Stream<String> lazy = Stream.of("Coffee", "Tea").filter(value -> {
            visits.add(value); // Teaching only: do not rely on side effects in production intermediates.
            return value.length() > 3;
        });
        System.out.println("Before terminal, visits=" + visits);
        System.out.println("After toList: " + lazy.toList() + "; visits=" + visits);
        Stream<String> once = Stream.of("A");
        once.count();
        try {
            once.toList();
        } catch (IllegalStateException expected) {
            System.out.println("Expected reused-stream rejection");
        }
        // peek is for observation/debugging; count may optimize away traversal entirely.
        long count = products.stream().peek(p -> System.out.println("peek may not run: " + p.code())).count();
        System.out.println("count=" + count + " (do not rely on peek side effects)");
        System.out.println("Parallel pure sum: " + IntStream.rangeClosed(1, 100).parallel().sum());
        Stream.of("A", "B").parallel().forEachOrdered(System.out::println);
        Path file = Files.createTempFile("stream-lesson-", ".txt");
        try {
            Files.writeString(file, "Coffee\n\nTea\n");
            try (Stream<String> lines = Files.lines(file)) {
                System.out.println("Nonblank file lines: " + lines.filter(line -> !line.isBlank()).count());
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
