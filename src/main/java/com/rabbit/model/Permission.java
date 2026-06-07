package com.rabbit.model;

import com.rabbit.model.base.BaseEntity;
import lombok.Data;

import java.util.List;
@Data
public class Permission extends BaseEntity<Long> {

	private static final long serialVersionUID = 6180869216498363919L;

	private Long parentId;
	private String name;
	private String icon;
	private String path;
	private String redirect;
	private String activeMenu;
	private Integer type;
	private String permission;
	private Integer sort;
	private String component;
	private List<Permission> children;
	private Integer isDelete;
}
