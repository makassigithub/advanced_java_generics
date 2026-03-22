package org.example.core;

public class NotificationFactory {

    public static <N extends BaseNotification> N create(
            Class<N> type,
            String id,
            String recipient,
            String message
    ) throws  Exception {
        return type.getDeclaredConstructor().newInstance();
    }
    /*
        What problem does non-reifiability cause here?
        Creating a notification by reflection does not allow to determine de type of Notification being created at runtime.

    */
}
