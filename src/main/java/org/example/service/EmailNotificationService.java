package org.example.service;

import org.example.core.BaseNotification;
import org.example.core.PRIORITY;
import org.example.impl.EmailNotification;
import org.example.impl.SmsNotification;

public class EmailNotificationService<N extends EmailNotification> implements PriorityService<N, String>{
    @Override
    public String sendIfHighPriority(N notification) {
        if(notification.getPriority() == PRIORITY.HIGH){
            return notification.toLogString();
        }
        return null;
    }
}

/*
1.Implement PriorityService as a concrete class.

2. Explain why SmsNotification (which does NOT implement Prioritizable) cannot be used with
PriorityService.
    PriorityService only works for Notification of types BaseNotification and Prioritizable but SmsNotification is not Prioritizable
3. What does the compiler erase N to at runtime given the bound N extends BaseNotification &
Prioritizable?
N erase to Object with BaseNotification shape and priority and getPriority() fields

*/