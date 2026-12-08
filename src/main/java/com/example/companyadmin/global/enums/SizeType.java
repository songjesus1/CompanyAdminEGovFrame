package com.example.companyadmin.global.enums;

import lombok.Getter;

@Getter
public enum SizeType {
    DEFAULT_SIZE("defaultSize"),
    FILL_MAX_SIZE("fillMaxSize"),
    FIX_SIZE("fixSize"),
    ;

    private final String sizeType;

    SizeType(String sizeType) {
        this.sizeType = sizeType;
    }

    public String getComponentWidth(Integer fixWidth) {
        if (this == FIX_SIZE && fixWidth != null) {
            return fixWidth + "px";
        }
        if (this == FILL_MAX_SIZE) {
            return "100%";
        }
        return ""; // DEFAULT_SIZE이거나 값이 없을 때
    }
}
