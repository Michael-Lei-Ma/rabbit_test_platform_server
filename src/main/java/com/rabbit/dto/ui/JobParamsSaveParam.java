package com.rabbit.dto.ui;

import com.rabbit.model.JobParams;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class JobParamsSaveParam extends JobParams {

    @ApiModelProperty(value = "环境id",required = true)
    @NotNull
    private Integer envId;//环境id

    @ApiModelProperty(value = "客户端id",required = true)
    @NotNull
    private Long clientId;

    @ApiModelProperty(value = "浏览器",required = true)
    @NotBlank
    private String browserType;

    @ApiModelProperty(value = "是否发送邮件",required = true)
    @NotNull
    private Integer isSendEmail;//执行完毕是否发送邮件

    @ApiModelProperty(value = "收件人邮箱",required = true)
    private String receivers;//执行完毕是否发送邮件
}
