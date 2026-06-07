package com.rabbit.service.Impl;

import com.rabbit.dao.PermissionDao;
import com.rabbit.dto.sys.SysPermissionVo;
import com.rabbit.model.Permission;
import com.rabbit.service.PermissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class PermissionServiceImpl implements PermissionService {

	@Autowired
	private PermissionDao permissionDao;

	@Override
	public void save(Permission permission) {
		permissionDao.save(permission);
		log.debug("新增菜单{}", permission.getName());
	}

	@Override
	public void update(Permission permission) {
		permission.setIsDelete(0);
		permissionDao.update(permission);
	}

	@Override
	@Transactional
	public void remove(Long id) {
		//父节点
		Permission permission = permissionDao.getById(id);
		permission.setId(id);
		permission.setIsDelete(1);
		permissionDao.update(permission);
		List<Permission> list = permissionDao.selectByParentId(id);
		list.forEach(o->{
			o.setIsDelete(1);
			permissionDao.update(o);
		});
		log.debug("删除菜单id:{}", id);
	}

	@Override
	public List<Permission> getPermissionAll() {
		final List<Permission> permissions = permissionDao.listAll();
		List<Permission> firstLevel = permissions.stream().filter(p -> p.getParentId().equals(0L)).collect(Collectors.toList());
		firstLevel.parallelStream().forEach(p -> {
			setChild(p, permissions);
		});
		return firstLevel;
	}

	@Override
	public List<SysPermissionVo> getPermissionAllVo(Long roleId) {
		Set<Long> ids = new HashSet<>(permissionDao.childListIDByRoleId(roleId));
		final List<SysPermissionVo> permissions = permissionDao.listVoAll();
		List<SysPermissionVo> firstLevel = permissions.stream().filter(p -> p.getParentId().equals(0L)).collect(Collectors.toList());
		firstLevel.parallelStream().forEach(p -> {
			setChildCheck(p, permissions,ids);
		});
		return firstLevel;
	}


	@Override
	public List<Permission> getPermissionByUserId(Long userId) {
		final List<Permission> permissions = permissionDao.listByUserId(userId);
//         List<Permission> permissions = list.stream().filter(l -> l.getType().equals(1))
//                .collect(Collectors.toList());
		List<Permission> firstLevel = permissions.stream().filter(p -> p.getParentId().equals(0L)).collect(Collectors.toList());
		firstLevel.parallelStream().forEach(p -> {
			setChild(p, permissions);
		});
		return firstLevel;
	}

	private void setChild(Permission p, List<Permission> permissions) {
		List<Permission> child = permissions.parallelStream().filter(a -> a.getParentId().equals(p.getId())).collect(Collectors.toList());
		p.setChildren(child);
		if (!CollectionUtils.isEmpty(child)) {
			child.parallelStream().forEach(c -> {
				//递归设置子元素，多级菜单支持
				setChild(c, permissions);
			});
		}
	}

	/**
	 * 设置选中子节点
	 * @param p
	 * @param permissions
	 */
	private void setChildCheck(SysPermissionVo p, List<SysPermissionVo> permissions,Set<Long> checkChildPermission) {
		//子节点
		List<SysPermissionVo> child = permissions.parallelStream().filter(a -> a.getParentId().equals(p.getId())).collect(Collectors.toList());
		p.setChildren(child);
		if (!CollectionUtils.isEmpty(child)) {
			child.parallelStream().forEach(c -> {
				if (checkChildPermission.contains(c.getId())){
					c.setCheck(1);
					p.setCheck(1);
				}
				//递归设置子元素，多级菜单支持
				setChildCheck(c, permissions,checkChildPermission);
			});
		}
	}
}
