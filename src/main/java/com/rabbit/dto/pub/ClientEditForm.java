package com.rabbit.dto.pub;

import com.rabbit.model.Client;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ClientEditForm extends Client {

    /**
     * id
     */
    @ApiModelProperty(value = "执行机id",required = true)
    @NotNull
    private Long id;

    @ApiModelProperty(value = "客户端名称",required = true)
    @NotBlank
    private String name;

    /**
     * 项目id
     */
    @ApiModelProperty(value = "项目id",required = true)
    @NotBlank
    private String projectIds;

    @ApiModelProperty(value = "客户端ip",required = true)
    @NotBlank
    private String clientIp;

    @ApiModelProperty(value = "客户端端口",required = true)
    @NotNull
    private Integer clientPort;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

}
