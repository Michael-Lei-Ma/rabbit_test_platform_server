package com.rabbit.controller;


import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dao.RoleDao;
import com.rabbit.dao.UserDao;
import com.rabbit.dto.UserDto;
import com.rabbit.model.ErrorInfo;
import com.rabbit.model.ResponseInfo;
import com.rabbit.model.SysUser;
import com.rabbit.service.ProjectService;
import com.rabbit.service.SysLogService;
import com.rabbit.service.UserService;
import com.rabbit.utils.UserUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 用户相关接口
 */

@RestController
@RequestMapping("/users")
@Api(tags = "系统设置-用户管理相关接口")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger("adminLogger");

    @Autowired
    private UserService userService;
    @Autowired
    private UserDao userDao;
    @Autowired
    private RoleDao roleDao;

    @Autowired
    private ProjectService projectService;

    @Autowired
    private SysLogService sysLogService;

    @Deprecated
    @PostMapping
//    @PreAuthorize("hasAuthority('sys:user:add')")
    public ResponseInfo saveUser(@RequestBody UserDto userDto) {
        Long projectId = userDto.getProjectId();
        if (projectId == null || projectId == -1) {
            return new ResponseInfo(false, new ErrorInfo(123, "请选择默认项目"));
        }
        SysUser u = userService.getUser(userDto.getUsername());
        if (u != null) {
            throw new IllegalArgumentException(userDto.getUsername() + "已存在");
        }
        userService.saveUser(userDto);
        return new ResponseInfo(true, "保存用户成功");
    }

    @PostMapping("/add")
    @ApiOperation(value = "新增")
    public ResponseInfo addUser(@RequestBody @Valid UserDto userDto) {
        Long projectId = userDto.getProjectId();
        if (projectId == null || projectId == -1) {
            return new ResponseInfo(false, new ErrorInfo(123, "请选择默认项目"));
        }
        SysUser u = userService.getUser(userDto.getUsername());
        if (u != null) {
            throw new IllegalArgumentException(userDto.getUsername() + "已存在");
        }
        userService.saveUser(userDto);
        return new ResponseInfo(true, "保存用户成功");
    }

    @Deprecated
    @PutMapping
//    @PreAuthorize("hasAuthority('sys:user:add')")
    public ResponseInfo updateUser(@RequestBody UserDto userDto) {
        Long projectId = userDto.getProjectId();
        if (projectId == null || projectId == -1) {
            return new ResponseInfo(false, new ErrorInfo(123, "请选择默认项目"));
        }
        return new ResponseInfo(true, userService.updateUser(userDto));
    }

    @PostMapping("/edit")
    @ApiOperation(value = "修改")
    public ResponseInfo editUser(@RequestBody @Valid UserDto userDto) {
        Long projectId = userDto.getProjectId();
        if (projectId == null || projectId == -1) {
            return new ResponseInfo(false, new ErrorInfo(123, "请选择默认项目"));
        }
        return new ResponseInfo(true, userService.updateUser(userDto));
    }
    @Deprecated
    @PutMapping(params = "headImgUrl")
    public void updateHeadImgUrl(String headImgUrl) {
        SysUser user = UserUtil.getLoginUser();
        UserDto userDto = new UserDto();
        BeanUtils.copyProperties(user, userDto);
        userDto.setHeadImgUrl(headImgUrl);
        userService.updateUser(userDto);
        log.debug("{}修改了头像", user.getUsername());
    }

    @Deprecated
    @PutMapping("/changePassword")
    @PreAuthorize("hasAuthority('sys:user:changePassword')")
    public ResponseInfo changePassword(@RequestParam(value = "username") String username, @RequestParam(value = "oldPassword") String oldPassword, @RequestParam(value = "newPassword") String newPassword) {
        userService.changePassword(username, oldPassword, newPassword);
        return new ResponseInfo(true, "修改密码成功");
    }

    @PostMapping("/changePassword")
    @ApiOperation(value = "修改密码")
    public ResponseInfo changePsd(@RequestParam(value = "username") String username,
                                       @RequestParam(value = "oldPassword") String oldPassword,
                                       @RequestParam(value = "newPassword") String newPassword) {
        userService.changePassword(username, oldPassword, newPassword);
        return new ResponseInfo(true, "修改密码成功");
    }

    @Deprecated
    @PutMapping("/changeProjectId")
    public ResponseInfo changeProjectId(@RequestParam(value = "projectId") Long projectId) {
        userService.changeProjectId(UserUtil.getLoginUser().getId(), projectId);
        return new ResponseInfo(true, "修用户默认项目成功");
    }

    @Deprecated
    @PutMapping("/resetPassword")
