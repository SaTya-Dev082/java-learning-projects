package com.datajpa.learning.runtime.executors;

import java.util.List;
import java.util.concurrent.*;

public class BulkTasksDemo {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Callable<String> first = () -> "Report A";
        Callable<String> second = () -> { throw new IllegalArgumentException("Bad report input"); };
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            List<Future<String>> results = executor.invokeAll(List.of(first, second));
            for (int i = 0; i < results.size(); i++) {
                try {
                    System.out.println("invokeAll[" + i + "]: " + results.get(i).get());
                } catch (ExecutionException exception) {
                    System.out.println("invokeAll[" + i + "] cause: " + exception.getCause().getMessage());
                }
            }
            // One failure does not prevent invokeAny returning a successful task's result.
            String winner = executor.invokeAny(List.of(second, first));
            System.out.println("invokeAny successful result: " + winner);
        }
    }
}
