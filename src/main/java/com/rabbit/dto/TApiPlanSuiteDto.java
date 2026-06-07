package com.rabbit.dto;

import com.rabbit.model.TApiPlanSuite;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class TApiPlanSuiteDto extends TApiPlanSuite {
	private static final long serialVersionUID = 1L;

	@ApiModelProperty(value = "任务id，修改时必填",required = true)
	private Long jobId;

	@ApiModelProperty(value = "用例id",required = true)
	@NotNull
	private Long id;

	@ApiModelProperty(value = "用例状态，1启用 2禁用",required = true)
	@NotNull
	private Integer isValid;

	private String suiteName;

	private Integer sort;//排序
}
