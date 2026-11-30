package com.datajpa.learning.modern;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaDemo {
    public static void main(String[] args) {
        System.out.println("\n=== 1. Lambda: syntax, return, capture, collections ===");
        Supplier<String> noParameter = () -> "Hello";
        Predicate<Integer> expression = number -> number > 0;
        Predicate<Integer> block = (Integer number) -> {
            return number > 0; // Block must return the boolean required by Predicate.
        };
        Consumer<String> action = text -> System.out.println(text);
        action.accept(noParameter.get());
        System.out.println("Expression/block: " + expression.test(5) + "/" + block.test(-1));

        int minimum = 5; // Effectively final: never reassigned.
        Predicate<Integer> enoughStock = stock -> stock >= minimum;
        System.out.println("Captured threshold: " + enoughStock.test(10));
        List<String> logs = new ArrayList<>();
        Consumer<String> record = message -> logs.add(message); // Reference final, object mutable.
        record.accept("Order created");
        System.out.println("Side effect: " + logs);

        List<String> names = new ArrayList<>(List.of("Dara", "", "Sophea"));
        names.removeIf(name -> name.isBlank());
        names.forEach(name -> System.out.println("Name: " + name));
        List<String> codes = new ArrayList<>(List.of(" p002 ", " p001 "));
        codes.replaceAll(code -> code.trim().toUpperCase(Locale.ROOT));
        codes.sort((first, second) -> first.compareTo(second));
        System.out.println("Normalized and sorted: " + codes);
        // Lambda needs a target interface type; `var f = x -> x;` is not valid.
    }
}
