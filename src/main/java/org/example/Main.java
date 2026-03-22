package org.example;

import org.example.core.BaseNotification;
import org.example.core.NotificationFactory;
import org.example.core.PRIORITY;
import org.example.impl.EmailNotification;
import org.example.impl.PushNotification;
import org.example.impl.SmsNotification;
import org.example.service.EmailNotificationService;
import org.example.service.LoggingNotificationService;
import org.example.service.PriorityService;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmailNotification email = EmailNotification
                .builder().id("N001")
                .message("Hello!")
                .Subject("Welcome")
                .recipient("alice@example.com")
                .priority(PRIORITY.HIGH)
                .build();

        SmsNotification sms = SmsNotification.builder().
                id("N002")
                .recipient("bob@example.com")
                .phoneNumber("+15141234567")
                .message("Your code is 1234")
                .build();

        PushNotification push = PushNotification.builder()
                .id("N003").
                recipient("carol@example.com")
                .message("New message!")
                .deviceId("device-token-xyz")
                .build();

        LoggingNotificationService<EmailNotification> emailNotifService =
                new LoggingNotificationService<>();
        String result = emailNotifService.send(email);
        System.out.println(result);

        var notifications = List.of(email, sms, push);
        LoggingNotificationService<BaseNotification> loginNotifService = new LoggingNotificationService<>();
        loginNotifService.sendAll(notifications);

        var priorityService  = new EmailNotificationService<>();
        priorityService.sendIfHighPriority(email);

        try {
            var notif1 = NotificationFactory.create(SmsNotification.class, "N004","makassi@live.fr","test-sms-notification");
           System.out.println("Sent notification: "+loginNotifService.send(notif1));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}