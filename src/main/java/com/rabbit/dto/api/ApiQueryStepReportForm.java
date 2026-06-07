package com.rabbit.dto.api;

import com.rabbit.model.TApiResult;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class ApiQueryStepReportForm extends TApiResult {

    @ApiModelProperty(value = "-1：异常失败，0：断言失败，1：成功,2:跳过")
    private Integer resultType;

    @ApiModelProperty(value = "结果id")
    @NotNull
    private Long planLogId;

    @ApiModelProperty(value = "用例集id")
    private Long caseResultId;
}
