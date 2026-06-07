package com.rabbit.dto.ioscar;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class AccountRepaymentResultDto implements Serializable {
    private static final long serialVersionUID = -1356724801593969614L;
    /**
     * 主键id
     */
    private Long id;

    /**
     * 还款信息ID
     */
    private Long repaymentId;

    /**
     * 案件id
     */
    private Long accountId;

    /**
     * 分配用户id  -1时为待分配
     */
    private Long userId;

    /**
     * 员工编号(调用CollectionCaseUtil里边的接口获取)
     */
    private String employeeCode;

    /**
     * 分配用户名称
     */
    private String userName;

    /**
     * 对应业绩组id
     */
    private Long groupId;

    /**
     * 对应业绩组名
     */
    private String groupName;

    /**
     * 对应业绩单位
     */
    private Long unitId;

    /**
     * 对应业绩经营单位名
     */
    private String unitName;

    /**
     * 外访编号
     */
    private Long visitRecordId;

    /**
     * 是否外访
     */
    private Integer visited;

    /**
     * 外访占比
     */
    private BigDecimal visitRate;

    /**
     * 电催占比
     */
    private BigDecimal userRepayRate;

    /**
     * 申查id
     */
    private Long askCheckRecordId;

    /**
     * 是否有申查（1是0否）
     */
    private Integer isAskCheck;

    /**
     * 备注
     */
    private String remark;

    /**
     * 还款调整记录（默认为-1）
     */
    private Long repaymentAdjustRecordId;

    /**
     * 结算编号 默认为-1
     */
    private Long settlementId;

    /**
     * 版本号
     */
    private Integer version;

}