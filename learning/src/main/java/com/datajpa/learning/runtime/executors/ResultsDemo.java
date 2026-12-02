package com.datajpa.learning.runtime.executors;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ResultsDemo {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            executor.execute(() -> System.out.println("execute: Runnable has no returned Future"));
            Callable<String> report = () -> "Report ready";
            Future<String> result = executor.submit(report);
            Future<?> action = executor.submit(() -> { System.out.println("submit: Runnable action"); });
            System.out.println("Callable result: " + result.get());
            System.out.println("Runnable result: " + action.get()); // null for this overload.

            Future<String> failed = executor.submit(() -> {
                throw new IllegalStateException("Report failed");
            });
            try {
                failed.get();
                throw new AssertionError("Expected task failure");
            } catch (ExecutionException exception) {
                Throwable cause = exception.getCause(); // NOT submit().
                if (!(cause instanceof IllegalStateException)) throw new AssertionError(cause);
                System.out.println("getCause: " + cause.getClass().getSimpleName() + ": " + cause.getMessage());
            }
            System.out.println("Failed future isDone: " + failed.isDone()); // true, not success.
        } // Java 21 close() shuts down and waits; tasks here are finite.
    }
}
