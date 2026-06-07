package com.rabbit.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class DisableJobAndSuiteRelationForm {
    @NotNull
    @ApiModelProperty(value = "任务类型",required = true)
    private Integer jobType;

    @NotNull
    @ApiModelProperty(value = "关联id",required = true)
    private Long id;

    @ApiModelProperty(value = "用例集状态")
    private Integer isValid;
}
