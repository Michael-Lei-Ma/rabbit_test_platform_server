package com.rabbit.dto.pub;

import com.rabbit.model.po.GlobalVar;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class GlobalVarForm extends GlobalVar {

    @ApiModelProperty(value = "环境id",required = true)
    @NotNull
    private Long envId;

    @ApiModelProperty(value = "参数值",required = true)
    @NotBlank
    private String value;
}
