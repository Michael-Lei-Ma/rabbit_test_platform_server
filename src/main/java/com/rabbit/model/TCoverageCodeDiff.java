package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class TCoverageCodeDiff {
    private Long id;

    private Long envId;
    /**
     * 服务名称
     */
    private String serverName;

    private String gitUrl;

    private String baseVersion;
    private String nowVersion;
    /**
     * 增量报告生成时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;


}
