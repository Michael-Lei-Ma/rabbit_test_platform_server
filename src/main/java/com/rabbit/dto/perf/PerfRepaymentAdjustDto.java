package com.rabbit.dto.perf;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 还款调整
 * @TableName perf_repayment_adjust
 */
@Data
public class PerfRepaymentAdjustDto implements Serializable {
    /**
     * 主键id
     */
    private Long id;

    /**
     * 数据来源：0-未知，1-cbc,2-cbe,3-zebra
     */
    private Integer source;

    /**
     * 还款ID
     */
    private Long repaymentId;

    /**
     * 调整原因
     */
    private Long adjustReasonTypeId;

    /**
     * 调整原因
     */
    private String adjustReasonTypeName;

    /**
     * 调整备注
     */
    private String adjustRemark;

    /**
     * 调整类型(1常规,2浮动费率调整,3激励费率调整)
     */
    private Integer adjustType;

    /**
     * 系数
     */
    private BigDecimal feeRate;

    /**
     * 调整金额
     */
    private BigDecimal adjustAmount;

    /**
     * 调整分值
     */
    private BigDecimal adjustScore;

    /**
     * 总计分值(调整金额*系数+调整分值)
     */
    private BigDecimal totalScore;

    /**
     * 调整年
     */
    private Integer assessYear;

    /**
     * 调整月
     */
    private Integer assessMonth;

    /**
     * 是否包含催收有（1是0否)
     */
    private Integer included;

    /**
     * 创建时间
     */
    private Date createdTime;

    /**
     * 创建用户
     */
    private Long createdUserId;

    /**
     * 修改时间
     */
    private Date syncTime;

    /**
     * 是否删除（1是0否）
     */
    private Integer deleted;

    private BigDecimal sumTotalScore;

    private Long userId;

    private String userName;
    private Long unitId;
    private String unitName;
    private Long groupId;
    private String groupName;
    private String repayRemark;

    /**
     * 内部考核类型
     */
    private String internalAssessType;


    /**
     * 客户
     */
    private String customerName;

    /**
     * 省份
     */
    private String provinceName;

    /**
     * 账龄段
     */
    private String accountAge;

    /**
     * 服务类型
     */
    private String serviceName;

    /**
     * 产品类型
     */
    private String productType;

    /**
     * 委托日期
     */
    private Date entrustDate;
}