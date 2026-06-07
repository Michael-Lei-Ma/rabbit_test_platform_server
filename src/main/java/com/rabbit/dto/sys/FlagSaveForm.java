package com.rabbit.dto.sys;

import com.rabbit.model.TFlag;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class FlagSaveForm extends TFlag {

    private Long id;

    @ApiModelProperty(value = "标签名称",required = true)
    @NotBlank
    private String name;

    @ApiModelProperty(value = "类型：1.接口用例,2.api用例集",required = true)
    @NotBlank
    private Integer type;

    @ApiModelProperty(value = "备注",required = true)
    private String remark;

    @ApiModelProperty(value = "项目id",required = true)
    @NotNull
    private Long projectId;
}
