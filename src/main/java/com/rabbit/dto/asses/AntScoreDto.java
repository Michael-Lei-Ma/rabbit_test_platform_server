package com.rabbit.dto.asses;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class AntScoreDto implements Serializable {
    @ApiModelProperty("考核库蚂蚁还款数")
    private Integer assessNormalRepaymentCount;
    @ApiModelProperty("考核库蚂蚁还款调整数")
    private Integer assessNormalAdjustCount;
    @ApiModelProperty("业务库蚂蚁还款数")
    private Integer businessNormalRepaymentCount;
    @ApiModelProperty("业务库蚂蚁还款调整数")
    private Integer businessNormalAdjustCount;
    @ApiModelProperty(value = "蚂蚁考核库结佣分值")
    private Double sumValidScore;
    @ApiModelProperty(value = "蚂蚁考核库电催分值")
    private Double sumRepayScore;
    @ApiModelProperty(value = "蚂蚁业务库结佣分值")
    private Double sumNormalValidScore;
    @ApiModelProperty(value = "蚂蚁业务库电催分值")
    private Double sumNormalRepayScore;
    @ApiModelProperty(value = "蚂蚁考核库调整分值")
    private Double sumAdjustTotalScore;
    @ApiModelProperty(value = "蚂蚁业务库调整分值")
    private Double sumNormalAdjustTotalScore;
    @ApiModelProperty(value = "蚂蚁考核库在职人数")
    private Integer sumActiveStaff;
    @ApiModelProperty(value = "蚂蚁考核库离职人数")
    private Integer sumDimission;
    @ApiModelProperty(value = "蚂蚁业务库在职人数")
    private Integer sumNormalActiveStaff;
    @ApiModelProperty(value = "蚂蚁业务库离职人数")
    private Integer sumNormalDimission;
}
