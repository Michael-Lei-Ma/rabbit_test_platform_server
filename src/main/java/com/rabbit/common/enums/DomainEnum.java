package com.rabbit.common.enums;

import lombok.Getter;

public enum DomainEnum {
    CBC("http://ioscar-api.cbcbeijing.com.cn"),
    CBE("http://ioscar-api.cbebeijing.com.cn"),
    MAYI("https://api-work.cbcants.com.cn");

    @Getter
    private String value;

    DomainEnum(String value) {
        this.value=value;
    }

}
