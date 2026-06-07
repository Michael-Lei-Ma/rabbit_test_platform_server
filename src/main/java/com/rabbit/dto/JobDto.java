package com.rabbit.dto;

import com.rabbit.dto.ui.JobParamsSaveParam;
import com.rabbit.model.Job;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class JobDto extends Job {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "用例集合",required = true)
    private List<UiTestsuiteDto> suiteList;
    private List<TApiPlanSuiteDto> apiSuiteList;

    @ApiModelProperty(value = "请求参数",required = true)
    private JobParamsSaveParam jobParamsSaveParam;//请求参数

    private String jobStatus;
}
