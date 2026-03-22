package org.example.service;

import org.example.core.BaseNotification;

import java.util.List;

public interface NotificationService<N extends BaseNotification, R> {
    R send(N notification);
    List<R> sendAll(List<N> notifications);
}

/*
1. What does N extends BaseNotification guarantee inside the interface methods?
   It guarantees that any N passed into send() or sendAll() is at least a BaseNotification.
   This means we can safely call any BaseNotification method (toLogString(), getId(), getChannel(), etc.)
   on N without casting, because the compiler knows the lower bound of N's type.

2. Why is R unbounded? What could it represent in practice?
   R is the return type of a send operation and intentionally left open so implementations can decide.
   In practice R could be: String (a log line), Boolean (success/failure), a ResponseEntity,
   a CompletableFuture, a custom Result/Receipt object, void-wrapper, etc.

3. Could you replace BaseNotification with the Loggable interface as the bound? What would change?
   Technically yes — N extends Loggable would still give access to toLogString() and getId().
   BUT you would lose access to getChannel(), getRecipient(), getMessage(), and any other
   BaseNotification-specific methods inside the interface. The bound also becomes less expressive:
   any Loggable thing (not just notifications) could be passed in.

4. Is List<N> a reifiable type? Why or why not?
   NO. List<N> is a parameterized generic type. At runtime type erasure removes N, leaving a raw List.
   The JVM cannot distinguish List<EmailNotification> from List<SmsNotification> at runtime.
   Only raw types (List), unbounded wildcards (List<?>), and primitive arrays are reifiable.
*/