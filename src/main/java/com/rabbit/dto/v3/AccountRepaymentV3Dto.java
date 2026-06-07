package com.rabbit.dto.v3;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class AccountRepaymentV3Dto implements Serializable {
    private Long id;

    private Long DebtorId;

    private Long AccountId;

    private BigDecimal LastDebtAmount;

    private BigDecimal RepayAmount;

    private BigDecimal ValidAmount;

    private BigDecimal CurrentDebtAmount;

    /**
     * 还款时间
     */
    private Date repayTime;

    /**
     * 系数-费率
     */
    private BigDecimal feeRate;

    private String RepayRemark;

    private String Remark;

    private Integer IsMatched;

    private Integer IsAssessed;

    private Date addTime;

    private Date UpdateTime;

    private Integer AddUserId;

    private Integer UpdateUserId;

    private Integer IsValid;

    private BigDecimal EnterAmount;

    private Long RepayTypeId;

    private Integer SeatTypeId;

    private BigDecimal CurrentOutAmount;

    /**
     * 结佣总分值
     */
    private BigDecimal sumValidScore;

    /**
     * 电催总分值
     */
    private BigDecimal sumRepayScore;

}
