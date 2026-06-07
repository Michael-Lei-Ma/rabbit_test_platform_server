package com.rabbit.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rabbit.model.TApiTestcaseResult;
import com.rabbit.model.TApiResult;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class TApiTestcaseResultDto extends TApiTestcaseResult {
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long planLogId;

    @ApiModelProperty(value = "用例集结果id")
    private Long suiteResultId;

    @ApiModelProperty(value = "用例集id")
    private Long suiteId;

    @ApiModelProperty(value = "用例集名称")
    private String suiteName;

    @ApiModelProperty(value = "用例id")
    private Long caseId;

    @ApiModelProperty(value = "用例名称")
    private String caseName;

    @ApiModelProperty(value = "执行状态 0成功 1失败 2跳过")
    private Integer status;

    @ApiModelProperty(value = "总数量")
    private Integer total;

    @ApiModelProperty(value = "成功数量")
    private Integer success;

    @ApiModelProperty(value = "失败数量")
    private Integer failed;

    @ApiModelProperty(value = "结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    @ApiModelProperty(value = "开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private Long rspTime;

    @ApiModelProperty(value = "步骤")
    private List<TApiResult> steps;
}
