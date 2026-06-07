package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
@Data
public class TApiSuite implements Serializable {
    /**
    * id
    */
    private Long id;

    /**
    * 分类名称
    */
    private String name;

    /**
    * 项目id
    */
    private Long projectId;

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