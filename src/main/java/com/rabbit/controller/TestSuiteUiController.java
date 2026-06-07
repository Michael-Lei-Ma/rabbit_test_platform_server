package com.rabbit.controller;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.ui.AddCaseToSuitesFormSuiteCase;
import com.rabbit.dto.ui.TUiTestsuiteEditForm;
import com.rabbit.dto.ui.TUiTestsuiteSaveForm;
import com.rabbit.model.*;
import com.rabbit.model.TUiTestsuite;
import com.rabbit.service.TUiTestsuiteService;
import com.rabbit.service.TUiTestcaseService;
import com.rabbit.utils.FastJSONHelper;
import com.rabbit.utils.UserUtil;
import com.rabbit.utils.valid.ValidList;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/testsuiteUi")
@Api(tags = "UI用例集相关接口")
public class TestSuiteUiController {

    @Autowired
    private TUiTestsuiteService tUiTestsuiteService;

    @Autowired
    private TUiTestcaseService tUiTestcaseService;

    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchData",
                                            defaultValue = "{\"name\":\"\",\"projectId\":1}") String serchData) {
        TUiTestsuite testsuiteUi = FastJSONHelper.deserialize(serchData, TUiTestsuite.class);
        PageInfo pageInfo = tUiTestsuiteService.findByAllwithPage(pageNum, pageSize, testsuiteUi);
        return new ResponseInfo(true, pageInfo);
    }

    @Deprecated
    @GetMapping("/listByProjectId/{id}")
    @ApiOperation(value = "获取列表")
    public ResponseInfo listByProjectId1(@PathVariable long id) {
        return new ResponseInfo(true, tUiTestsuiteService.findByProjectId(id,null));
    }


    @GetMapping("/listByProjectId")
    @ApiOperation(value = "获取列表")
    public ResponseInfo listByProjectId(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, tUiTestsuiteService.findByProjectId(id,null));
    }

    @Deprecated
    @GetMapping("/listCaseById/{id}")
    @ApiOperation(value = "获取列表")
    public ResponseInfo listCaseById1(@PathVariable long id) {
        return new ResponseInfo(true, tUiTestcaseService.selectDtoBySuiteId(id));
    }

    @GetMapping("/listCaseById")
    @ApiOperation(value = "获取列表")
    public ResponseInfo listCaseById(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, tUiTestcaseService.selectDtoBySuiteId(id));
    }


    @PostMapping("/add")
    @ApiOperation(value = "新增")
    public ResponseInfo savaTTestsuiteUi(@RequestBody @Valid TUiTestsuiteSaveForm testsuiteUi) {
        List<TUiTestsuite> testsuiteUis = tUiTestsuiteService.selectByNameAndProjectId(testsuiteUi.getName(),
                testsuiteUi.getProjectId());
        if (testsuiteUis.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520,
                    "UI用例集【" + testsuiteUi.getName() + "】已存在"));
        }
        testsuiteUi.setUpdateBy(UserUtil.getLoginUser().getUsername());
        testsuiteUi.setCreateBy(UserUtil.getLoginUser().getUsername());
        tUiTestsuiteService.insertSelective(testsuiteUi);
        return new ResponseInfo(true, "保存UI用例集成功");
    }

    @Deprecated
    @PutMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editTTestsuiteUi(@RequestBody TUiTestsuite testsuiteUi) {
        List<TUiTestsuite> testsuiteUis = tUiTestsuiteService.selectByNameAndProjectIdAndIdNot(testsuiteUi.getName(), testsuiteUi.getProjectId(), testsuiteUi.getId());
        if (testsuiteUis.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "UI用例集【" + testsuiteUi.getName() + "】已存在"));
        }
        testsuiteUi.setUpdateBy(UserUtil.getLoginUser().getUsername());
        tUiTestsuiteService.updateByPrimaryKey(testsuiteUi);
        return new ResponseInfo(true, "修改UI用例集成功");
    }

    @PostMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editTTestsuiteUi(@RequestBody @Valid TUiTestsuiteEditForm testsuiteUi) {
        List<TUiTestsuite> testsuiteUis = tUiTestsuiteService.selectByNameAndProjectIdAndIdNot(testsuiteUi.getName(), testsuiteUi.getProjectId(), testsuiteUi.getId());
        if (testsuiteUis.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "UI用例集【" + testsuiteUi.getName() + "】已存在"));
        }
        testsuiteUi.setUpdateBy(UserUtil.getLoginUser().getUsername());
        tUiTestsuiteService.updateByPrimaryKey(testsuiteUi);
        return new ResponseInfo(true, "修改UI用例集成功");
    }

    @Deprecated
    @PostMapping("/remove")
    @ApiOperation(value = "删除")
    public ResponseInfo delTTestsuiteUi(@RequestBody TUiTestsuite testsuiteUi) {
        tUiTestsuiteService.deleteByPrimaryKey(testsuiteUi.getId());
        return new ResponseInfo(true, "删除UI用例集成功");
    }

    @PostMapping("/del")
    @ApiOperation(value = "删除")
    public ResponseInfo delTTestsuiteUi(@RequestParam (value = "id") Long id) {
        tUiTestsuiteService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除UI用例集成功");
    }

    @PostMapping("/updateCaseSort")
    @ApiOperation(value = "更新用例排序")
    public ResponseInfo updateCaseSort(@RequestBody @Valid ValidList<AddCaseToSuitesFormSuiteCase> suiteCaseUis) {
        tUiTestsuiteService.updateCaseSort(suiteCaseUis);
        return new ResponseInfo(true, "更新用例排序成功");
    }

    @PostMapping("/addCaseToSuite")
    @ApiOperation(value = "把用例加入用例集")
    public ResponseInfo addCaseToBusiness(@RequestBody @Valid ValidList<AddCaseToSuitesFormSuiteCase> suiteCaseUis) {
        tUiTestsuiteService.addCaseToSuite(suiteCaseUis);
        return new ResponseInfo(true, "新增用例成功");
    }

    @Deprecated
    @PostMapping("/delSuiteCaseById/{id}")
    public ResponseInfo deleteBusinessCaseByCaseId(@PathVariable Long id) {
        tUiTestsuiteService.deleteSuiteCaseById(id);
        return new ResponseInfo(true, "删除用例集和用例关系成功");
    }

    @PostMapping("/delSuiteCaseById")
    public ResponseInfo delSuiteCaseById(@RequestParam(value = "id") Long id) {
        tUiTestsuiteService.deleteSuiteCaseById(id);
        return new ResponseInfo(true, "删除用例集和用例关系成功");
    }
}
