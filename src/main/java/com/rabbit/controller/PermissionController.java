package com.rabbit.controller;

import com.rabbit.dao.PermissionDao;
import com.rabbit.dto.LoginUser;
import com.rabbit.dto.sys.SysPermissionVo;
import com.rabbit.model.Permission;
import com.rabbit.model.ResponseInfo;
import com.rabbit.service.PermissionService;
import com.rabbit.utils.UserUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 权限相关接口
 */
@RestController
@RequestMapping("/permissions")
@Api(tags = "菜单管理-用户权限相关接口")
public class PermissionController {

    @Autowired
    private PermissionDao permissionDao;
    @Autowired
    private PermissionService permissionService;
    @Autowired
    private UserDetailsService userDetailsService;

    @GetMapping("/current")
    @ApiOperation(value = "当前用户菜单权限")
    public ResponseInfo permissionsCurrent() {
        LoginUser loginUser = UserUtil.getLoginUser();
        return new ResponseInfo(true, userDetailsService.loadUserByUsername(loginUser.getUsername()));
    }

    @GetMapping("/rolePermission")
    @ApiOperation(value = "查看编辑角色菜单权限")
    public ResponseInfo permissionsList(@RequestParam(value = "roleId") Long roleId) {
        List<SysPermissionVo> permissionAll = permissionService.getPermissionAllVo(roleId);
        return new ResponseInfo(true, permissionAll);
    }


    @Deprecated
    @GetMapping
//	@PreAuthorize("hasAuthority('sys:menu:query')")
    public ResponseInfo permissionsList() {
        List<Permission> permissionAll = permissionService.getPermissionAll();
        return new ResponseInfo(true, permissionAll);
    }


    @GetMapping("/permissionsList")
    @ApiOperation(value = "菜单管理列表")
    public ResponseInfo permissionsList1() {
        List<Permission> permissionAll = permissionService.getPermissionAll();
        return new ResponseInfo(true, permissionAll);
    }

    @GetMapping("/allMenu")
    @ApiOperation(value = "所有菜单")
    public ResponseInfo permissionsAll() {
        List<Permission> permissionsAll = permissionDao.listAllMenu();
        return new ResponseInfo(true, permissionsAll);
    }


    @GetMapping(params = "roleId")
    @PreAuthorize("hasAnyAuthority('sys:menu:query','sys:role:query')")
    public List<Permission> listByRoleId(Long roleId) {
        return permissionDao.listByRoleId(roleId);
    }

    @ApiOperation(value = "已选中权限")
    @GetMapping("/childListID")
    public ResponseInfo listIDByRoleId(@RequestParam(value = "roleId") Long roleId) {
        return new ResponseInfo(true, permissionDao.childListIDByRoleId(roleId));
    }

    @Deprecated
    @PostMapping
//	@PreAuthorize("hasAuthority('sys:menu:add')")
    public ResponseInfo save(@RequestBody Permission permission) {
        permissionDao.save(permission);
        return new ResponseInfo(true, "保存资源成功");
    }

    @PostMapping("/save")
    @ApiOperation(value = "新增资源")
    public ResponseInfo add(@RequestBody Permission permission) {
        permissionDao.save(permission);
        return new ResponseInfo(true, "保存资源成功");
    }

    @Deprecated
    @GetMapping("/{id}")
//	@PreAuthorize("hasAuthority('sys:menu:query')")
    public ResponseInfo get(@PathVariable Long id) {
        Permission permission = permissionDao.getById(id);
        return new ResponseInfo(true, permission);
    }

    @Deprecated
    @PutMapping
//	@PreAuthorize("hasAuthority('sys:menu:add')")
    public ResponseInfo update(@RequestBody Permission permission) {
        permissionService.update(permission);
        return new ResponseInfo(true, "编辑资源成功");
    }

    @PostMapping("/edit")
    @ApiOperation(value = "修改资源")
    public ResponseInfo edit(@RequestBody Permission permission) {
        permissionService.update(permission);
        return new ResponseInfo(true, "编辑资源成功");
    }

    /**
     * 校验权限
     *
     * @return
     */
    @GetMapping("/owns")
    public Set<String> ownsPermission() {
        List<Permission> permissions = UserUtil.getLoginUser().getPermissions();
        if (CollectionUtils.isEmpty(permissions)) {
            return Collections.emptySet();
        }
        return permissions.parallelStream().filter(p -> !StringUtils.isEmpty(p.getPermission()))
                .map(Permission::getPermission).collect(Collectors.toSet());
    }

    @Deprecated
    @DeleteMapping("/{id}")
//	@PreAuthorize("hasAuthority('sys:menu:del')")
    public ResponseInfo delete(@PathVariable Long id) {
        permissionService.remove(id);
        return new ResponseInfo(true, "删除资源成功");
    }

    @PostMapping("/remove")
    @ApiOperation(value = "删除资源")
    public ResponseInfo remove(@RequestParam(value = "id") Long id) {
        permissionService.remove(id);
        return new ResponseInfo(true, "删除资源成功");
    }
}
