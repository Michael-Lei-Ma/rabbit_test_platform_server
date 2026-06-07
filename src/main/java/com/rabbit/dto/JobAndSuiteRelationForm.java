package com.rabbit.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class JobAndSuiteRelationForm {
    @ApiModelProperty(value = "ui用例集列表",required = true)
    private List<UiTestsuiteDto> suiteList;

    @ApiModelProperty(value = "api用例集列表",required = true)
    private List<TApiPlanSuiteDto> apiSuiteList;

    @NotNull
    private Integer jobType;

    @NotNull
    private Long jobId;
}
