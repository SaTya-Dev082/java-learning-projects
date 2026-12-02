package com.datajpa.learning.design.dependencies;

import java.util.Objects;

public final class OrderService {
    private final NotificationService notifications;

    public OrderService(NotificationService notifications) {
        this.notifications = Objects.requireNonNull(notifications, "Notification dependency required");
    }

    public void confirmOrder(String orderId, String recipient) {
        if (orderId == null || orderId.isBlank() || recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Order ID and recipient required");
        }
        notifications.send(recipient, "Order " + orderId + " confirmed");
    }
}
