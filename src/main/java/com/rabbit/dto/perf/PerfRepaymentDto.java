package com.rabbit.dto.perf;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 还款表
 * @TableName perf_repayment
 */
@Data
public class PerfRepaymentDto implements Serializable {
    /**
     * 主键id
     */
    private Long id;

    /**
     * 数据来源：0-未知，1-cbc,2-cbe,3-zebra
     */
    private Integer source;

    /**
     * 债务人id
     */
    private Long debtorId;

    /**
     * 当前逾期金额
     */
    private BigDecimal currentOutAmount;

    /**
     * 还款金额
     */
    private BigDecimal repayAmount;

    /**
     * 结佣金额
     */
    private BigDecimal validAmount;

    /**
     * 还款时间
     */
    private Date repayTime;

    /**
     * 系数-费率
     */
    private BigDecimal feeRate;

    /**
     * 创建用户-登账用户
     */
    private Long createdUserId;

    /**
     * 是否捡钱（1是0否）根据还款类型判断
     */
    private Integer givend;

    /**
     * 还款备注(正常,自动还款,机器人捡钱,委前还款,到期后还款,贷方调整)
     */
    private String repayRemark;

    /**
     * 对应业绩单位
     */
    private Long unitId;

    /**
     * 对应业绩组id
     */
    private Long groupId;

    /**
     * 分配用户id  -1时为待分配
     */
    private Long userId;

    /**
     * 分配用户名称
     */
    private String userName;

    /**
     * 是否外访
     */
    private Integer visited;

    /**
     * 外访编号-外访记录Id
     */
    private Long visitRecordId;

    /**
     * 申查记录id
     */
    private Long askCheckRecordId;

    /**
     * 外访占比
     */
    private BigDecimal visitRate;

    /**
     * 电催占比
     */
    private BigDecimal userRepayRate;

    /**
     * 备注 -还款说明
     */
    private String remark;

    /**
     * 债务人姓名
     */
    private String debtorName;

    /**
     * 案件id
     */
    private Long accountId;

    /**
     * (账户ID)客户委托识别号(卡号/合同号/借据编号)
     */
    private String entrustIdNumber;

    /**
     * 省份id
     */
    private Long provinceId;

    /**
     * 省份名称
     */
    private String provinceName;

    /**
     * 城市id
     */
    private Long cityId;

    /**
     * 城市名称
     */
    private String cityName;

    /**
     * 客户id
     */
    private Long customerId;

    /**
     * 客户名称
     */
    private String customerName;

    /**
     * 服务类型id
     */
    private Long serviceId;

    /**
     * 服务类型名称
     */
    private String serviceName;

    /**
     * 币种
     */
    private String currencyTypeName;

    /**
     * 当前折合人民币(折合人民币)
     */
    private BigDecimal currentRmbAmount;

    /**
     * 账号
     */
    private String accountNumber;

    /**
     * 委托日期
     */
    private Date entrustDate;

    /**
     * 委托逾期期数
     */
    private String entrustAccountAge;

    /**
     * 账龄段
     */
    private String accountAge;

    /**
     * 客户手次
     */
    private String customerHand;

    /**
     * 内部考核类型
     */
    private String internalAssessType;

    /**
     * 产品类型
     */
    private String productType;

    /**
     * 客户区域
     */
    private String customerArea;

    /**
     * 担保类型
     */
    private String collateralType;

    /**
     * 客户账期
     */
    private String cusPaymentDays;

    /**
     * 产品二级分类
     */
    private String productTwoType;

    /**
     * 产品三级分类
     */
    private String productThreeType;

    /**
     * 案件特殊标识 
     */
    private String specialMark;

    /**
     * 申查金额
     */
    private BigDecimal askAmount;

    /**
     * 审查时间
     */
    private Date telaskCreatedTime;

    /**
     * 考核年
     */
    private Integer assessYear;

    /**
     * 考核月
     */
    private Integer assessMonth;

    /**
     * 是否已考核（1是0否)
     */
    private Integer assessed;

    /**
     * 创建时间-登账时间
     */
    private Date createdTime;

    /**
     * 同步时间
     */
    private Date syncTime;

    /**
     * 是否删除（1是0否）
     */
    private Integer deleted;

    /**
     * 业绩金额
     */
    private BigDecimal performanceAmount;

    /**
     * 是否贷方调整（1是0否）
     */
    private Integer creditAdjustment;

    /**
     * 坐席还款 （1是0否）
     */
    private Long seatTypeId;

    /**
     * 案件所属催收员id
     */
    private Long accountUserId;

    /**
     * 案件状态：1-新案、2-进行、3-完成、4-结单、5-撤单、6-暂停、7-禁催
     */
    private Integer accountStatus;

    /**
     * 结算编号
     */
    private Long settlementId;

    /**
     * 还款所属是否已考核（1是0否)
     */
    private Integer userAssessed;

    /**
     * 组别名称
     */
    private String groupName;

    /**
     * 经营单位名称
     */
    private String unitName;

    /**
     * 结佣总分值
     */
    private BigDecimal sumValidScore;

    /**
     * 电催总分值
     */
    private BigDecimal sumRepayScore;

    private BigDecimal sumRepaymentScore;

    /**
     * 分行
     */
    private String branchBank;

}