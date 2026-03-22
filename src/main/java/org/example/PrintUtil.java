package org.example;

import org.example.core.BaseNotification;

import java.util.List;

public class PrintUtil {
    public static void printAllLogs(List<? extends BaseNotification> notifications) {
        for (BaseNotification notification : notifications) {
            System.out.println(notification.toLogString());
        }
    }
}

/* Can you call printAllLogs with a List<EmailNotification>? Why?
    Yes, because EmailNotification is also a BaseNotification

  2. Can you add a new EmailNotification inside this method? Why or why not?
    Yes because EmailNotification is also a BaseNotification

  3. What is the difference between List<? extends BaseNotification> and List<BaseNotification>?
    List<? extends BaseNotification> and List<BaseNotification>? are the same

  4. Is List<? extends BaseNotification> reifiable?
    No, because it is a bounded type that is to be affected by type erasure.

 */