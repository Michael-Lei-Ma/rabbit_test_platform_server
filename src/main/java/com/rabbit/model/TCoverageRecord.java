package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class TCoverageRecord {
    private Long id;
    private Long envId;
    /**
     * 服务名称
     */
    private String serverName;

    private Integer changeStatus;

    private String changeReport;

    /**
     * 增量报告生成时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date changeCreateTime;

    private Integer allStatus;

    private String allReport;

    /**
     * 全量报告生成时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date allCreateTime;


    /**
     * 创建人
     */
    private String createBy;

}
