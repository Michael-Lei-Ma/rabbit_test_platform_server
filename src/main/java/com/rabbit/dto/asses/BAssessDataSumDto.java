package com.rabbit.dto.asses;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class BAssessDataSumDto implements Serializable {
    private Long userId;
    private String userCode;
    private String userName;
    private String unitName;
    private Long groupId;
    private String groupName;
    @ApiModelProperty("业务侧电催分值")
    private Double sumRepayScore;
    @ApiModelProperty("考核侧电催分值")
    private Double assessSumRepayScore;
    @ApiModelProperty("信控员电催分值差值")
    private Double repayDiffScore;

    @ApiModelProperty("业务侧调整分值")
    private Double sumAdjustScore;
    @ApiModelProperty("考核侧调整分值")
    private Double assessSumAdjustScore;
    @ApiModelProperty("信控员个人调整分值差值")
    private Double adjustDiffScore;

    @ApiModelProperty("团队业务侧电催分值")
    private Double sumGroupRepayScore;
    @ApiModelProperty("团队考核侧电催分值")
    private Double assessSumGroupRepayScore;
    @ApiModelProperty("团队电催分值差值")
    private Double groupRepayDiffScore;

    @ApiModelProperty("团队业务侧调整分值")
    private Double sumGroupAdjustScore;
    @ApiModelProperty("团队考核侧调整分值")
    private Double assessSumGroupAdjustScore;
    @ApiModelProperty("团队调整分值差值")
    private Double groupAdjustDiffScore;

    @ApiModelProperty("业务侧折算后分值")
    private Double obversionScore;
    @ApiModelProperty("考核侧折算后分值")
    private Double assessObversionScore;
    @ApiModelProperty("折算分值差值")
    private Double obversionDiffScore;

    @ApiModelProperty("业务侧折算后调整分值")
    private Double obversionAdjustScore;
    @ApiModelProperty("考核侧折算后调整分值")
    private Double assessObversionAdjustScore;
    @ApiModelProperty("折算后调整分值差值")
    private Double obversionDiffAdjustScore;
}
