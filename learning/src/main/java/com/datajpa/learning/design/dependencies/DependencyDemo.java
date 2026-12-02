package com.datajpa.learning.design.dependencies;

public class DependencyDemo {
    public static void main(String[] args) {
        NotificationService notifications = new ConsoleNotification();
        OrderService orders = new OrderService(notifications);
        orders.confirmOrder("ORD-001", "student@example.com");
    }
}
