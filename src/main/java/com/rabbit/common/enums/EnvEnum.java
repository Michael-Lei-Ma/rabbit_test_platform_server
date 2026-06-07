package com.rabbit.common.enums;

public enum EnvEnum {
    DEV(1, "开发"),
    TEST(2, "测试"),
    PRE(1, "预发"),
    UAT(2, "生产");

    private final int code;

    private final String codeName;

    EnvEnum(int code, String codeName) {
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
