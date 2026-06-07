package com.rabbit.common.enums;

public enum InvokerEnum {
    ADMIN(0, "测试人员"),
    JENKINS(1, "JENKINS");

    private final int code;

    private final String codeName;

    InvokerEnum(int code, String codeName) {
        this.code = code;
        this.codeName = codeName;
    }

    public int getCode() {
        return code;
    }

    public String getCodeName() {
        return codeName;
    }
}
