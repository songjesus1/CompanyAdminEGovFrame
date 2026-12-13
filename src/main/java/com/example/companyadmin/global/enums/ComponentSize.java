package com.example.companyadmin.global.enums;

import lombok.Getter;

@Getter
public enum ComponentSize {
    MEDIUM("medium"),
    SMALL("small");

    private final String size;

    ComponentSize(String size) {
        this.size = size;
    }
}
