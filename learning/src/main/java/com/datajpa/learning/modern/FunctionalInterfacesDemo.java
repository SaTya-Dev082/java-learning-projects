package com.datajpa.learning.modern;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.*;

public class FunctionalInterfacesDemo {
    @FunctionalInterface
    public interface DiscountPolicy {
        long apply(long cents);
    }

    // A custom contract can declare a checked exception, unlike Function.apply().
    @FunctionalInterface
    public interface CheckedLoader<T> {
        T load() throws java.io.IOException;
    }

    public static void main(String[] args) {
        System.out.println("\n=== 2. Functional interfaces / composition / method references ===");
        DiscountPolicy noDiscount = cents -> cents;
        System.out.println("Custom policy: " + noDiscount.apply(1000));
        Predicate<String> notNull = value -> value != null;
        Predicate<String> notBlank = value -> !value.isBlank();
        Predicate<String> valid = notNull.and(notBlank); // Short-circuit protects isBlank().
        System.out.println("Null valid=" + valid.test(null) + "; invalid blank=" + valid.negate().test(" "));
        Predicate<String> preferred = name -> name.equals("Coffee");
        Predicate<String> alternative = name -> name.equals("Tea");
        System.out.println("Either preferred: " + preferred.or(alternative).test("Tea"));

        Function<String, String> trim = String::trim;
        Function<String, Integer> length = String::length; // Input becomes receiver.
        System.out.println("andThen=" + trim.andThen(length).apply(" Tea ")
                + "; compose=" + length.compose(trim).apply(" Tea "));
        Function<ProductSummary, String> name = ProductSummary::name;
        System.out.println("Product -> String: " + name.apply(DemoData.products().get(0)));
        Function<String, String> same = Function.identity();
        System.out.println("Identity: " + same.apply("Coffee"));

        Consumer<String> print = System.out::println; // Existing receiver.
        Consumer<String> audit = value -> System.out.println("Audit: " + value);
        print.andThen(audit).accept("Order created");
        Supplier<List<String>> factory = ArrayList::new; // Constructor reference.
        System.out.println("Supplier creates separate lists: " + (factory.get() != factory.get()));
        Supplier<String> deferred = () -> {
            System.out.println("Supplier body runs now");
            return "Fallback";
        };
        System.out.println("Supplier declared; body has not run");
        print.accept(deferred.get());

        UnaryOperator<String> normalize = value -> value.trim().toUpperCase(Locale.ROOT);
        BinaryOperator<Integer> sum = Math::addExact; // Static reference; overflow is rejected.
        System.out.println("Unary=" + normalize.apply(" p001 ") + "; binary=" + sum.apply(10, 5));
        BiPredicate<Integer, Integer> enough = (available, requested) -> requested > 0 && available >= requested;
        BiFunction<String, Integer, String> label = (code, stock) -> code + ": " + stock;
        BiConsumer<String, Integer> display = (code, stock) -> print.accept(label.apply(code, stock));
        System.out.println("BiPredicate: " + enough.test(10, 3));
        display.accept("P001", 10);
        IntPredicate positive = value -> value > 0;
        ToIntFunction<String> primitiveLength = String::length;
        System.out.println("Primitive interfaces: " + positive.test(5) + "/" + primitiveLength.applyAsInt("Tea"));

        Function<String, Integer> parse = Integer::parseInt; // Static reference.
        String fixedText = "Coffee";
        Supplier<Integer> boundLength = fixedText::length; // Bound to existing object; no input.
        System.out.println("Static parse=" + parse.apply("10") + "; bound length=" + boundLength.get());
    }
}
