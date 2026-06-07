package com.rabbit.service;


import com.rabbit.dto.RoleDto;

public interface RoleService {

	void saveRole(RoleDto roleDto);

	void updateRole(RoleDto roleDto);

	void deleteRole(Long id);
}
