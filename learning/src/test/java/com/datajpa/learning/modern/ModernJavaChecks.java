package com.datajpa.learning.modern;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;
import java.util.stream.*;

public class ModernJavaChecks {
    public static void main(String[] args) throws IOException {
        functionalChecks();
        streamChecks();
        optionalChecks();
        dateChecks();
        recordChecks();
        System.out.println("PASS: Modern Java functions, stream lifecycle, collectors, fallback laziness, time boundaries and records.");
    }

    private static void functionalChecks() {
        int minimum = 5;
        Predicate<Integer> threshold = n -> n >= minimum;
        check(threshold.test(5) && !threshold.test(4), "Captured threshold boundary.");
        AtomicInteger calls = new AtomicInteger();
        Predicate<String> notNull = Objects::nonNull;
        Predicate<String> nonBlank = value -> { calls.incrementAndGet(); return !value.isBlank(); };
        check(!notNull.and(nonBlank).test(null) && calls.get() == 0, "and short-circuits.");
        check(notNull.or(nonBlank).test("A") && calls.get() == 0, "or short-circuits.");
        check(notNull.negate().test(null), "negate.");
        Function<String, String> trim = String::trim;
        Function<String, Integer> length = String::length;
        check(trim.andThen(length).apply(" Tea ") == 3 && length.compose(trim).apply(" Tea ") == 3, "Function order.");
        Consumer<String> failed = value -> { throw new IllegalArgumentException("failure"); };
        Consumer<String> after = value -> calls.incrementAndGet();
        rejects(IllegalArgumentException.class, () -> failed.andThen(after).accept("A"));
        check(calls.get() == 0, "Consumer second action skipped after failure.");
        Supplier<List<String>> factory = ArrayList::new;
        check(factory.get() != factory.get(), "Constructor supplier makes fresh objects.");
        BinaryOperator<Integer> add = Math::addExact;
        check(add.apply(10, 5) == 15, "Binary operator.");
        rejects(ArithmeticException.class, () -> add.apply(Integer.MAX_VALUE, 1));
        String text = "Coffee";
        Supplier<Integer> bound = text::length;
        check(bound.get() == 6 && length.apply(text) == 6, "Bound vs unbound references.");
    }

    private static void streamChecks() throws IOException {
        List<ProductSummary> products = DemoData.products();
        check(StreamDemo.availableNames(products, 2).equals(List.of("Tea", "Milk")), "Availability, tie order and limit.");
        check(products.size() == 4 && products.get(2).stock() == 0, "Pipeline must not mutate source.");
        check(Stream.of(0, 5, 10, -1).filter(n -> n > 0).map(n -> n * 2).toList().equals(List.of(10, 20)), "Filter/map.");
        check(Stream.of(List.of("A", "B"), List.of("C")).flatMap(List::stream).toList()
                .equals(List.of("A", "B", "C")), "flatMap flattening.");
        check(Stream.of("A", "A", "B", "C").distinct().skip(1).limit(2).toList().equals(List.of("B", "C")), "distinct/skip/limit.");
        AtomicInteger visits = new AtomicInteger();
        Stream<Integer> lazy = Stream.of(1, 2).filter(n -> { visits.incrementAndGet(); return n > 1; });
        check(visits.get() == 0, "No traversal before terminal.");
        check(lazy.toList().equals(List.of(2)) && visits.get() == 2, "Terminal triggers needed traversal.");
        rejects(IllegalStateException.class, () -> lazy.count());
        check(!Stream.<Integer>empty().anyMatch(n -> true)
                && Stream.<Integer>empty().allMatch(n -> false)
                && Stream.<Integer>empty().noneMatch(n -> true), "Empty matching semantics.");
        check(Stream.<Integer>empty().findFirst().isEmpty(), "Empty findFirst.");
        rejects(UnsupportedOperationException.class, () -> products.stream().toList().clear());
        Map<String, Long> counts = products.stream().collect(Collectors.groupingBy(ProductSummary::category, Collectors.counting()));
        check(counts.equals(Map.of("Drinks", 3L, "Food", 1L)), "Grouping counts.");
        Map<Boolean, List<ProductSummary>> partition = products.stream().collect(Collectors.partitioningBy(p -> p.stock() > 0));
        check(partition.get(true).size() == 3 && partition.get(false).size() == 1, "Both partitions.");
        rejects(IllegalStateException.class, () -> Stream.of(products.get(0), products.get(0))
                .collect(Collectors.toMap(ProductSummary::code, Function.identity())));
        check(products.stream().mapToLong(ProductSummary::stock).sum() == 18, "Primitive sum.");
        check(Stream.of(10, 20, 30).reduce(0, Integer::sum) == 60, "Reduction.");
        check(IntStream.rangeClosed(1, 100).parallel().sum() == 5050, "Stateless associative parallel calculation.");
        Path file = Files.createTempFile("modern-checks-", ".txt");
        try {
            Files.writeString(file, "A\n\nB\n");
            try (Stream<String> lines = Files.lines(file)) {
                check(lines.filter(line -> !line.isBlank()).count() == 2, "Resource-backed stream.");
            }
        } finally { Files.deleteIfExists(file); }
    }

