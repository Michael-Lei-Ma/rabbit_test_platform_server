package com.rabbit.dto.board;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class IndexObjDto {
    @ApiModelProperty(value = "接口或页面数")
    private Integer count;

    @ApiModelProperty(value="用例数")
    private Integer testCaseCount;

    @ApiModelProperty(value = "场景数")
    private Integer suiteCount;

    @ApiModelProperty(value = "本周新增接口或页面数")
    private Integer increaseObjCount;

    @ApiModelProperty(value = "本周新增用例数")
    private Integer increaseTestCaseCount;

    @ApiModelProperty(value = "本周新增场景数")
    private Integer increaseSuiteCount;

    @ApiModelProperty(value = "UI用例覆盖率")
    private String testCaseCaverRageRate;

    @ApiModelProperty(value = "UI场景覆盖率")
    private String suiteCaverRageRate;

    @ApiModelProperty(value = "api完成率")
    private String apiComplateRate;

}
