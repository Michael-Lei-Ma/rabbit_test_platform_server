package com.rabbit.dto;

import com.rabbit.model.TApiTestcase;
import com.rabbit.model.po.CaseVar;
import com.rabbit.model.po.Param;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class ApiTestcaseDto extends TApiTestcase {
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty(value = "关联id")
    private Long suiteCaseId;

    @ApiModelProperty(value = "用例id")
    private Long suiteId;

    @ApiModelProperty(value = "用例名称")
    @NotBlank
    private String name;

    @ApiModelProperty(value = "环境id")
    @NotNull
    private Long envId;

    @ApiModelProperty(value = "项目id")
    @NotNull
    private Long projectId;

    @ApiModelProperty(value = "超时时间，单位分")
    @NotNull
    private Long timoutTime;

    @ApiModelProperty(value = "失败了是否继续0：不继续，1：继续")
    @NotNull
    private Integer failContinue;

    @ApiModelProperty(value = "1,用例、2：业务")
    @NotNull
    private Integer caseType;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "步骤")
    private List<ApiTestcaseStepDto> testSteps;

    @ApiModelProperty(value = "用例内部参数")
    private List<CaseVar> caseVars;

    /**
     * 业务名参数
     */
    private List<Param> params;

//    @ApiModelProperty(value = "步骤id")
//    private Long suiteCaseId;

    private Integer sort;//排序
}
