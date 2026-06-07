package com.rabbit.dto.api;

import com.rabbit.model.TApiTestsuite;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ApiTestsuiteTestsuitSaveForm extends TApiTestsuite {

    @ApiModelProperty(value = "用例集id,修改时必填")
    private Long id;

    @ApiModelProperty(value = "项目id",required = true)
    private Long projectId;

    @ApiModelProperty(value = "用例集名称",required = true)
    private String name;
}
