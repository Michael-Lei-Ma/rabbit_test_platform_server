package com.rabbit.dto.coverage;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class JacocoReportForm {

    @ApiModelProperty(value = "环境id", required = true)
    @NotNull
    private Long envId;
    /**
     * 代码变更文件
     */
    private String changeJson;
    /**
     * 服务名称
     */
    private String serverName;
}
