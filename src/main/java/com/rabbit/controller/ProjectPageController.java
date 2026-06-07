package com.rabbit.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.TUiPageDto;
import com.rabbit.dto.ui.TUiPageEditForm;
import com.rabbit.dto.ui.TUiPageSaveForm;
import com.rabbit.model.ErrorInfo;
import com.rabbit.model.TUiPage;
import com.rabbit.model.ResponseInfo;
import com.rabbit.service.TUiPageService;
import com.rabbit.utils.UserUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 项目页面相关接口
 */
@Slf4j
@RestController
@RequestMapping("/projectPage")
@Api(tags = "UI-项目页面相关接口")
public class ProjectPageController {

    @Autowired
    private TUiPageService TUiPageService;

    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchData",
                                            defaultValue = "{\"pageName\":\"\",\"projectId\":1}") String serchData) {
        JSONObject jsonObject = JSONObject.parseObject(serchData);
        TUiPage TUiPage = JSONObject.toJavaObject(jsonObject, TUiPage.class);
        PageInfo pageInfo = TUiPageService.findDtoByAllwithPage(pageNum, pageSize, TUiPage);
        return new ResponseInfo(true, pageInfo);
    }

    @Deprecated
    @GetMapping("/listByProjectId/{id}")
    public ResponseInfo getlistProjectId(@PathVariable Long id) {
        List<TUiPageDto> projectPages = TUiPageService.findDtoByProjectId(id,null);
        return new ResponseInfo(true, projectPages);
    }

    @GetMapping("/listByProjectId")
    @ApiOperation(value = "通过项目id取页面")
    public ResponseInfo getlistByProjectId(@RequestParam(value = "projectId") Long id) {
        List<TUiPageDto> projectPages = TUiPageService.findDtoByProjectId(id,null);
        return new ResponseInfo(true, projectPages);
    }

    @GetMapping("/listById/{id}")
    @ApiOperation(value = "通过id取页面")
    public ResponseInfo getlistById(@PathVariable Long id) {
        TUiPageDto projectPage = TUiPageService.selectDtoByPrimaryKey(id);
        return new ResponseInfo(true, projectPage);
    }


    @PostMapping("/add")
    @ApiOperation(value = "新增")
    public ResponseInfo savaProjectPage(@RequestBody @Valid TUiPageSaveForm projectPage) {
        List<TUiPageDto> projectPages = TUiPageService.findDtoByProjectIdAndPageName(projectPage.getProjectId(), projectPage.getPageName());
        if (projectPages.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "项目页面" + projectPage.getPageName() + "已存在"));
        }
        projectPage.setUpdateBy(UserUtil.getLoginUser().getUsername());
        projectPage.setCreateBy(UserUtil.getLoginUser().getUsername());
        TUiPageService.insertSelective(projectPage);
        return new ResponseInfo(true, "保存项目页面成功");
    }

    @Deprecated
    @PutMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editProjectPage(@RequestBody TUiPage TUiPage) {
        List<TUiPageDto> projectPages = TUiPageService.findDtoByProjectIdAndPageNameAndIdNot(TUiPage.getProjectId(), TUiPage.getPageName(), TUiPage.getId());
        if (projectPages.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "项目页面" + TUiPage.getPageName() + "已存在"));
        }
        TUiPage.setUpdateBy(UserUtil.getLoginUser().getUsername());
        TUiPageService.updateByPrimaryKey(TUiPage);
        return new ResponseInfo(true, "修改项目页面成功");
    }


    @PostMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editProjectPage(@RequestBody @Valid TUiPageEditForm projectPage) {
        List<TUiPageDto> projectPages = TUiPageService.findDtoByProjectIdAndPageNameAndIdNot(projectPage.getProjectId(), projectPage.getPageName(), projectPage.getId());
        if (projectPages.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "项目页面" + projectPage.getPageName() + "已存在"));
        }
        projectPage.setUpdateBy(UserUtil.getLoginUser().getUsername());
        TUiPageService.updateByPrimaryKey(projectPage);
        return new ResponseInfo(true, "修改项目页面成功");
    }


    @Deprecated
    @PostMapping("/remove")
    @ApiOperation(value = "删除")
    public ResponseInfo delProjectPage(@RequestBody TUiPage TUiPage) {
        TUiPageService.deleteByPrimaryKey(TUiPage.getId());
        return new ResponseInfo(true, "删除项目页面成功");
    }

    @Deprecated
    @GetMapping("/copyPageById/{id}")
    @ApiOperation(value = "通过id复制页面")
    public ResponseInfo copyPageById(@PathVariable Long id) {
        TUiPageService.copyPageById(id);
        return new ResponseInfo(true, "复制页面成功");
    }

    @PostMapping("/del")
    @ApiOperation(value = "删除")
    public ResponseInfo delProjectPage(@RequestParam (value = "id") Long id) {
        TUiPageService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除项目页面成功");
    }

    @GetMapping("/copyPage")
    @ApiOperation(value = "通过id复制页面")
    public ResponseInfo copyPage(@RequestParam(value = "id") Long id) {
        TUiPageService.copyPageById(id);
        return new ResponseInfo(true, "复制页面成功");
    }


}
