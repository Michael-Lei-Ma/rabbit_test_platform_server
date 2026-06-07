package com.rabbit.dto.board;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class TaskRunExplainDto {
    @ApiModelProperty(value = "API执行情况")
    private List<SuiteRunExplainDto> suiteApiRunExplainDtos;

    @ApiModelProperty(value = "UI执行情况")
    private List<SuiteRunExplainDto> suiteUIRunExplainDtos;
}
