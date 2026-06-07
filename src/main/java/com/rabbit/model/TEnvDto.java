package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rabbit.dto.pub.ServerDomainForm;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
public class TEnvDto implements Serializable {
    private Long id;
    private Long projectEnvId;
    private List<ServerDomainForm> domain;
    private Long projectId;

    /**
    * 环境名字
    */
    private String name;

    private String remark;

    /**
    * 创建人
    */
    private String createBy;

    /**
    * 创建时间
    */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private static final long serialVersionUID = 1L;
}