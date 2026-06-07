package com.rabbit.dto.asses;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class CbeScoreDto implements Serializable {
    @ApiModelProperty("考核库CBE正常还款数")
    private Integer assessNormalRepaymentCount;
    @ApiModelProperty("考核库CBE正常还款调整数")
    private Integer assessNormalAdjustCount;
    @ApiModelProperty("业务库CBE正常还款数")
    private Integer businessNormalRepaymentCount;
    @ApiModelProperty("业务库CBE正常还款调整数")
    private Integer businessNormalAdjustCount;
    @ApiModelProperty(value = "CBE考核库结佣分值")
    private Double sumValidScore;
    @ApiModelProperty(value = "CBE考核库电催分值")
    private Double sumRepayScore;
    @ApiModelProperty(value = "CBE业务库结佣分值")
    private Double sumNormalValidScore;
    @ApiModelProperty(value = "CBE业务库电催分值")
    private Double sumNormalRepayScore;
    @ApiModelProperty(value = "CBE考核库调整分值")
    private Double sumAdjustTotalScore;
    @ApiModelProperty(value = "CBE业务库调整分值")
    private Double sumNormalAdjustTotalScore;
    @ApiModelProperty(value = "CBE考核库在职人数")
    private Integer sumActiveStaff;
    @ApiModelProperty(value = "CBE考核库离职人数")
    private Integer sumDimission;
    @ApiModelProperty(value = "CBE业务库在职人数")
    private Integer sumNormalActiveStaff;
    @ApiModelProperty(value = "CBE业务库离职人数")
    private Integer sumNormalDimission;

}