//    @PreAuthorize("hasAuthority('sys:user:resetPassword')")
    public ResponseInfo resetPwd(@RequestParam(value = "username") String username, @RequestParam(value = "newPassword") String newPassword) {
        String loginUser = UserUtil.getLoginUser().getUsername();
        log.info(username + "=========" + loginUser);
        if (username.equals("admin") & !username.equals(loginUser)) {
            return new ResponseInfo(false, new ErrorInfo(95, "admin账号必须admin用户进行重置"));
        }
        userService.resetPassword(username, newPassword);
        sysLogService.save(UserUtil.getLoginUser().getId(), "重置密码", true, "");
        return new ResponseInfo(true, "重置密码成功");
    }


    @PostMapping("/resetPassword")
    @ApiOperation(value = "重置密码")
    public ResponseInfo resetPassword(@RequestParam(value = "username") String username,
                                      @RequestParam(value = "newPassword") String newPassword) {
        String loginUser = UserUtil.getLoginUser().getUsername();
        log.info(username + "=========" + loginUser);
        if (username.equals("admin") & !username.equals(loginUser)) {
            return new ResponseInfo(false, new ErrorInfo(95, "admin账号必须admin用户进行重置"));
        }
        userService.resetPassword(username, newPassword);
        sysLogService.save(UserUtil.getLoginUser().getId(), "重置密码", true, "");
        return new ResponseInfo(true, "重置密码成功");
    }

    @Deprecated
    @GetMapping
//    @PreAuthorize("hasAuthority('sys:user:query')")
    public ResponseInfo listUsers(
            @RequestParam(value = "pageNum") int pageNum, @RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "serchUser") String serchUser) {
//        Page<UserDto> page = PageHelper.startPage(pageNum, pageSize);
        JSONObject jsonObject = JSONObject.parseObject(serchUser);
        UserDto userDto = JSONObject.toJavaObject(jsonObject, UserDto.class);
        PageHelper.startPage(pageNum, pageSize);
        List<UserDto> list = userDao.listByPage(userDto);
        for (UserDto userDto1 : list) {
            userDto1.setRoles(roleDao.listByUserId(userDto1.getId()));
            userDto1.setRoleIds(roleDao.listIdByUserId(userDto1.getId()));
            userDto1.setProjects(projectService.listByUserId(userDto1.getId()));
        }
        PageInfo page = new PageInfo(list);
//        System.out.println(page);
        return new ResponseInfo(true, page);
    }
    @GetMapping("listPage")
    @ApiOperation(value = "用户列表")
    public ResponseInfo listPage(
            @RequestParam(value = "pageNum") int pageNum, @RequestParam(value = "pageSize") int pageSize,
            @RequestParam(value = "serchUser",defaultValue = "{\"username\":\"\",\"nickname\":\"\",\"status\":\"\"}") String serchUser) {
        JSONObject jsonObject = JSONObject.parseObject(serchUser);
        UserDto userDto = JSONObject.toJavaObject(jsonObject, UserDto.class);
        PageHelper.startPage(pageNum, pageSize);
        List<UserDto> list = userDao.listByPage(userDto);
        for (UserDto userDto1 : list) {
            userDto1.setRoles(roleDao.listByUserId(userDto1.getId()));
            userDto1.setRoleIds(roleDao.listIdByUserId(userDto1.getId()));
            userDto1.setProjects(projectService.listByUserId(userDto1.getId()));
        }
        PageInfo page = new PageInfo(list);
        return new ResponseInfo(true, page);
    }

    @GetMapping("/current")
    @ApiOperation(value = "当前登录用户")
    public SysUser currentUser() {
        return UserUtil.getLoginUser();
    }

    @Deprecated
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:user:query')")
    public SysUser user(@PathVariable Long id) {
        return userDao.getById(id);
    }


    @GetMapping("selectOne")
    @ApiOperation(value = "根据id查询用户")
    public SysUser selectOne(@RequestParam(value = "id") Long id) {
        return userDao.getById(id);
    }

    @Deprecated
    @DeleteMapping("/{id}")
    public ResponseInfo deleteUser(@PathVariable Long id) {
        userDao.deleteUserById(id);
        userDao.deleteUserRole(id);
        return new ResponseInfo(true, "删除用户成功");
    }

    @GetMapping("/remove")
    @ApiOperation(value = "删除用户")
    public ResponseInfo removeUser(@RequestParam(value = "id") Long id) {
        userDao.deleteUserById(id);
        userDao.deleteUserRole(id);
        userDao.deleteUserProject(id);
        return new ResponseInfo(true, "删除用户成功");
    }


}
