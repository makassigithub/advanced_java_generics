package org.example.service;

import org.example.core.BaseNotification;
import org.example.core.Prioritizable;

public interface PriorityService<N extends BaseNotification & Prioritizable, R> {
    R sendIfHighPriority(N notification);
}
