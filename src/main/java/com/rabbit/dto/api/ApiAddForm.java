package com.rabbit.dto.api;

import com.rabbit.model.TApi;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ApiAddForm extends TApi {

    @ApiModelProperty(value = "接口名称", required = true)
    @NotBlank
    private String name;

    @ApiModelProperty(value = "项目id", required = true)
    @NotNull
    private Long projectId;

    @ApiModelProperty(value = "接口分类id", required = true)
    @NotNull
    private Long apiSuiteId;

    @ApiModelProperty(value = "接口路径", required = true)
    @NotBlank
    private String path;
}
