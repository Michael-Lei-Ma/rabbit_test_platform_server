package com.rabbit.dto.ui;

import com.rabbit.model.TUiTestcaseStep;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@EqualsAndHashCode(callSuper = false)
public class TUiTestcaseStepEditForm extends TUiTestcaseStep {

    private Long id;

    @ApiModelProperty(value = "步骤名称",required = true)
    @NotBlank
    private String name;

    @ApiModelProperty(value = "关键字分类",required = true)
    @NotBlank
    private String actionType;

    @ApiModelProperty(value = "关键字",required = true)
    @NotBlank
    private String action;

    @ApiModelProperty(value = "关键字描述",required = true)
    @NotBlank
    private String actionRemark;

    @ApiModelProperty(value = "页面id")
    private Long pageId;

    @ApiModelProperty(value = "元素id")
    private Long elementId;

    @ApiModelProperty(value = "1: UI 2: APP 3:接口",required = true)
    @NotNull
    private Integer type;

    @ApiModelProperty(value = "操作数据")
    private String optionData;

    @ApiModelProperty(value = "排序")
    @NotNull
    private Long sort;
}
