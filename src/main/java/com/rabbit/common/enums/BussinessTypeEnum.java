package com.rabbit.common.enums;


import java.util.Optional;

/**
 * @author huangxianbin
 * @description
 * @date 2023/5/24 16:52
 **/
public enum BussinessTypeEnum {
    SYSTEM_PLATE_CODE_OTHER("0","其他"),
    SYSTEM_PLATE_CODE_CBC("1","CBC"),
    SYSTEM_PLATE_CODE_CBE("2","CBE"),
    SYSTEM_PLATE_CODE_ANT("3","蚂蚁"),
    SYSTEM_PLATE_CODE_GROUP("4","集团"),
    SYSTEM_PLATE_CODE_SCIENCE("5","科技公司");

    private String code;
    private String name;
    private Integer codeInt;


    BussinessTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
        this.codeInt = Integer.valueOf(code);
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
    public Integer getCodeInt() {
        return codeInt;
    }


}
