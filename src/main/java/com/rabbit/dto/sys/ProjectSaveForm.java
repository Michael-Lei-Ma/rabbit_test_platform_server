package com.rabbit.dto.sys;

import com.rabbit.model.Project;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ProjectSaveForm extends Project {

    @ApiModelProperty(value = "项目id,修改时必填")
    private Long id;

    @ApiModelProperty(value = "项目名称", required = true)
    @NotBlank
    private String projectName;

    @ApiModelProperty(value = "项目描述")
    private String description;

    @ApiModelProperty(value = "平台类型 1.android 2.ios 3.web", required = true)
    @NotNull
    private Integer platform;

}
