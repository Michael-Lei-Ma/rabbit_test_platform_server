package com.rabbit.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dao.RoleDao;
import com.rabbit.dto.RoleDto;
import com.rabbit.model.ErrorInfo;
import com.rabbit.model.ResponseInfo;
import com.rabbit.model.Role;
import com.rabbit.service.RoleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 角色相关接口
 */
@RestController
@RequestMapping("/roles")
@Api(tags = "角色相关接口")
public class RoleController {

    @Autowired
    private RoleService roleService;
    @Autowired
    private RoleDao roleDao;

    @Deprecated
    @PostMapping
//    @PreAuthorize("hasAuthority('sys:role:add')")
    public ResponseInfo saveRole(@RequestBody RoleDto roleDto) {
        roleService.saveRole(roleDto);
        return new ResponseInfo(true, "保存用户成功");
    }

    @PostMapping("/save")
    @ApiOperation(value = "保存角色")
    public ResponseInfo save(@RequestBody @Valid RoleDto roleDto) {
        roleService.saveRole(roleDto);
        return new ResponseInfo(true, "保存角色成功");
    }

    @PostMapping("/edit")
    @ApiOperation(value = "编辑角色")
    public ResponseInfo editRole(@RequestBody @Valid RoleDto roleDto) {
        if (roleDto.getId() == null){
            return new ResponseInfo(false, new ErrorInfo(520, "角色id不能为空"));
        }
        roleService.updateRole(roleDto);
        return new ResponseInfo(true, "保存角色成功");
    }

    @Deprecated
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:role:query')")
    public Role get(@PathVariable Long id) {
        return roleDao.getById(id);
    }

    @GetMapping("/selectOne")
    @ApiOperation(value = "通过id查询角色")
    public Role selectOne(@RequestParam(value = "id") Long id) {
        return roleDao.getById(id);
    }


    @GetMapping("/allByPage")
    @ApiOperation("角色列表-分页")
    public ResponseInfo rolesByPage(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchRole",defaultValue = "{\"name\":\"\",\"description\":\"\"}") String serchRole) {
        JSONObject jsonObject = JSONObject.parseObject(serchRole);
        RoleDto roleDto = JSONObject.toJavaObject(jsonObject, RoleDto.class);
        PageHelper.startPage(pageNum, pageSize);
        List<RoleDto> list = roleDao.listByPage(roleDto);
        PageInfo page = new PageInfo(list);
        return new ResponseInfo(true, page);
    }

    @GetMapping("/all")
    @ApiOperation("角色列表-不分页")
    public ResponseInfo roles() {
        return new ResponseInfo(true, roleDao.listAll());
    }


    @Deprecated
    @GetMapping(params = "userId")
    @PreAuthorize("hasAnyAuthority('sys:user:query','sys:role:query')")
    public List<Role> roles(Long userId) {
        return roleDao.listByUserId(userId);
    }

    @PostMapping("/getRoleByUserId")
    @ApiOperation("通过用户id查询角色")
    public List<Role> roleList(@RequestParam(value = "userId") Long userId) {
        return roleDao.listByUserId(userId);
    }

    @Deprecated
    @DeleteMapping("/{id}")
    public ResponseInfo delete(@PathVariable Long id) {
        roleService.deleteRole(id);
        return new ResponseInfo(true, "删除角色成功");
    }

    @PostMapping("/remove")
    @ApiOperation("删除角色")
    public ResponseInfo remove(@RequestParam(value = "id") Long id) {
        roleService.deleteRole(id);
        return new ResponseInfo(true, "删除角色成功");
    }
}