    private static void optionalChecks() {
        rejects(NullPointerException.class, () -> Optional.of(null));
        check(Optional.ofNullable(null).isEmpty(), "Nullable becomes empty.");
        AtomicInteger calls = new AtomicInteger();
        Supplier<String> fallback = () -> { calls.incrementAndGet(); return "Unknown"; };
        check(Optional.of("Dara").orElse(fallback.get()).equals("Dara") && calls.get() == 1, "orElse evaluates argument eagerly.");
        check(Optional.of("Dara").orElseGet(fallback).equals("Dara") && calls.get() == 1, "Present orElseGet skips supplier.");
        check(Optional.<String>empty().orElseGet(fallback).equals("Unknown") && calls.get() == 2, "Empty invokes supplier.");
        check(Optional.of("  ").map(String::trim).filter(s -> !s.isEmpty()).orElse("Unknown").equals("Unknown"), "Normalization/filter fallback.");
        check(Optional.of("A").map(s -> null).isEmpty(), "map null becomes empty.");
        rejects(NullPointerException.class, () -> Optional.of("A").flatMap(s -> null));
        check(Optional.of(" A ").flatMap(s -> Optional.of(s.trim())).orElseThrow().equals("A"), "flatMap.");
        check(Optional.<String>empty().or(() -> Optional.of("DB")).orElseThrow().equals("DB"), "Optional fallback.");
        rejects(NoSuchElementException.class, () -> Optional.empty().get());
        ProductCatalog catalog = new ProductCatalog(DemoData.products());
        check(catalog.findByCode("P001").map(ProductSummary::name).orElseThrow().equals("Coffee"), "Lookup.");
        rejects(OptionalDemo.ProductNotFoundException.class, () -> catalog.findByCode("MISSING")
                .orElseThrow(() -> new OptionalDemo.ProductNotFoundException("MISSING")));
        check(IntStream.empty().average().isEmpty(), "No average is not a zero average.");
    }

    private static void dateChecks() {
        LocalDate date = LocalDate.of(2026, 11, 28);
        check(date.plusDays(3).equals(LocalDate.of(2026, 12, 1)) && date.getDayOfMonth() == 28, "Dates immutable.");
        Instant expiry = Instant.parse("2026-11-28T03:00:00Z");
        for (long offset : new long[] {-1, 0, 1}) {
            ExpiryService service = new ExpiryService(Clock.fixed(expiry.plusSeconds(offset), ZoneOffset.UTC));
            check(service.isExpired(expiry) == (offset >= 0), "Before/equal/after expiry.");
        }
        ExpiryService service = new ExpiryService(Clock.fixed(expiry, ZoneOffset.UTC));
        check(service.expiresAfter(Duration.ofMinutes(15)).equals(expiry.plusSeconds(900)), "Expiry duration.");
        rejects(IllegalArgumentException.class, () -> service.expiresAfter(Duration.ZERO));
        ZonedDateTime local = expiry.atZone(ZoneId.of("Asia/Phnom_Penh"));
        check(local.getHour() == 10 && local.toInstant().equals(expiry), "Same instant in Phnom Penh.");
        ZonedDateTime utc = local.withZoneSameInstant(ZoneOffset.UTC);
        check(local.isEqual(utc) && !local.equals(utc), "Timeline equality vs full zoned equality.");
        DateTimeFormatter strict = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
        rejects(DateTimeParseException.class, () -> LocalDate.parse("31/02/2026", strict));
        check(LocalDate.parse("29/02/2024", strict).getDayOfMonth() == 29, "Valid leap date.");
        ZoneId zone = ZoneId.of("America/New_York");
        check(zone.getRules().getValidOffsets(LocalDateTime.of(2026, 3, 8, 2, 30)).isEmpty(), "DST gap.");
        check(zone.getRules().getValidOffsets(LocalDateTime.of(2026, 11, 1, 1, 30)).size() == 2, "DST overlap.");
        ZonedDateTime before = ZonedDateTime.of(2026, 3, 7, 12, 0, 0, 0, zone);
        check(Duration.between(before, before.plusDays(1)).toHours() == 23, "Calendar day differs from 24h across DST.");
    }

    private static void recordChecks() {
        ProductSummary first = new ProductSummary(" p001 ", " Coffee ", "Drinks", 300, 10);
        ProductSummary second = new ProductSummary("P001", "Coffee", "Drinks", 300, 10);
        check(first != second && first.equals(second) && first.hashCode() == second.hashCode(), "Record identity/equality/hash.");
        check(first.code().equals("P001") && first.name().equals("Coffee"), "Compact constructor normalization.");
        check(!first.equals(new ProductSummary("P001", "Coffee", "Drinks", 400, 10)), "All components participate.");
        check(((HasCode) first).code().equals("P001"), "Record implements interface.");
        check(new ProductSummary("DRAFT", "Draft").priceCents() == 0, "Delegating constructor.");
        rejects(IllegalArgumentException.class, () -> new ProductSummary("A", "Coffee", "Drinks", -1, 1));
        List<ProductSummary> source = new ArrayList<>(List.of(first));
        OrderSummary order = new OrderSummary("ORD-001", source, Instant.EPOCH);
        source.clear();
        check(order.items().size() == 1, "Defensive copy independent of source structure.");
        rejects(UnsupportedOperationException.class, () -> order.items().clear());
        rejects(NullPointerException.class, () -> new OrderSummary("ORD-001", Arrays.asList(first, null), Instant.EPOCH));
        check(!new RecordsDemo.ArrayValue(new int[] {1}).equals(new RecordsDemo.ArrayValue(new int[] {1})), "Array components use identity.");
        List<String> mutable = new ArrayList<>();
        RecordsDemo.SharedList shared = new RecordsDemo.SharedList(mutable);
        mutable.add("A");
        check(shared.codes().equals(List.of("A")), "Record alone is shallow.");
        ApiResponse<List<ProductSummary>> response = new ApiResponse<>("Success", order.items());
        check(response.data().get(0).name().equals("Coffee"), "Generic record preserves type.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void rejects(Class<? extends RuntimeException> type, Runnable action) {
        try { action.run(); }
        catch (RuntimeException actual) {
            if (type.isInstance(actual)) return;
            throw actual;
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
