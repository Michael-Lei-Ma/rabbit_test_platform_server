package com.rabbit.dto.ui;

import com.rabbit.model.TUiSuiteCase;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class AddCaseToSuitesFormSuiteCase extends TUiSuiteCase {

    @ApiModelProperty(value = "用例集id",required = true)
    @NotNull
    private Long suiteId;

    @ApiModelProperty(value = "用例id",required = true)
    @NotNull
    private Long caseId;

    private Integer sort;
}
