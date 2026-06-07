package com.rabbit.common.constant;

public enum XxlJobTaskConstants {
    /**
     * 正常
     */
    NORMAL("0"),
    /**
     * 暂停
     */
    PAUSE("1");

    private String value;

    XxlJobTaskConstants(String value)
    {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
