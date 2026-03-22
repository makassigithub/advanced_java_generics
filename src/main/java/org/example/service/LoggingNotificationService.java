package org.example.service;

import org.example.core.BaseNotification;

import java.util.List;

public class LoggingNotificationService<N extends BaseNotification> implements NotificationService<N, String> {

    @Override
    public String send(N notification) {
        String log = notification.toLogString();
        System.out.println(log);
        return log;
    }

    @Override
    public List<String> sendAll(List<N> notifications) {
        return notifications.stream().map(this::send).toList();
    }
}
