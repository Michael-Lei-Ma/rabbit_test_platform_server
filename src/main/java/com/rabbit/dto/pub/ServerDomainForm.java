package com.rabbit.dto.pub;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ServerDomainForm {
    @ApiModelProperty(value = "服务名称",required = true)
    @NotBlank
    private String serverName;

    @ApiModelProperty(value = "服务域名",required = true)
    @NotBlank
    private String domain;
}
