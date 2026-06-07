package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class BAssessDataSupervisorSum {
    private Long id;
    private String assessYear;
    private String assessMonth;
    private Integer businessId;
    private Long userId;
    private String userCode;
    private String userName;
    private Long unitId;
    private String unitName;
    private Long groupId;
    private String groupName;
    private BigDecimal sumRepayScore;
    private BigDecimal sumAdjustScore;
    private BigDecimal sumGroupRepayScore;
    private BigDecimal sumGroupAdjustScore;
    private BigDecimal assessSumRepayScore;
    private BigDecimal assessSumAdjustScore;
    private BigDecimal assessSumGroupRepayScore;
    private BigDecimal assessSumGroupAdjustScore;
    private BigDecimal repayDiffScore;
    private BigDecimal adjustDiffScore;
    private BigDecimal groupRepayDiffScore;
    private BigDecimal groupAdjustDiffScore;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
