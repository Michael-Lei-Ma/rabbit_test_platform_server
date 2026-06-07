package com.rabbit.dto.ui;

import com.rabbit.model.TUiTestcase;
import com.rabbit.utils.valid.ValidList;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@EqualsAndHashCode(callSuper = false)
public class UiTestcaseEditForm extends TUiTestcase {
    private static final long serialVersionUID = 1L;

    @NotNull
    private Long id;

    @ApiModelProperty(value = "用例id",required = true)
    private Long suiteId;

    @ApiModelProperty(value = "用例名称",required = true)
    @NotBlank
    private String name;

    @ApiModelProperty(value = "环境id",required = true)
    @NotNull
    private Long envId;

    @ApiModelProperty(value = "项目id",required = true)
    @NotNull
    private Long projectId;

    @ApiModelProperty(value = "超时时间，单位分",required = true)
    @NotNull
    private Long timoutTime;

    @ApiModelProperty(value = "标签")
    private String flags;

    @ApiModelProperty(value = "用例内部参数", example = "[{\"name\":\"全局\",\"value\":\"https://www.json.cn/\",\"description\":\"\"}]")
    private String caseVars;

    @ApiModelProperty(value = "1.用例 2.业务",required = true)
    @NotNull
    private Long caseType;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "测试步骤",required = true)
    @Valid
    @NotNull
    private ValidList<TUiTestcaseStepEditForm> testSteps;

}
