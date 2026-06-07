package com.rabbit.dto.sys;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class SysPermissionVo{

    private static final long serialVersionUID = 6180869216498363919L;

    private Long id;

    private Long parentId;
    @ApiModelProperty(value = "名称",required = true)
    private String name;
    @ApiModelProperty(value = "图标",required = true)
    private String icon;
    @ApiModelProperty(value = "路由",required = true)
    private String path;
    @ApiModelProperty(value = "重定向路径",required = true)
    private String redirect;

    private String activeMenu;
    @ApiModelProperty(value = "类型 1菜单 2按钮 3子页面",required = true)
    private Integer type;
    private String permission;
    @ApiModelProperty(value = "排序",required = true)
    private Integer sort;
    private String component;

    @ApiModelProperty(value = "是否选中 1选中 0或空不选中",required = true)
    private int check;
    private List<SysPermissionVo> children;
}
