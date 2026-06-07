package com.rabbit.dto.board;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SuiteRunExplainDto {

    @ApiModelProperty(value = "时间", required = true)
    private String dateStr;


    @ApiModelProperty(value = "用例数量", required = true)
    private int testCaseCount;


    @ApiModelProperty(value = "成功数量", required = true)
    private int successCount;


    @ApiModelProperty(value = "失败数量", required = true)
    private int failCount;


    @ApiModelProperty(value = "平均耗时，秒", required = true)
    private double wasteTime;
}
