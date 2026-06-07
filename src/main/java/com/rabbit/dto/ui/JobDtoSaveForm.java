package com.rabbit.dto.ui;

import com.rabbit.dto.TApiPlanSuiteDto;
import com.rabbit.dto.UiTestsuiteDto;
import com.rabbit.model.Job;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class JobDtoSaveForm extends Job {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "ui用例集列表",required = true)
    private List<UiTestsuiteDto> suiteList;

    @ApiModelProperty(value = "api用例集列表",required = true)
    private List<TApiPlanSuiteDto> apiSuiteList;

    @ApiModelProperty(value = "请求参数",required = true)
    private JobParamsSaveParam jobParams;//请求参数

    @ApiModelProperty(value = "请求参数,0系统 2 APP自动化 3接口自动化 4 UI自动化",required = true)
    @NotNull
    private Integer jobType;

    @ApiModelProperty(value = "项目id",required = true)
    @NotNull
    private Long projectId;

    @ApiModelProperty(value = "任务状态（0正常 1暂停）",required = true)
    @NotBlank
    private String status;


}
