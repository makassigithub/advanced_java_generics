package org.example.service;

import org.example.core.BaseNotification;

import java.util.List;

public interface NotificationService<N extends BaseNotification, R> {
    R send(N notification);
    List<R> sendAll(List<N> notifications);
}

/*
1. What does N extends BaseNotification guarantee inside the interface methods?
     N extends BaseNotification garanties that this service only works on Subclasses of BaseNotification Type
2. Why is R unbounded? What could it represent in practice?
    R is unbounded because it is  the return type of a sent notification and could be any type meaning success of failure.
3. Could you replace BaseNotification with the Loggable interface as the bound? What would change?
    Yes I could replace BaseNotification with Loggable. This would make notifications to lose all the properties of a
    Notification and Will also not be identifiable
4. Is List<N> a reifiable type? Why or why not?
    No. List<N> is Not reifiable as generics as remove at compile time by type erasure.
*/