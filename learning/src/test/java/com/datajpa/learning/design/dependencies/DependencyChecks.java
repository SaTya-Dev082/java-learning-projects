package com.datajpa.learning.design.dependencies;

public class DependencyChecks {
    private static final class FakeNotification implements NotificationService {
        private int calls;
        private String recipient;
        private String message;

        @Override
        public void send(String recipient, String message) {
            calls++;
            this.recipient = recipient;
            this.message = message;
        }
    }

    public static void main(String[] args) {
        FakeNotification fake = new FakeNotification();
        OrderService orders = new OrderService(fake);
        orders.confirmOrder("ORD-001", "student@example.com");
        if (fake.calls != 1 || !"student@example.com".equals(fake.recipient)
                || !"Order ORD-001 confirmed".equals(fake.message)) {
            throw new AssertionError("Confirmation content or call count incorrect");
        }
        for (String invalid : new String[] {null, "", " "}) {
            try {
                orders.confirmOrder(invalid, "student@example.com");
                throw new AssertionError("Invalid order accepted");
            } catch (IllegalArgumentException expected) { }
            try {
                orders.confirmOrder("ORD-001", invalid);
                throw new AssertionError("Invalid recipient accepted");
            } catch (IllegalArgumentException expected) { }
        }
        if (fake.calls != 1) throw new AssertionError("Invalid input sent notification");
        try {
            new OrderService(null);
            throw new AssertionError("Missing dependency accepted");
        } catch (NullPointerException expected) { }
        NotificationService failing = (recipient, message) -> { throw new IllegalStateException("Provider unavailable"); };
        try {
            new OrderService(failing).confirmOrder("ORD-002", "student@example.com");
            throw new AssertionError("Provider failure was hidden");
        } catch (IllegalStateException expected) { }
        System.out.println("PASS: injection, exact message, validation, missing dependency and failure propagation");
    }
}
