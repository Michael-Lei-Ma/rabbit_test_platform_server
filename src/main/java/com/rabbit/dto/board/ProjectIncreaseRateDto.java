package com.rabbit.dto.board;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ProjectIncreaseRateDto {
    @ApiModelProperty(value = "UI已编写用例的页面数")
    private Integer inTestCaseUICount;

    @ApiModelProperty(value = "UI未编写用例的页面数")
    private Integer notInTestCaseUICount;

    @ApiModelProperty(value = "UI用例覆盖率")
    private String uiTestCaseCaverRageRate;

    @ApiModelProperty(value = "UI写入场景的用例数")
    private Integer inSuitTestcaseUICount;

    @ApiModelProperty(value = "UI未写入场景的用例数")
    private Integer notInSuitTestcaseUICount;

    @ApiModelProperty(value = "UI场景覆盖率")
    private String uiSuiteCaverRageRate;


    @ApiModelProperty(value = "API已编写用例的接口数")
    private Integer inStepApiCount;

    @ApiModelProperty(value = "API未编写用例的接口数")
    private Integer notInStepApiCount;

    @ApiModelProperty(value = "API用例覆盖率")
    private String apiTestCaseCaverRageRate;

    @ApiModelProperty(value = "API写入场景的用例数")
    private Integer inSuitApiCaseCount;

    @ApiModelProperty(value = "API未写入场景的用例数")
    private Integer notInSuitApiCaseCount;

    @ApiModelProperty(value = "API场景覆盖率")
    private String apiSuiteCaverRageRate;

    @ApiModelProperty(value = "api完成率")
    private String apiComplateRate;
}
