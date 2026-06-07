package com.rabbit.common.enums;

import lombok.Getter;

public enum ParameterIn {
    BODY("body"),
    HEADER("header"),
    QUERY("query"),
    PATH("path"),;
    @Getter
    private String value;

    ParameterIn(String value) {
        this.value=value;
    }

}
