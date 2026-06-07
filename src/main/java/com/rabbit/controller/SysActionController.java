package com.rabbit.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.SysActionDto;
import com.rabbit.model.*;
import com.rabbit.service.SysActionService;
import com.rabbit.service.SysActionValueService;
import com.rabbit.utils.UserUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/action")
@Api(tags = "数据字典相关接口")
public class SysActionController {

    @Autowired
    private SysActionService sysActionService;

    @Autowired
    private SysActionValueService sysActionValueService;

    @GetMapping("/listAction")
    @ApiOperation(value = "字典列表-不分页")
    public ResponseInfo getPageList() {
        List<SysAction> sysActions = sysActionService.findAll();
        return new ResponseInfo(true, sysActions);
    }

    @PostMapping("/addAction")
    @ApiOperation(value = "添加字典")
    public ResponseInfo addAction(@RequestBody SysAction sysAction) {
        List<SysAction> sysActions = sysActionService.findByKey(sysAction.getKey());
        if (sysActions.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "数据字典【"+ sysAction.getKey() + "】已存在"));
        }
        sysAction.setUpdateBy(UserUtil.getLoginUser().getUsername());
        sysAction.setCreateBy(UserUtil.getLoginUser().getUsername());
        sysActionService.insertSelective(sysAction);
        return new ResponseInfo(true, "保存数据字典成功");
    }


    @PostMapping("/editAction")
    @ApiOperation(value = "修改字典")
    public ResponseInfo editAction(@RequestBody SysAction sysAction) {
        sysAction.setUpdateBy(UserUtil.getLoginUser().getUsername());
        sysActionService.updateByPrimaryKey(sysAction);
        return new ResponseInfo(true, "修改数据字典成功");
    }

    @PostMapping("/removeAction")
    @ApiOperation(value = "删除字典")
    public ResponseInfo removeAction(@RequestParam(value = "id") Long id) {
        sysActionService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除数据字典成功");
    }

    @GetMapping("/uiActionList")
    public ResponseInfo getUiActionList() {
        List<SysActionDto> uiActions = sysActionService.findUiActions();
        return new ResponseInfo(true, uiActions);
    }

    @GetMapping("/apiActionList")
    public ResponseInfo getApiActionList() {
        List<SysActionDto> uiActions = sysActionService.findApiActions();
        return new ResponseInfo(true, uiActions);
    }

    @GetMapping("/listActionValue")
    @ApiOperation(value = "参数内部key列表")
    public ResponseInfo getPageList(@RequestParam(value = "id") Long id) {
        List<SysActionValue> sysActionValues = sysActionValueService.findByActionId(id);
        return new ResponseInfo(true, sysActionValues);
    }

    @PostMapping("/addActionValue")
    @ApiOperation(value = "添加参数内部key")
    public ResponseInfo addActionValue(@RequestBody SysActionValue sysActionValue) {
        List<SysActionValue> sysActionValueList = sysActionValueService.findByActionIdAndKey(sysActionValue.getActionId(), sysActionValue.getKey());
        if (sysActionValueList.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "数据字典【"+sysActionValue.getKey() + "】已存在"));
        }
        sysActionValue.setUpdateBy(UserUtil.getLoginUser().getUsername());
        sysActionValue.setCreateBy(UserUtil.getLoginUser().getUsername());
        sysActionValueService.insertSelective(sysActionValue);
        return new ResponseInfo(true, "保存数据字典成功");
    }


    @PostMapping("/editActionValue")
    @ApiOperation(value = "修改参数内部key")
    public ResponseInfo editActionValue(@RequestBody SysActionValue sysActionValue) {
        List<SysActionValue> sysActionValueList = sysActionValueService.findByActionIdAndKeyAndIdNot(sysActionValue.getActionId(),
                sysActionValue.getKey(),sysActionValue.getId());
        if (sysActionValueList.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "数据字典【"+sysActionValue.getKey() + "】已存在"));
        }
        sysActionValue.setUpdateBy(UserUtil.getLoginUser().getUsername());
        sysActionValueService.updateByPrimaryKey(sysActionValue);
        return new ResponseInfo(true, "修改数据字典成功");
    }

    @PostMapping("/removeActionValue")
    @ApiOperation(value = "删除参数内部key")
    public ResponseInfo removeActionValue(@RequestParam(value = "id") Long id) {
        sysActionValueService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除数据字典成功");
    }

    @PostMapping("/getActionValueById")
    @ApiOperation(value = "根据id获取参数内部key")
    public ResponseInfo getActionValueById(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, sysActionValueService.selectByPrimaryKey(id));
    }

    @GetMapping("/actionValue/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum, @RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "serchData") String serchData) {
        JSONObject jsonObject = JSONObject.parseObject(serchData);
        SysActionValue sysActionValue = JSONObject.toJavaObject(jsonObject, SysActionValue.class);
        PageInfo pageInfo = sysActionValueService.findByAllwithPage(pageNum, pageSize, sysActionValue);
        return new ResponseInfo(true, pageInfo);
    }


}
