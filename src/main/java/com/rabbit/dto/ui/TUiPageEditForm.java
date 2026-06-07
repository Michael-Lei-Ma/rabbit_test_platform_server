package com.rabbit.dto.ui;

import com.rabbit.model.TUiPage;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@EqualsAndHashCode(callSuper = false)
public class TUiPageEditForm extends TUiPage {

    @ApiModelProperty(value = "项目id", required = true)
    @NotNull
    private Long projectId;

    @ApiModelProperty(value = "页面名称", required = true)
    @NotBlank
    private String pageName;

    @ApiModelProperty(value = "页面id", required = true)
    @NotNull
    private Long id;

}
