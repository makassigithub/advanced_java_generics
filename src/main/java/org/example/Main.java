package org.example;

import org.example.core.BaseNotification;
import org.example.core.NotificationFactory;
import org.example.core.PRIORITY;
import org.example.impl.EmailNotification;
import org.example.impl.PushNotification;
import org.example.impl.SmsNotification;
import org.example.service.EmailNotificationService;
import org.example.service.LoggingNotificationService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1. Create one of each notification type
        EmailNotification email = EmailNotification.builder()
                .id("N001")
                .message("Hello!")
                .subject("Welcome")           // fixed: was 'Subject' (wrong casing)
                .recipient("alice@example.com")
                .priority(PRIORITY.HIGH)
                .build();

        SmsNotification sms = SmsNotification.builder()
                .id("N002")
                .recipient("bob@example.com")
                .phoneNumber("+15141234567")
                .message("Your code is 1234")
                .build();

        PushNotification push = PushNotification.builder()
                .id("N003")
                .recipient("carol@example.com")
                .message("New message!")
                .deviceId("device-token-xyz")
                .build();

        // 2. Use LoggingNotificationService with EmailNotification
        LoggingNotificationService<EmailNotification> emailNotifService = new LoggingNotificationService<>();
        String result = emailNotifService.send(email);
        System.out.println("send() result: " + result);

        // 3. Use sendAll with a mixed list via LoggingNotificationService<BaseNotification>
        // Must declare as List<BaseNotification> explicitly — List.of() with mixed types infers
        // List<? extends BaseNotification>, which is incompatible with List<N> in sendAll.
        List<BaseNotification> notifications = List.of(email, sms, push);
        LoggingNotificationService<BaseNotification> loggingService = new LoggingNotificationService<>();
        List<String> logs = loggingService.sendAll(notifications);
        System.out.println("sendAll() returned " + logs.size() + " log entries.");

        // Wildcard method — accepts any List<? extends BaseNotification>
        PrintUtil.printAllLogs(notifications);

        // 4. Use PriorityService — only EmailNotification qualifies (implements Prioritizable)
        EmailNotificationService<EmailNotification> priorityService = new EmailNotificationService<>();
        priorityService.sendIfHighPriority(email);

        // 5. Bonus: NotificationFactory with type token
        try {
            SmsNotification notif1 = NotificationFactory.create(
                    SmsNotification.class, "N004", "makassi@live.fr", "test-sms-notification");
            System.out.println("Factory created: " + loggingService.send(notif1));
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
