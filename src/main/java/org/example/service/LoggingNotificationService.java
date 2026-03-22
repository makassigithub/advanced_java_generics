package org.example.service;

import org.example.core.BaseNotification;

import java.util.List;

public class LoggingNotificationService<N extends BaseNotification> implements NotificationService<N, String> {
    @Override
    public String send(N notification) {
       return notification.toLogString();
    }

    @Override
    public List<String> sendAll(List<N> notifications) {
        return notifications.stream().map(this::send).toList();
    }
}
