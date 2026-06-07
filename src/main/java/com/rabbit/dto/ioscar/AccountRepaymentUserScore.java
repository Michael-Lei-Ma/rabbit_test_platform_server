package com.rabbit.dto.ioscar;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class AccountRepaymentUserScore implements Serializable {
    private Long id;
    private Long unitId;
    private String unitName;
    private Long groupId;
    private String groupName;
    private Long userId;
    private String userName;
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
    private BigDecimal repayScore;
    private BigDecimal validScore;
}
