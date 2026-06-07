package com.rabbit.dto.pub;

import com.rabbit.model.GlobalParam;
import com.rabbit.model.po.GlobalVar;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class GlobalParamSaveForm extends GlobalParam {

    @ApiModelProperty(value = "参数id,修改时必填",required = true)
    private Long id;

    @ApiModelProperty(value = "参数类型：1、字符串 2、数值 3、布尔",required = true)
    @NotNull
    private Integer paramType;

    @ApiModelProperty(value = "环境列表",required = true)
    @NotNull
    private List<GlobalVar> envVars;

    @ApiModelProperty(value = "参数名称",required = true)
    @NotBlank
    private String paramName;

    @ApiModelProperty(value = "项目id",required = true)
    @NotNull
    private Long projectId;

    /**
     * 类型：1、ui自动化  2、接口自动化 、3 、app自动化
     */
    @ApiModelProperty(value = "参数类型 1、ui自动化  2、接口自动化 、3 、app自动化",required = true)
    @NotNull
    private Integer type;
}
