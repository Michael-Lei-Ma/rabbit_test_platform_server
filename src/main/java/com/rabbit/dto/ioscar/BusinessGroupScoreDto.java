package com.rabbit.dto.ioscar;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class BusinessGroupScoreDto implements Serializable {

    private Long id;
    /**
     * 组id
     */
    private Long groupId;

    /**
     * 结佣分值
     */
    private BigDecimal validScore;

    /**
     * 电催总分值
     */
    private BigDecimal sumRepayScore;

    /**
     * 外访分值
     */
    private BigDecimal sumVisitScore;


    /**
     * 坐席分值
     */
    private BigDecimal seatScore;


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

    private Long unitId;

    private String unitName;

    private String groupName;

    private Long userId;
    private String userName;
    private String repayRemark;
    private BigDecimal repayScore;


    /**
     * 分行
     */
    private String branchBank;

}
