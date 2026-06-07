package com.rabbit.model.po;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class Assert implements Serializable {
    @ApiModelProperty(value = "数据源", required = true)
    private String dataSource;
    @ApiModelProperty(value = "提取表达式", required = true)
    private String extractExpress;
    @ApiModelProperty(value = "期望关系", required = true)
    private String expectRelation;
    @ApiModelProperty(value = "期望类型", required = true)
    private String extractType;
    @ApiModelProperty(value = "期望值", required = true)
    private String expectValue;
    @ApiModelProperty(value = "正则表达式", required = true)
    private Integer regexNo;
    private static final long serialVersionUID = 1L;
}