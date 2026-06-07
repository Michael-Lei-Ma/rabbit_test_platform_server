package com.rabbit.controller;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.api.ApiTestsuiteTestsuitSaveForm;
import com.rabbit.model.*;
import com.rabbit.service.TApiSuiteCaseService;
import com.rabbit.service.TApiTestcaseService;
import com.rabbit.service.TApiTestsuiteService;
import com.rabbit.utils.FastJSONHelper;
import com.rabbit.utils.UserUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/testsuiteApi")
@Api(tags = "API用例集相关接口")
public class TestSuiteApiController {

    @Resource
    private TApiTestcaseService tApiTestcaseService;

    @Resource
    private TApiSuiteCaseService suiteCaseApiService;

    @Resource
    private TApiTestsuiteService testsuiteApiService;

    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum, @RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "serchData") String serchData) {
        TApiTestsuite testsuiteApi = FastJSONHelper.deserialize(serchData, TApiTestsuite.class);
        PageInfo pageInfo = testsuiteApiService.findByAllwithPage(pageNum, pageSize, testsuiteApi);
        return new ResponseInfo(true, pageInfo);
    }

    @Deprecated
    @GetMapping("/listByProjectId/{id}")
    @ApiOperation(value = "根据项目id获取用例集列表")
    public ResponseInfo listByProjectId1(@PathVariable long id) {
        return new ResponseInfo(true, testsuiteApiService.findByProjectId(id,null));
    }

    @GetMapping("/listByProjectId")
    @ApiOperation(value = "根据项目id获取用例集列表")
    public ResponseInfo listByProjectId(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, testsuiteApiService.findByProjectId(id,null));
    }

    @PostMapping("/add")
    @ApiOperation(value = "新增用例集")
    public ResponseInfo savaTTestsuiteUi(@RequestBody @Valid ApiTestsuiteTestsuitSaveForm testsuiteApi) {
        List<TApiTestsuite> testsuiteUis = testsuiteApiService.selectByNameAndProjectId(testsuiteApi.getName(), testsuiteApi.getProjectId());
        if (testsuiteUis.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "接口用例集【" + testsuiteApi.getName() + "】已存在"));
        }
        testsuiteApi.setUpdateBy(UserUtil.getLoginUser().getUsername());
        testsuiteApi.setCreateBy(UserUtil.getLoginUser().getUsername());
        testsuiteApiService.insertSelective(testsuiteApi);
        return new ResponseInfo(true, "保存接口用例集成功");
    }

    @Deprecated
    @PutMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editTTestsuiteUi(@RequestBody TApiTestsuite testsuiteUi) {
        List<TApiTestsuite> testsuiteApis = testsuiteApiService.selectByNameAndProjectIdAndIdNot(testsuiteUi.getName(), testsuiteUi.getProjectId(), testsuiteUi.getId());
        if (testsuiteApis.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "接口用例集【" + testsuiteUi.getName() + "】已存在"));
        }
        testsuiteUi.setUpdateBy(UserUtil.getLoginUser().getUsername());
        testsuiteApiService.updateByPrimaryKey(testsuiteUi);
        return new ResponseInfo(true, "修改接口用例集成功");
    }


    @PostMapping("/edit")
    @ApiOperation(value = "编辑用例集")
    public ResponseInfo editTTestsuiteUi(@RequestBody @Valid ApiTestsuiteTestsuitSaveForm testsuiteUi) {
        List<TApiTestsuite> testsuiteApis = testsuiteApiService.selectByNameAndProjectIdAndIdNot(testsuiteUi.getName(), testsuiteUi.getProjectId(), testsuiteUi.getId());
        if (testsuiteApis.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "接口用例集【" + testsuiteUi.getName() + "】已存在"));
        }
        testsuiteUi.setUpdateBy(UserUtil.getLoginUser().getUsername());
        testsuiteApiService.updateByPrimaryKey(testsuiteUi);
        return new ResponseInfo(true, "修改接口用例集成功");
    }

    @Deprecated
    @PostMapping("/remove")
    @ApiOperation(value = "删除")
    public ResponseInfo delTTestsuiteUi(@RequestBody TApiTestsuite testsuiteApi) {
        testsuiteApiService.deleteByPrimaryKey(testsuiteApi.getId());
        return new ResponseInfo(true, "删除接口用例集成功");
    }

    @PostMapping("/del")
    @ApiOperation(value = "删除用例集")
    public ResponseInfo delTTestsuiteUi(@RequestParam(value = "id") Long id) {
        testsuiteApiService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除接口用例集成功");
    }

    @Deprecated
    @GetMapping("/listCaseById/{id}")
    @ApiOperation(value = "获取列表")
    public ResponseInfo listCaseById1(@PathVariable long id) {
        return new ResponseInfo(true, tApiTestcaseService.selectDtoBySuiteId(id));
    }

    @GetMapping("/listCaseById")
    @ApiOperation(value = "根据用例集id获取用例列表")
    public ResponseInfo listCaseById(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, tApiTestcaseService.selectDtoBySuiteId(id));
    }

    // todo 需要修改
    @PostMapping("/updateCaseSort")
    @ApiOperation(value = "更新用例排序")
    public ResponseInfo updateCaseSort(@RequestBody List<TApiSuiteCase> tApiSuiteCases) {
        suiteCaseApiService.updateCaseSort(tApiSuiteCases);
        return new ResponseInfo(true, "更新用例排序成功");
    }

    @PostMapping("/addCaseToSuite")
    @ApiOperation(value = "把用例加入用例集")
    public ResponseInfo addCaseToBusiness(@RequestBody List<TApiSuiteCase> tApiSuiteCases) {
        suiteCaseApiService.addCaseToSuite(tApiSuiteCases);
        return new ResponseInfo(true, "新增用例成功");
    }

    @Deprecated
    @PostMapping("/delSuiteCaseById/{id}")
    public ResponseInfo delSuitCaseByCaseId(@PathVariable Long id) {
        suiteCaseApiService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除成功");
    }

    @PostMapping("/delSuiteCaseById")
    @ApiOperation(value = "根据用例和用例集id删除关系")
    public ResponseInfo delSuiteCaseById(@RequestParam(value = "suiteCaseId") Long id) {
        suiteCaseApiService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除成功");
    }
}
