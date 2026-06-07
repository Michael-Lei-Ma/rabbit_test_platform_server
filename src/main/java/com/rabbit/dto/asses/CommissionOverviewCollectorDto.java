package com.rabbit.dto.asses;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class CommissionOverviewCollectorDto implements Serializable {
    private Long unitId;
    private String unitName;
    private Long groupId;
    private String groupName;
    private Long userId;
    private String userName;
    private String userCode;

    /**
     * 电催分值
     */
    private BigDecimal telScore;

    /**
     * 调整分值
     */
    private BigDecimal adjustScore;
    private static final long serialVersionUID = 1L;
}