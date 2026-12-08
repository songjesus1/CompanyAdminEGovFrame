package com.example.companyadmin.global.enums;

import lombok.Getter;

@Getter
public enum FontWeight {
    REGULAR("NotoSansKR-Regular"),
    MEDIUM("NotoSansKR-Medium"),
    BOLD("NotoSansKR-Bold");

    private final String fontFamily;

    FontWeight(String fontFamily) {
        this.fontFamily = fontFamily;
    }

}
