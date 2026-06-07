package com.rabbit.dto.ioscar;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class AccountRepaymentDto implements Serializable {

    private static final long serialVersionUID = -9006754591919440788L;
    /**
     * 主键id
     */
    private Long id;

    /**
     * 案件id
     */
    private Long accountId;

    /**
     * 债务人id
     */
    private Long debtorId;

    /**
     * 审查ID(ask_check_record_id)
     */
    private Long askCheckRecordId;

    /**
     * 上次现欠
     */
    private BigDecimal lastDebtAmount;

    /**
     * 还款额
     */
    private BigDecimal repayAmount;

    /**
     * 结佣金额
     */
    private BigDecimal validAmount;

    /**
     * 业绩金额
     */
    private BigDecimal performanceAmount;

    /**
     * 催缴余额
     */
    private BigDecimal oweAmount;

    /**
     * 现欠金额
     */
    private BigDecimal currentDebtAmount;

    /**
     * 还款时间
     */
    private Date repayTime;

    /**
     * 还款时间(月)
     */
    private String repayMonth;

    /**
     * 费率(系数)
     */
    private BigDecimal feeRate;

    /**
     * 还款说明
     */
    private String repayRemark;

    /**
     * 备注
     */
    private String remark;

    /**
     * 是否已匹配结果（1是0否)
     */
    private Integer matched;

    /**
     * 是否已考核（1是0否)
     */
    private Integer assessed;

    /**
     * 入账金额
     */
    private BigDecimal enterAmount;

    /**
     * 还款类型  RepayTypeEnum
     */
    private Integer repayType;

    /**
     * 是否捡钱（1是0否)
     */
    private Integer givend;

    /**
     * 是否贷方调整（1是0否）
     */
    private Integer creditAdjustment;

    /**
     * 坐席还款
     */
    private Long seatTypeId;

    /**
     * 当前逾期金额(登账时为0,坐席还款导入时客户会填)
     */
    private BigDecimal currentOutAmount;

    /**
     * 调整金额
     */
    private BigDecimal adjustAmount;

    /**
     * 调整分值
     */
    private BigDecimal adjustScore;

    /**
     * 版本号
     */
    private Integer version;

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

    private Long userId;

    private Long unitId;

    private Long groupId;

}
