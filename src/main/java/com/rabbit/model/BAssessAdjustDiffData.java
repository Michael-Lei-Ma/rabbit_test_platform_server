package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class BAssessAdjustDiffData {
    private Long id;
    private Long adjustId;
    private String assessYear;
    private String assessMonth;
    private String businessId;
    private Long unitId;
    private Long groupId;
    private Long userId;
    private String busUnitName;
    private String assessUnitName;
    private String busGroupName;
    private String assessGroupName;
    private String busUserName;
    private String assessUserName;
    private String busRepayRemark;
    private String assessRepayRemark;


    private String busCustomerName;
    private String assessCustomerName;
    private String busProvinceName;
    private String assessProvinceName;
    private String busAccountAge;
    private String assessAccountAge;
    private String busInternalAssessType;
    private String assessInternalAssessType;
    private String busServiceName;
    private String assessServiceName;
    private String busProductType;
    private String assessProductType;
    private Date busEntrustDate;
    private Date assessEntrustDate;

    private BigDecimal busSumAdjustScore;
    private BigDecimal assessSumAdjustScore;
    private BigDecimal busSumAdjustObversionScore;
    private BigDecimal assessSumAdjustObversionScore;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
