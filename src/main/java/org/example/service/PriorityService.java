package org.example.service;

import org.example.core.BaseNotification;
import org.example.core.Priotizible;

public interface PriorityService <N extends BaseNotification & Priotizible, R>{
    R sendIfHighPriority(N notification);
}
