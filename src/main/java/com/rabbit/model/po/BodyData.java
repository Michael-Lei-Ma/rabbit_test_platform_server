package com.rabbit.model.po;

import lombok.Data;

import java.io.Serializable;

@Data
public class BodyData implements Serializable {
    private String key;
    private String type;
    private String value;
    private String remark;
    private Boolean required;
    private BodyData bodyData;
    private static final long serialVersionUID = 1L;
}