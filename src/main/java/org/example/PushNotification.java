package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PushNotification implements NotificationChannel{

    @PostConstruct
    public void init() {
        System.out.println("Connecting to Push server...");
    }

    @Override
    public void send(String message) {
        System.out.println("Sending Push notf: " + message);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Disconnecting from Push server...");
    }
}
