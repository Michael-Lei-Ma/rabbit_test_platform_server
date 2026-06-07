package com.rabbit.dto.ioscar;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class BusinessScoreDto implements Serializable {
    private Long userId;
    /**
     * 结佣总分值
     */
    private BigDecimal sumValidScore;

    /**
     * 电催总分值
     */
    private BigDecimal sumRepayScore;

    /**
     * 外访分值
     */
    private BigDecimal sumVisitScore;

    /**
     * 调整分值
     */
    private BigDecimal sumAdjustSum;

    /**
     * 坐席分值
     */
    private BigDecimal seatScore;

}
