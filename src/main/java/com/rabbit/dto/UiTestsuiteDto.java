package com.rabbit.dto;

import com.rabbit.model.TUiTestsuite;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UiTestsuiteDto extends TUiTestsuite {
	private static final long serialVersionUID = 1L;

	@ApiModelProperty(value = "任务id，修改时必填",required = true)
	private Long jobId;

	@ApiModelProperty(value = "用例集id",required = true)
	private Long suiteId;

	@ApiModelProperty(value = "用例状态，1启用 2禁用",required = true)
	@NotNull
	private Integer isValid;

	private Long planSuiteId;

	private Integer sort;//排序
}
