package com.rabbit.service;


import com.rabbit.dto.sys.SysPermissionVo;
import com.rabbit.model.Permission;

import java.util.List;

public interface PermissionService {

	void save(Permission permission);

	void update(Permission permission);

	void remove(Long id);

	List<Permission>  getPermissionAll();

	List<SysPermissionVo> getPermissionAllVo(Long roleId);

	List<Permission>  getPermissionByUserId(Long userId);
}
