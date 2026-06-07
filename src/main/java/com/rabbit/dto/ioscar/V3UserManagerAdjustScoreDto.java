package com.rabbit.dto.ioscar;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class V3UserManagerAdjustScoreDto implements Serializable {

    private Long id;
    private Long userId;
    private Date addTime;
    private String yearMonth;
    private Long unitId;
    private String unitName;
    private Long groupId;
    private String groupName;
    private String userName;
    private String repayRemark;
    private BigDecimal totalScore;
    private BigDecimal adjustObversionScore;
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

    /**
     * 分行
     */
    private String branchBank;

}
