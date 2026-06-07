package com.rabbit.dto.asses;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class CommissionManageSummaryDto implements Serializable {
    private Long unitId;
    private String unitName;
    private Long userId;
    private String userName;
    /**
     * 电催分值
     */
    private BigDecimal obversionScore;

    /**
     * 调整分值
     */
    private BigDecimal obversionAdjustScore;
}
