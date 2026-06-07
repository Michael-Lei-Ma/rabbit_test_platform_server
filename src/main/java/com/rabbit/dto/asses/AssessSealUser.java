package com.rabbit.dto.asses;


import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class AssessSealUser implements Serializable {
    /**
     * 主键Id
     */
     private Long id;

    /**
     * 考核年
     */
    private Integer assessYear;

    /**
     * 考核月
     */
    private Integer assessMonth;

    /**
     * 用户Id
     */
    private Long userId;

    /**
     * 用户编号
     */
    private String userCode;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 经营单位Id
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
     * 岗位Id
     */
    private Long positionId;

    /**
     * 岗位名称
     */
    private String positionName;

    /**
     * 岗位级别
     */
    private String positionLevel;

    /**
     * 组织简称
     */
    private String organizationShortName;

    /**
     * 职级
     */
    private String rank;

    /**
     * 组织角色Id
     */
    private String organizationRoleId;

    /**
     * 组织角色名称
     */
    private String organizationRoleName;

    /**
     * 用户状态 1-正式工 2-实习期 ...字典表：HR.STAFF_STATUS
     */
    private Integer userStatus;

    /**
     * 用户在职状态 字典表：hr_staff_status
     */
    private Integer jobStatus;

    /**
     * 入职时间
     */
    private Date inductionTime;

    /**
     * 转正时间
     */
    private Date formalTime;

    /**
     * 离职时间
     */
    private Date quitTime;

    /**
     * 创建时间
     */
    private Date createdTime;

    /**
     * 证件号
     */
    private String idNumber;

    /**
     * 是否启用 1-启用 0-未启用
     */
    private Integer enabled;

    /**
     * 登录账号
     */
    private String loginName;

    /**
     * 业务类型 0 其他 1 cbc 2 cbe 3 蚂蚁 4 集团 5 科技公司
     */
    private Integer bussinessType;

    /**
     * 上级用户Id
     */
    private Long bossId;

    /**
     * 同步时间
     */
    private Date syncTime;



}