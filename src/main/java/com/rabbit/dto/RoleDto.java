package com.rabbit.dto;

import com.rabbit.model.Permission;
import com.rabbit.model.Role;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
public class RoleDto extends Role {
	private static final long serialVersionUID = 4218495592167610193L;

	@ApiModelProperty(value = "角色id,修改时必填")
	private Long id;

	@NotBlank
	@ApiModelProperty(value = "角色名称",required = true)
	private String name;

	@NotBlank
	@ApiModelProperty(value = "角色描述")
	private String description;
	private List<Long> permissionIds;
	private List<Permission> permissions;
}
