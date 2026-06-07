package com.rabbit.dto.board;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ProjectIncreaseDto {
    @ApiModelProperty(value = "UI页面数")
    private Integer pageCount;

    @ApiModelProperty(value = "本周新增接口或页面数")
    private Integer pageIncreaseCount;

    @ApiModelProperty(value="UI用例数")
    private Integer testCaseUICount;

    @ApiModelProperty(value = "本周新增用例数")
    private Integer testCaseIncreaseCount;

    @ApiModelProperty(value = "UI场景数")
    private Integer suiteCount;

    @ApiModelProperty(value = "本周新增场景数")
    private Integer suiteIncreaseCount;

    @ApiModelProperty(value = "API接口数")
    private Integer tapiCount;

    @ApiModelProperty(value = "本周新增接口或页面数")
    private Integer tapiIncreaseCount;

    @ApiModelProperty(value = "API用例数")
    private Integer testCaseApiCount;

    @ApiModelProperty(value = "本周新增用例数")
    private Integer testCaseApiIncreaseCount;

    @ApiModelProperty(value = "API场景数")
    private Integer apiSuiteCount;

    @ApiModelProperty(value = "本周新增场景数")
    private Integer apiSuiteIncreaseCount;

}
