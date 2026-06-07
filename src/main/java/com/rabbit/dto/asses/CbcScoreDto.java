package com.rabbit.dto.asses;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class CbcScoreDto implements Serializable {

    @ApiModelProperty("考核库CBC正常还款数")
    private Integer assessNormalRepaymentCount;
    @ApiModelProperty("考核库CBC正常还款调整数")
    private Integer assessNormalAdjustCount;
    @ApiModelProperty("业务库CBC正常还款数")
    private Integer businessNormalRepaymentCount;
    @ApiModelProperty("业务库CBC正常还款调整数")
    private Integer businessNormalAdjustCount;
    @ApiModelProperty(value = "CBC考核库结佣分值")
    private Double sumValidScore;
    @ApiModelProperty(value = "CBC考核库电催分值")
    private Double sumRepayScore;
    @ApiModelProperty(value = "CBC考核库外访分值")
    private Double sumVisitScore;
    @ApiModelProperty(value = "CBC业务库结佣分值")
    private Double sumNormalValidScore;
    @ApiModelProperty(value = "CBC业务库电催分值")
    private Double sumNormalRepayScore;
    @ApiModelProperty(value = "CBC业务库外访分值")
    private Double sumNormalVisitScore;
    @ApiModelProperty(value = "CBC考核库调整分值")
    private Double sumAdjustTotalScore;
    @ApiModelProperty(value = "CBC业务库调整分值")
    private Double sumNormalAdjustTotalScore;
    @ApiModelProperty(value = "CBC考核库在职人数")
    private Integer sumActiveStaff;
    @ApiModelProperty(value = "CBC考核库离职人数")
    private Integer sumDimission;
    @ApiModelProperty(value = "CBC业务库在职人数")
    private Integer sumNormalActiveStaff;
    @ApiModelProperty(value = "CBC业务库离职人数")
    private Integer sumNormalDimission;
}
