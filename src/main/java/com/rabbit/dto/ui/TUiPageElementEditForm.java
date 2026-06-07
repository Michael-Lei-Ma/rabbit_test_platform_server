package com.rabbit.dto.ui;

import com.rabbit.model.TUiPageElement;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@EqualsAndHashCode(callSuper = false)
public class TUiPageElementEditForm extends TUiPageElement {

    @ApiModelProperty(value = "元素id",required = true)
    @NotNull
    private Long id;

    @ApiModelProperty(value = "页面id",required = true)
    @NotNull
    private Long pageId;

    @ApiModelProperty(value = "元素名称", required = true)
    @NotBlank
    private String elementName;

    @ApiModelProperty(value = "定位方式", required = true)
    @NotBlank
    private String byType;

    @ApiModelProperty(value = "定位值", required = true)
    @NotBlank
    private String byValue;
}
