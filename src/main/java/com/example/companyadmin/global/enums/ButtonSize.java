package com.example.companyadmin.global.enums;

import lombok.Getter;

@Getter
public enum ButtonSize {
    MEDIUM("medium"),
    SMALL("small");

    private final String size;

    ButtonSize(String size) {
        this.size = size;
    }
}
