package org.example.impl;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import org.example.core.BaseNotification;
import org.example.core.PRIORITY;
import org.example.core.Prioritizable;

@SuperBuilder
@Getter
public class EmailNotification extends BaseNotification implements Prioritizable {
    private String subject;  // fixed: was 'Subject' (violates Java naming convention)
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
