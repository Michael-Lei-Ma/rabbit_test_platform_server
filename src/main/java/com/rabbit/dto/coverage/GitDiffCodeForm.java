package com.rabbit.dto.coverage;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class GitDiffCodeForm {
    @ApiModelProperty(value = "环境id", required = true)
    @NotNull
    private Long envId;

    @ApiModelProperty(value = "服务名称", required = true)
    @NotBlank
    private String serverName;


    @ApiModelProperty(value = "git远程仓库地址", required = true)
    @NotBlank
    private String gitUrl;

    @ApiModelProperty(value = "git原始分支或tag", required = true)
    @NotBlank
    private String baseVersion;

    @ApiModelProperty(value = "git现分支或tag", required = true)
    @NotBlank
    private String nowVersion;

}
