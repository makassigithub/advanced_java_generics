package org.example.impl;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import org.example.core.BaseNotification;

@SuperBuilder
@Getter
public class PushNotification extends BaseNotification {
    private String deviceId;

    protected PushNotification(BaseNotificationBuilder<?,?> b) {
        super(b);
    }

    public String getChannel(){
        return "PUSH";
    }
}
