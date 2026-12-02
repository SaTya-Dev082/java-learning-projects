package com.datajpa.learning.design.dependencies;

/** Local simulation, not a real email provider. */
public final class ConsoleNotification implements NotificationService {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Notification to " + recipient + ": " + message);
    }
}
