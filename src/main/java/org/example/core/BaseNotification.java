package org.example.core;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
public abstract  class BaseNotification implements Loggable {
    private final String id;
    private final String recipient;
    private final String message;

    @Override
    public String toLogString() {
        return "[" + id + "] To: " +  recipient+ "|" + message;
    }

    @Override
    public String getId() {
       return id;
    }

    public abstract String getChannel();
}
