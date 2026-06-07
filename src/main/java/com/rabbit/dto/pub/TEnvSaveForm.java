package com.rabbit.dto.pub;

import com.rabbit.model.TEnv;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;


@Data
public class TEnvSaveForm extends TEnv {

    @ApiModelProperty(value = "环境id,修改时必填",required = true)
    private Long id;

    @ApiModelProperty(value = "环境名称",required = true)
    @NotBlank
    private String name;

    @ApiModelProperty(value = "服务域名",required = true)
    private List<ServerDomainForm> domain;

    @ApiModelProperty(value = "备注",required = true)
    private String remark;

    @ApiModelProperty(value = "项目id",required = true)
    private Long projectId;

    @ApiModelProperty(value = "项目环境id",required = true)
    private Long projectEnvId;
}
