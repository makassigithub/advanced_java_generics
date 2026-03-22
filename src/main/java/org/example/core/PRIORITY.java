package org.example.core;

import lombok.Getter;

@Getter
public enum PRIORITY {
 LOW(1),
    MEDIUM(2),
    HIGH(3);
    private final int value;
    PRIORITY(int value) {
        this.value = value;
    }
}
