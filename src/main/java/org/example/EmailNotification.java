package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class EmailNotification implements NotificationChannel{

    @PostConstruct
    public void init() {
        System.out.println("Connecting to email server...");
    }


    @Override
    public void send(String message) {
        System.out.println("Sending email: " + message);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Disconnecting from email server...");
    }
}
