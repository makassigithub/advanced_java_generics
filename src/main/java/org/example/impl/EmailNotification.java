package org.example.impl;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import org.example.core.BaseNotification;
import org.example.core.PRIORITY;
import org.example.core.Priotizible;

@SuperBuilder
@Getter
public class EmailNotification extends BaseNotification implements Priotizible {
    private String Subject;
    private PRIORITY priority;


    protected EmailNotification(BaseNotificationBuilder<?, ?> b) {
        super(b);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public PRIORITY getPriority() {
        return priority;
    }
}
