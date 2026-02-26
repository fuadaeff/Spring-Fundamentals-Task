package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NotificationService {

    private final List<NotificationChannel> channels;

    @Autowired
    public NotificationService(List<NotificationChannel> channels) {
        this.channels = channels;
    }

    public void sendAll(String message) {
        for (NotificationChannel channel : channels) {
            channel.send(message);
        }
    }

}
