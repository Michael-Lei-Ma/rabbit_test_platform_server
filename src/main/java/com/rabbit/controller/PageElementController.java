package com.rabbit.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.ui.TUiPageElementEditForm;
import com.rabbit.dto.ui.TUiPageElementSaveForm;
import com.rabbit.model.ErrorInfo;
import com.rabbit.model.TUiPageElement;
import com.rabbit.model.ResponseInfo;
import com.rabbit.service.TUiPageElementService;
import com.rabbit.utils.valid.ValidList;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/pageElement")
@Api(tags = "UI-页面元素相关接口")
public class PageElementController {

    @Autowired
    private TUiPageElementService TUiPageElementService;

    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchData",
                                            defaultValue = "{\"pageName\":\"\",\"pageId\":30,\"elementName\":\"\"}") String serchData) {
        JSONObject jsonObject = JSONObject.parseObject(serchData);
        TUiPageElement TUiPageElement = JSONObject.toJavaObject(jsonObject, TUiPageElement.class);
        PageInfo pageInfo = TUiPageElementService.findByAllwithPage(pageNum, pageSize, TUiPageElement);
        return new ResponseInfo(true, pageInfo);
    }

    @GetMapping("/listByProjectId/{id}")
    @ApiOperation(value = "通过项目id取页面")
    public ResponseInfo getlistProjectId(@PathVariable Long id) {
        List<TUiPageElement> projectPages = TUiPageElementService.findByProjectId(id);
        return new ResponseInfo(true, projectPages);
    }

    @PostMapping("/add")
    @ApiOperation(value = "新增")
    public ResponseInfo savaPageElement(@RequestBody @Valid TUiPageElementSaveForm pageElement) {
        List<TUiPageElement> TUiPageElements = TUiPageElementService.findByPageIdAndElementName(pageElement.getPageId(), pageElement.getElementName());
        if (TUiPageElements.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "页面元素" + pageElement.getElementName() + "已存在"));
        }
        TUiPageElementService.insertSelective(pageElement);
        return new ResponseInfo(true, "保存页面元素成功");
    }

    @Deprecated
    @PutMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editPageElement(@RequestBody TUiPageElement TUiPageElement) {
        if (StringUtils.isEmpty(TUiPageElement.getElementName()) || StringUtils.isEmpty(TUiPageElement.getByType()) || StringUtils.isEmpty(TUiPageElement.getByValue())) {
            return new ResponseInfo(false, new ErrorInfo(520, "有必填项为空 "));
        }
        List<TUiPageElement> TUiPageElements = TUiPageElementService.findByPageIdAndElementNameAndIdNot(TUiPageElement.getPageId(), TUiPageElement.getElementName(), TUiPageElement.getId());
        if (TUiPageElements.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "页面元素" + TUiPageElement.getElementName() + "已存在"));
        }
        TUiPageElementService.updateByPrimaryKey(TUiPageElement);
        return new ResponseInfo(true, "修改页面元素成功");
    }

    @PostMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editPageElement(@RequestBody @Valid TUiPageElementEditForm pageElement) {
        List<TUiPageElement> TUiPageElements = TUiPageElementService.findByPageIdAndElementNameAndIdNot(pageElement.getPageId(), pageElement.getElementName(), pageElement.getId());
        if (TUiPageElements.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "页面元素" + pageElement.getElementName() + "已存在"));
        }
        TUiPageElementService.updateByPrimaryKey(pageElement);
        return new ResponseInfo(true, "修改页面元素成功");
    }

    @Deprecated
    @PostMapping("/remove")
    @ApiOperation(value = "删除")
    public ResponseInfo delPageElement(@RequestBody TUiPageElement TUiPageElement) {
        TUiPageElementService.deleteByPrimaryKey(TUiPageElement.getId());
        return new ResponseInfo(true, "删除页面元素成功");
    }

    @PostMapping("/del")
    @ApiOperation(value = "删除")
    public ResponseInfo delPageElement(@RequestParam (value = "id") Long id) {
        TUiPageElementService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除页面元素成功");
    }

    @Deprecated
    @GetMapping("/copyElemenById/{id}")
    @ApiOperation(value = "通过id复制元素")
    public ResponseInfo copyElemenById1(@PathVariable Long id) {
        TUiPageElementService.copyElemenById(id);
        return new ResponseInfo(true, "复制成功");
    }

    @GetMapping("/copyElemenById")
    @ApiOperation(value = "通过id复制元素")
    public ResponseInfo copyElemenById(@RequestParam(value = "id") Long id) {
        TUiPageElementService.copyElemenById(id);
        return new ResponseInfo(true, "复制成功");
    }

    @PostMapping("/batchSaveElements")
    @ApiOperation(value = "批量保存")
    public ResponseInfo batchSaveElements(@RequestBody @Valid ValidList<TUiPageElementSaveForm> pageElements) {
        TUiPageElementService.batchSaveElements(pageElements);
        return new ResponseInfo(true, "批量保存成功");
    }
}
