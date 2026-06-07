package com.rabbit.dto.asses;

import lombok.Data;

import java.util.Date;

/**
 * @author zyy
 * @date 2023/7/11
 */
@Data
public class RepaymentUserCountFeeRateBo{

    /**
     * 内部考核类型
     */
    private String internalAssessType;

    /**
     * 客户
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
     * 账龄段
     */
    private String accountAge;

    /**
     * 省份
     */
    private String provinceName;

    /**
     * 委托日期
     */
    private Date entrustDate;

}
