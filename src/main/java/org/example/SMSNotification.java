package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class SMSNotification implements NotificationChannel{

    @PostConstruct
    public void init() {
        System.out.println("Connecting to SMS gateway...");

    }

    @Override
    public void send(String message) {
        System.out.println("SMS sending: " + message);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Disconnecting from SMS gateway...");
    }
}
