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

/*
1. Can you call printAllLogs with a List<EmailNotification>? Why?
   YES. List<EmailNotification> is a subtype of List<? extends BaseNotification> because
   the wildcard allows any list whose element type is BaseNotification or a subclass.
   This is the "producer extends" rule (PECS).

2. Can you add a new EmailNotification inside this method? Why or why not?
   NO. The parameter type is List<? extends BaseNotification> — a wildcard with an upper bound.
   The compiler cannot know the exact type (could be List<SmsNotification>, List<PushNotification>, etc.),
   so it refuses all add() calls (except null) to preserve type safety. The list is read-only here.

3. What is the difference between List<? extends BaseNotification> and List<BaseNotification>?
   - List<BaseNotification> only accepts a List whose declared type is exactly List<BaseNotification>.
     You cannot pass a List<EmailNotification> to it even though EmailNotification IS-A BaseNotification
     (generics are invariant, not covariant).
   - List<? extends BaseNotification> accepts a List<BaseNotification>, List<EmailNotification>,
     List<SmsNotification>, etc. — any list of a BaseNotification subtype. It is read-only (no adds).

4. Is List<? extends BaseNotification> reifiable?
   NO. It is a parameterized type with a bounded wildcard. The type argument is erased at runtime,
   so the JVM cannot distinguish List<? extends BaseNotification> from a raw List at runtime.
   Non-reifiable types cannot be used in instanceof checks or array creation.
*/
