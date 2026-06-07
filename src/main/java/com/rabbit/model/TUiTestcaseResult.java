package com.rabbit.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class TUiTestcaseResult implements Serializable {
    /**
     * id
     */
    private Long id;

    /**
     * 计划日志id
     */
    private Long planLogId;

    /**
     * 测试业务日志id
     */
    private Long suiteLogId;

    private Long suiteId;

    private String suiteName;

    private Long caseId;

    /**
     * 用例名称
     */
    private String caseName;

    /**
     * 执行状态 0成功 1失败 2跳过
     */
    private Integer status;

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