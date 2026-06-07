package com.rabbit.dto.asses;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class CommissionOverviewSupervisorDto implements Serializable {
    private Long unitId;
    private String unitName;
    private Long groupId;
    private String groupName;
    private Long userId;
    private String userName;
    private String userCode;

    /**
     * 个人电催分值
     */
    private BigDecimal individualTelScore;

    /**
     * 个人调整分值
     */
    private BigDecimal individualAdjustScore;
    /**
     * 团队电催分值
     */
    private BigDecimal teamTelScore;

    /**
     * 团队调整分值
     */
    private BigDecimal teamAdjustScore;
    private static final long serialVersionUID = 1L;
}