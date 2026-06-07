package com.rabbit.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class TUiPageElement implements Serializable {
    /**
     * id
     */
    private Long id;

    private Long pageId;

    /**
     * 元素名称
     */
    private String elementName;

    /**
     * 定位方式
     */
    private String byType;

    /**
     * 定位值
     */
    private String byValue;

    /**
     * 1：有效
     */
    private Integer isEnable;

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