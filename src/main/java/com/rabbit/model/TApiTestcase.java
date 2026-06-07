package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rabbit.model.po.Action;
import com.rabbit.model.po.CaseVar;
import com.rabbit.model.po.Param;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.Data;

@Data
public class TApiTestcase implements Serializable {
    private Long id;

    private String name;

    /**
     * 环境id
     */
    private Long envId;

    /**
     * 前置执行器
     */
    private List<Action> beforeExcs;

    private Long projectId;

    /**
     * 超时时间，单位分
     */
    private Long timoutTime;

    /**
     * 失败了是否继续0：不继续，1：继续
     */
    private Integer failContinue;

    /**
     * 标签
     */
    private String flags;

    /**
     * 业务名参数
     */
    private List<Param> params;

    /**
     * 用例内部参数
     */
    private List<CaseVar> caseVars;

    /**
     * 1,用例、2：业务
     */
    private Integer caseType;

    /**
     * 备注
     */
    private String remark;

    private String createBy;

    private String updateBy;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}