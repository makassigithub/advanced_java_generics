package org.example.service;

import org.example.core.BaseNotification;
import org.example.core.PRIORITY;
import org.example.core.Prioritizable;

// N must satisfy BOTH bounds declared in PriorityService: BaseNotification AND Prioritizable
public class EmailNotificationService<N extends BaseNotification & Prioritizable> implements PriorityService<N, String> {

    @Override
    public String sendIfHighPriority(N notification) {
        if (notification.getPriority() == PRIORITY.HIGH) {
            String log = notification.toLogString();
            System.out.println("[HIGH PRIORITY] " + log);
            return log;
        }
        System.out.println("[SKIPPED] Notification " + notification.getId() + " is not high priority.");
        return null;
    }
}

/*
1. Implement PriorityService as a concrete class.
   -> Done above: EmailNotificationService<N extends BaseNotification & Prioritizable>

2. Explain why SmsNotification cannot be used with PriorityService.
   -> PriorityService requires N extends BaseNotification & Prioritizable.
      SmsNotification only extends BaseNotification — it does NOT implement Prioritizable,
      so it fails the second bound. The compiler rejects it at the call site.

3. What does the compiler erase N to at runtime given N extends BaseNotification & Prioritizable?
   -> N is erased to BaseNotification (the leftmost bound). The Prioritizable bound is used
      only for compile-time checking; at runtime N is treated as BaseNotification.
*/
