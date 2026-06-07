package com.rabbit.dto.asses;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * @Author: zhensh
 * @Date: 2023/5/11 19:01
 * @Description: TODO
 */
@Data
@ApiModel(value = "VisitPerformanceReportQueryBo", description = "外访业绩提成查询实体")
public class VisitPerformanceReportQueryBo implements Serializable {

    @ApiModelProperty(value = "考核年")
    @NotNull(message = "考核年不能为空")
    private Integer assessYear;


    @ApiModelProperty(value = "考核月")
    @NotNull(message = "考核月不能为空")
    private Integer assessMonth;

    @ApiModelProperty(value = "经营单位id")
    private List<Long> unitIds;
  @ApiModelProperty(value = "姓名")
    private List<String> userNameList;

    @ApiModelProperty(value = "职级:49-外访员,45-外访主管")
    private String userRank="49";
}
