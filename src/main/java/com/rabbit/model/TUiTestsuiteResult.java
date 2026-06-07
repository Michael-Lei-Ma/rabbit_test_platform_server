package com.rabbit.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class TUiTestsuiteResult implements Serializable {
    /**
    * id
    */
    private Long id;

    /**
    * 计划日志id
    */
    private Long planLogId;

    private Long suiteId;

    /**
    * 业务名称
    */
    private String suiteName;

    /**
    * 项目id
    */
    private Long projectId;

    /**
    * 执行状态 0成功 1失败 2跳过
    */
    private Integer status;

    /**
    * 用例总数
    */
    private Integer caseTotalCount;

    /**
    * 成功数
    */
    private Integer caseSuccCount;

    /**
    * 失败数
    */
    private Integer caseFailCount;

    /**
    * 未执行用例
    */
    private Integer caseSkipCount;

    /**
    * 结束时间
    */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /**
    * 备注
    */
    private String remark;

    /**
    * createBy
    */
    private String createBy;

    /**
    * createTime
    */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private static final long serialVersionUID = 1L;
}