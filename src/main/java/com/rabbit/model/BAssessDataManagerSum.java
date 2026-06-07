package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class BAssessDataManagerSum {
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
    private BigDecimal obversionScore;
    private BigDecimal obversionAdjustScore;
    private BigDecimal assessObversionScore;
    private BigDecimal assessObversionAdjustScore;
    private BigDecimal obversionDiffScore;
    private BigDecimal obversionDiffAdjustScore;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
