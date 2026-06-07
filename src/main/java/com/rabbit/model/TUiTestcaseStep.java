package com.rabbit.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class TUiTestcaseStep implements Serializable {
    private Long id;
    /**
     * 描述
     */
    private String name;

    /**
     * 关键字分类
     */
    private String actionType;

    /**
     * 关键字
     */
    private String action;

    /**
     * 关键字描述
     */
    private String actionRemark;

    private Long testcaseId;

    private Long pageId;

    /**
     * 元素id或数据库id
     */
    private Long elementId;

    private String optionData;

    /**
     * 1: UI 2: APP 3:接口
     */
    private Integer type;

    private String createBy;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private String updateBy;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private Long sort;

    private static final long serialVersionUID = 1L;
}