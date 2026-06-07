package com.rabbit.dto.api;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

@Data
public class ApiCopyStepForm implements Serializable {

    @ApiModelProperty(value = "要复制的步骤id", required = true)
    @NotNull
    private Long id;

    @ApiModelProperty(value = "用例id", required = true)
    @NotNull
    private Long testcaseId;
}
