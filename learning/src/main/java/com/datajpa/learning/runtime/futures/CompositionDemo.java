package com.datajpa.learning.runtime.futures;

import java.util.concurrent.*;

public class CompositionDemo {
    public static void main(String[] args) {
        try (ExecutorService pool = Executors.newFixedThreadPool(2)) {
            CompletableFuture<String> product = CompletableFuture.supplyAsync(() -> "Coffee", pool);
            CompletableFuture<Integer> fee = CompletableFuture.supplyAsync(() -> 200, pool);
            String quote = product.thenCombine(fee, (name, cents) -> name + ": " + cents)
                    .thenApplyAsync(String::toUpperCase, pool).join();
            if (!quote.equals("COFFEE: 200")) throw new AssertionError(quote);
            System.out.println(quote);
            String detail = product.thenCompose(name -> CompletableFuture.supplyAsync(() -> name + " detail", pool)).join();
            System.out.println(detail);
            CompletableFuture.allOf(product, fee).join();
            product.thenAccept(System.out::println).thenRun(() -> System.out.println("Finished")).join();
        }
    }
}
