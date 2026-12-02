package com.datajpa.learning.runtime.futures;

import java.util.concurrent.*;

public class FailureTimeoutDemo {
    public static void main(String[] args) {
        CompletableFuture<String> failed = CompletableFuture.failedFuture(new IllegalStateException("Unavailable"));
        System.out.println(failed.exceptionally(error -> "Fallback").join());
        System.out.println(failed.handle((value, error) -> error == null ? value : "Failed").join());
        try {
            failed.whenComplete((value, error) -> System.out.println("Observed failure")).join();
            throw new AssertionError("Failure lost");
        } catch (CompletionException error) {
            if (!(error.getCause() instanceof IllegalStateException)) throw error;
        }
        CompletableFuture<String> pending = new CompletableFuture<>();
        try {
            pending.orTimeout(0, TimeUnit.SECONDS).join();
            throw new AssertionError("Timeout missing");
        } catch (CompletionException error) {
            if (!(error.getCause() instanceof TimeoutException)) throw error;
            System.out.println("Timed out");
        }
        String fallback = new CompletableFuture<String>().completeOnTimeout("Timed fallback", 0, TimeUnit.SECONDS).join();
        System.out.println(fallback);
        CompletableFuture<String> promise = new CompletableFuture<>();
        if (!promise.complete("Ready") || promise.complete("Too late")) throw new AssertionError();
        System.out.println(promise.join());
        CompletableFuture<String> cancelled = new CompletableFuture<>();
        cancelled.cancel(true); // Cancels result, not an automatic interrupt of underlying work.
        try { cancelled.join(); }
        catch (CancellationException expected) { System.out.println("Cancelled result"); }
        try {
            CompletableFuture.anyOf(failed, new CompletableFuture<String>()).join();
            throw new AssertionError();
        } catch (CompletionException expected) { System.out.println("anyOf can fail first"); }
    }
}
