package com.rabbit.dto.asses;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * perf_user_count_fee_rate
 *
 * @author
 */
@Data
public class UserCountFeeRateDto  implements Serializable {

    private Long id;

    /**
     * 客户名称
     */
    private String customerName;

    /**
     * 省份名称
     */
    private String provinceName;

    /**
     * 内部考核类型
     */
    private String taskTypeName;

    /**
     * 服务类型名称
     */
    private String serviceName;

    /**
     * 产品类型名称
     */
    private String proTypeName;

    /**
     * 开始委托日期
     */
    private Date beginOutDate;

    /**
     * 结束委托日期
     */
    private Date endOutDate;

    /**
     * 折算比例
     */
    private BigDecimal feeRate;

    /**
     * 账龄段
     */
    private String handName;

    private Integer ifContainBegin;

    private Integer ifContainEnd;

    /**
     * 备注
     */
    private String remarks;

    private Integer isValid;

    /**
     * 版本号
     */
    private Integer version;

    /**
     * 分行
     */
    private String branchBank;

}