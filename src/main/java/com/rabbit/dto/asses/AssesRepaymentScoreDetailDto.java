package com.rabbit.dto.asses;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class AssesRepaymentScoreDetailDto implements Serializable {
    private String id;
    private String unitName;
    private String groupName;
    private String userName;
    private String repayRemark;
    private String repayScore;
    private String adjustScore;
    private String obversionScore;
    private String obversionAdjustScore;

    private String customerName;
    private String provinceName;
    private String accountAge;
    private String internalAssessType;
    private String serviceName;
    private String productType;
    private String entrustDate;
}
