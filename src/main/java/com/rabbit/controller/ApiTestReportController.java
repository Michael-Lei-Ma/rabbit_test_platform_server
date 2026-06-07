package com.rabbit.controller;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.api.ApiQueryStepReportForm;
import com.rabbit.dto.api.QuerySuiteReportForm;
import com.rabbit.model.*;
import com.rabbit.service.*;
import com.rabbit.utils.FastJSONHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

@Slf4j
@RestController
@RequestMapping("/apiReport")
@Api(tags = "接口自动化日志相关接口")
public class ApiTestReportController {

    @Resource
    private TApiTestPlanResultService tApiTestPlanResultService;

    @Resource
    private TApiTestsuiteResultService testsuiteApiResultService;

    @Resource
    private TApiTestcaseResultService apiCaseResultService;

    @Resource
    private TApiResultService apiResultService;


    @GetMapping("/planListPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPlanListPage(@RequestParam(value = "pageNum") int pageNum,
                                        @RequestParam(value = "pageSize") int pageSize,
                                        @RequestParam(value = "serchData",defaultValue = "{\"name\":\"\",\"status\":\"\",\"projectId\":1}") String serchData) {
        TApiTestPlanResult testPlanResultApi = FastJSONHelper.deserialize(serchData, TApiTestPlanResult.class);
        PageInfo pageInfo = tApiTestPlanResultService.findByAllwithPage(pageNum, pageSize, testPlanResultApi);
        return new ResponseInfo(true, pageInfo);
    }

    @Deprecated
    @GetMapping("/planById/{id}")
    @ApiOperation(value = "获取单条接口任务日志")
    public ResponseInfo getPlanById1(@PathVariable("id") Long planId) {
        return new ResponseInfo(true, tApiTestPlanResultService.selectByPrimaryKey(planId));
    }

    @GetMapping("/planById")
    @ApiOperation(value = "获取单条接口任务日志")
    public ResponseInfo getPlanById(@RequestParam("id") Long planId) {
        return new ResponseInfo(true, tApiTestPlanResultService.selectByPrimaryKey(planId));
    }

    @Deprecated
    @GetMapping("/suiteById/{id}")
    @ApiOperation(value = "获取单条用例集日志")
    public ResponseInfo getBusinessById1(@PathVariable("id") Long suiteId) {
        return new ResponseInfo(true, testsuiteApiResultService.selectByPrimaryKey(suiteId));
    }

    @GetMapping("/suiteById")
    @ApiOperation(value = "获取单条用例集日志")
    public ResponseInfo getBusinessById(@RequestParam("id") Long suiteId) {
        return new ResponseInfo(true, testsuiteApiResultService.selectByPrimaryKey(suiteId));
    }

    @GetMapping("/caseById/{id}")
    @ApiOperation(value = "获取单条接口用例日志")
    public ResponseInfo getCaseById(@PathVariable("id") Long suiteId) {
        return new ResponseInfo(true, apiCaseResultService.selectByPrimaryKey(suiteId));
    }

    @Deprecated
    @DeleteMapping("/removePlan/{planId}")
    @ApiOperation(value = "删除测试计划日志")
    public ResponseInfo delPlanLog1(@PathVariable("planId") Long planId) {
        tApiTestPlanResultService.deleteByPrimaryKey(planId);
        return new ResponseInfo(true, "删除测试计划日志成功");
    }

    @PostMapping("/removePlan")
    @ApiOperation(value = "删除测试计划日志")
    public ResponseInfo delPlanLog(@RequestParam("planId") Long planId) {
        tApiTestPlanResultService.deleteByPrimaryKey(planId);
        return new ResponseInfo(true, "删除测试计划日志成功");
    }

    @Deprecated
    @GetMapping("/suiteInfo/{planId}")
    @ApiOperation(value = "获取测试计划用例汇总信息信息")
    public ResponseInfo getBusinessInfoByPlanId1(@PathVariable("planId") Long planId) {
        return new ResponseInfo(true, testsuiteApiResultService.findByPlanIdCount(planId));
    }

    @GetMapping("/suiteInfo")
    @ApiOperation(value = "获取测试计划用例汇总信息信息")
    public ResponseInfo getBusinessInfoByPlanId(@RequestParam("planId") Long planId) {
        return new ResponseInfo(true, testsuiteApiResultService.findByPlanIdCount(planId));
    }

    @GetMapping("/suiteList")
    @ApiOperation(value = "获取带参业务流日志列表")
    public ResponseInfo getBusinessListPage(@Valid QuerySuiteReportForm testsuiteApiResult) {
        return new ResponseInfo(true, testsuiteApiResultService.findDtoByAll(testsuiteApiResult));
    }

    @PostMapping("/suiteList")
    @ApiOperation(value = "获取带参业务流日志列表")
    public ResponseInfo getBusinessListPageByPlanId(@Valid QuerySuiteReportForm testsuiteApiResult) {
        return new ResponseInfo(true, testsuiteApiResultService.findDtoByAll(testsuiteApiResult));
    }

    @GetMapping("/caseList")
    @ApiOperation(value = "获取用例日志列表")
    public ResponseInfo getCaseListPageByPlanId(TApiTestcaseResult apiCaseResult) {
        return new ResponseInfo(true, apiCaseResultService.findByAll(apiCaseResult));
    }

    @GetMapping("/stepList")
    @ApiOperation(value = "获取带参步骤日志列表")
    public ResponseInfo getStepListPage(@Valid ApiQueryStepReportForm apiResult) {
        return new ResponseInfo(true, apiResultService.findByAll(apiResult));
    }

}
