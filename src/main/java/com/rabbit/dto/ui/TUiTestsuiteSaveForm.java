package com.rabbit.dto.ui;


import com.rabbit.model.TUiTestsuite;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@EqualsAndHashCode(callSuper = false)
public class TUiTestsuiteSaveForm extends TUiTestsuite {

    @ApiModelProperty(value = "项目id",required = true)
    @NotNull
    private Long projectId;

    @ApiModelProperty(value = "用例集名称",required = true)
    @NotBlank
    private String name;
}
