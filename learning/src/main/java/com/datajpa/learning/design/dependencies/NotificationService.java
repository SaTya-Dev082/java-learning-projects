package com.datajpa.learning.design.dependencies;

public interface NotificationService {
    void send(String recipient, String message);
}
