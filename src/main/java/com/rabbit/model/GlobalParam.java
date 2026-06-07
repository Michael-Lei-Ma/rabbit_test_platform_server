package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rabbit.model.po.GlobalVar;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.Data;

@Data
public class GlobalParam implements Serializable {
    /**
     * id
     */
    private Long id;

    /**
     * 参数名称
     */
    private String paramName;

    private Long projectId;

    /**
     * 参数类型：1、字符串 2、数值 3、布尔
     */
    private Integer paramType;

    /**
     * 参数值
     */
    private String paramValue;

    /**
     * 环境变量
     */
    private List<GlobalVar> envVars;

    /**
     * 类型：1、ui自动化  2、接口自动化 、3 、app自动化
     */
    private Integer type;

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

    /**
     * updateBy
     */
    private String updateBy;

    /**
     * updateTime
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}