package com.rabbit.dto.api;

import com.rabbit.model.TApi;
import com.rabbit.model.po.*;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class ApiEditForm extends TApi {
    /**
     * id
     */
    @ApiModelProperty(value = "接口id", required = true)
    private Long id;

    @ApiModelProperty(value = "接口名称", required = true)
    @NotBlank
    private String name;

    @ApiModelProperty(value = "项目id")
    private Long projectId;

    @ApiModelProperty(value = "接口分类id", required = true)
    @NotNull
    private Long apiSuiteId;

    @ApiModelProperty(value = "请求类型", required = true)
    @NotBlank
    private String method;

    @ApiModelProperty(value = "环境id", required = true)
    @NotNull
    private Long envId;

    @ApiModelProperty(value = "请求的协议+域名", required = true)
    @NotBlank
    private String domain;

    /**
     * 请求路径
     */
    @ApiModelProperty(value = "请求路径", required = true)
    @NotBlank
    private String path;

    @ApiModelProperty(value = "类型,0公共接口 1业务流接口")
    private Integer type;

    @ApiModelProperty(value = "状态 0未完成 1已完成", required = true)
    @NotNull
    private Integer status;

    @ApiModelProperty(value = "前置处理器")
    private List<Action> beforeExcs;

    @ApiModelProperty(value = "请求头")
    private List<Header> reqHeader;

    @ApiModelProperty(value = "请求参数")
    private List<Query> reqQuery;

    @ApiModelProperty(value = "请求body form格式")
    private List<BodyData> reqBodyData;

    @ApiModelProperty(value = "请求body json格式")
    private String reqBodyJson;

    @ApiModelProperty(value = "请求body类型:from,raw")
    private String reqBodyType;

    @ApiModelProperty(value = "请求提取参数")
    private List<Extract> reqExtract;

    /**
     * 请求断言
     */
    @ApiModelProperty(value = "请求断言")
    private List<Assert> reqAssert;

}
