package com.rabbit.dto.sys;

import com.rabbit.model.Client;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ClientPageDto extends Client {
    @ApiModelProperty(value = "项目名称")
    private String projectName;
}
