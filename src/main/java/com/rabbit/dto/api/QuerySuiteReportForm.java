package com.rabbit.dto.api;

import com.rabbit.model.TApiTestsuiteResult;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class QuerySuiteReportForm extends TApiTestsuiteResult {

    @ApiModelProperty(value = "执行状态 0成功 1失败 2跳过")
    private Integer status;

    @ApiModelProperty(value = "结果id")
    @NotNull
    private Long planLogId;
}
