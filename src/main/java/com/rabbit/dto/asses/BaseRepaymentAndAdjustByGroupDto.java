package com.rabbit.dto.asses;

import lombok.Data;

import java.io.Serializable;

@Data
public class BaseRepaymentAndAdjustByGroupDto implements Serializable {

    /**
     * 考核年
     */
    private Integer assessYear;

    /**
     * 考核月
     */
    private Integer assessMonth;

    /**
     * 经营单位id
     */
    private Long unitId;

    /**
     * 经营单位名称
     */
    private String unitName;

    /**
     * 组别id
     */
    private Long groupId;

    /**
     * 组别名称
     */
    private String groupName;

    /**
     * 人员id
     */
    private Long userId;

    /**
     * 人员名称
     */
    private String userName;

    /**
     * 员工id（ehr编号）
     */
    private String internalAssessType;

    /**
     * 客户Id
     */
    private Long customerId;

    /**
     * 客户名称
     */
    private String customerName;

    /**
     * 服务类型
     */
    private String serviceName;

    /**
     * 产品类型
     */
    private String productType;

    /**
     * 产品二级类型
     */
    private String productTwoType;

    /**
     * 客户手次
     */
    private String customerHand;

    /**
     * 账龄段
     */
    private String accountAge;

    /**
     * 客户区域
     */
    private String customerArea;

    /**
     * 案件特殊标识
     */
    private String specialMark;

    /**
     * 省份Id
     */
    private Long provinceId;

    /**
     * 省份名称
     */
    private String provinceName;

    /**
     * 城市Id
     */
    private Long cityId;

    /**
     * 城市名称
     */
    private String cityName;

    /**
     * 数据条数
     */
    private Integer count;

    /**
     * 电催分值
     */
    private String sumRepaymentScore;

    /**
     * 调整电催分值
     */
    private String sumAdjustScore;

    /**
     * 电催业绩金额总计
     */
    private String sumPerformanceAmount;

    /**
     * 电催还款金额总计
     */
    private String sumRepayAmount;

    /**
     * 电催有效还款金额总计
     */
    private String sumValidAmount;


}
