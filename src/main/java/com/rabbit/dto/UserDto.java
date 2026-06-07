package com.rabbit.dto;

import com.rabbit.model.Project;
import com.rabbit.model.Role;
import com.rabbit.model.SysUser;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class UserDto extends SysUser {

	private static final long serialVersionUID = -184009306207076712L;

	@ApiModelProperty(value = "角色id",required = true)
	@NotNull
	private List<Long> roleIds;

	@ApiModelProperty(value = "项目id",required = true)
	private List<Long> projectIds;
	private List<Role> roles;
	private List<Project> projects;

	@ApiModelProperty(value = "默认项目id",required = true)
	@NotNull
	private Long projectId;
}
