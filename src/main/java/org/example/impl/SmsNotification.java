package org.example.impl;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import org.example.core.BaseNotification;

@SuperBuilder
@Getter
public class SmsNotification extends BaseNotification {
    private String phoneNumber;

    protected SmsNotification(BaseNotificationBuilder<?,?> b){
        super(b);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }
}
