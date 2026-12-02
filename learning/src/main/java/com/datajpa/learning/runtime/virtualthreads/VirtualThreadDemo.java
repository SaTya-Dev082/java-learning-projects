package com.datajpa.learning.runtime.virtualthreads;

public class VirtualThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread first = Thread.startVirtualThread(() ->
                System.out.println("Virtual: " + Thread.currentThread().isVirtual()));
        first.join();
        Thread named = Thread.ofVirtual().name("report-task").unstarted(() ->
                System.out.println("Named task: " + Thread.currentThread().getName()));
        System.out.println("Before start: " + named.getState());
        System.out.println("Daemon: " + named.isDaemon());
        named.start();
        named.join();
        System.out.println("After join: " + named.getState());
    }
}
