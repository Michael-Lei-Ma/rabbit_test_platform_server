package com.rabbit.model.po;

import lombok.Data;

import java.io.Serializable;

@Data
public class Query implements Serializable {
    private String key;
    private String value;
    private String type;
    private Boolean required;
    private static final long serialVersionUID = 1L;
}