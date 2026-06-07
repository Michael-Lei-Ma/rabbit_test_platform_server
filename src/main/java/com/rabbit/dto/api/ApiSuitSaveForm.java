package com.rabbit.dto.api;

import com.rabbit.model.TApiSuite;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ApiSuitSaveForm extends TApiSuite {
    @ApiModelProperty(value = "分类id,修改时必填", required = true)
    private Long id;

    @ApiModelProperty(value = "分类名称", required = true)
    @NotBlank
    private String name;

    @ApiModelProperty(value = "项目id", required = true)
    @NotNull
    private Long projectId;

    @ApiModelProperty(value = "备注", required = true)
    private String remark;

}
