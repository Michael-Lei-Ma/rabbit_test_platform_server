package com.rabbit.model.po;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class Extract implements Serializable {
    @ApiModelProperty(value = "数据源", required = true)
    private String dataSource;
    @ApiModelProperty(value = "提取表达式", required = true)
    private String extractExpress;
    @ApiModelProperty(value = "变量名", required = true)
    private String varName;
    private static final long serialVersionUID = 1L;
}