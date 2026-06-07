package com.rabbit.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.DelJobAndSuiteRelationForm;
import com.rabbit.dto.DisableJobAndSuiteRelationForm;
import com.rabbit.dto.JobAndSuiteRelationForm;
import com.rabbit.dto.JobDto;
import com.rabbit.dto.ui.JobChangeStatusForm;
import com.rabbit.dto.ui.JobDtoSaveForm;
import com.rabbit.model.*;
import com.rabbit.service.IJobService;
import com.rabbit.service.TApiPlanSuiteService;
import com.rabbit.service.TUiTestsuiteService;
import com.xxl.job.core.handler.annotation.XxlJob;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.net.SocketException;
import java.util.List;

/**
 * 调度任务信息操作处理
 */
@Slf4j
@RestController
@RequestMapping("/job")
@Api(tags = "UI自动化执行计划相关接口")
public class JobController {
    @Resource
    private IJobService jobService;

    @Resource
    private TUiTestsuiteService tUiTestsuiteService;

    @Resource
    private TApiPlanSuiteService planSuiteApiService;

    @GetMapping("/list")
    @ApiOperation(value = "定时任务列表")
    public ResponseInfo list(@RequestParam(value = "pageNum") int pageNum,
                             @RequestParam(value = "pageSize") int pageSize,
                             @RequestParam(value = "serchData",
                                     defaultValue = "{\"jobName\":\"\",\"methodName\":\"\",\"status\":\"\"}") String serchData) {
        JSONObject jsonObject = JSONObject.parseObject(serchData);
        Job job = JSONObject.toJavaObject(jsonObject, Job.class);
        PageInfo pageInfo = jobService.selectJobListPage(pageNum, pageSize, job);
        return new ResponseInfo(true, pageInfo);
    }

    @GetMapping("/listByCustomer")
    @ApiOperation(value = "执行计划列表")
    public ResponseInfo listByCustomer(@RequestParam(value = "pageNum") int pageNum,
                                       @RequestParam(value = "pageSize") int pageSize,
                                       @RequestParam(value = "serchData",
                                               defaultValue = "{\"jobGroup\":\"\",\"status\":\"\",\"projectId\":1,\"jobType\":1}") String serchData) {
        JSONObject jsonObject = JSONObject.parseObject(serchData);
        Job job = JSONObject.toJavaObject(jsonObject, Job.class);
        PageInfo pageInfo = jobService.selectCustomJobListPage(pageNum, pageSize, job);
        return new ResponseInfo(true, pageInfo);
    }


    @PostMapping("/export")
    public ResponseInfo export(Job job) {
        List<Job> list = jobService.selectJobList(job);
//        ExcelUtil<Job> util = new ExcelUtil<Job>(Job.class);
//        return util.exportExcel(list, "定时任务");
        return new ResponseInfo(true, list);
    }

    @PostMapping("/remove")
    @ApiOperation(value = "删除计划")
    @Transactional
    public ResponseInfo remove(@RequestParam(value = "id") Long id) {
        jobService.deleteJob(id);
        return new ResponseInfo(true, "删除成功");
    }

    @Deprecated
    @GetMapping("/detail/{jobId}")
    public ResponseInfo detail1(@PathVariable("jobId") Long jobId) {
        JobDto job = jobService.selectJobById(jobId);
        return new ResponseInfo(true, job);
    }

    @ApiOperation(value = "执行计划详情")
    @GetMapping("/detail")
    public ResponseInfo detail(@RequestParam(value = "id") Long id) {
        JobDto job = jobService.selectJobById(id);
        return new ResponseInfo(true, job);
    }

    @ApiOperation(value = "任务状态修改")
    @PostMapping("/changeStatus")
    public ResponseInfo changeStatus(@RequestBody @Valid JobChangeStatusForm job) {
        jobService.changeStatus(job);
        return new ResponseInfo(true, "修改成功");
    }

    @ApiOperation(value = "任务调度立即执行一次")
    @PostMapping("/run")
    public ResponseInfo run(@RequestParam (value = "id") Long id) throws SocketException {
        jobService.run(id);
        return new ResponseInfo(true, "执行成功");
    }


    @ApiOperation(value = "新增计划")
    @PostMapping("/add")
    @Transactional
    public ResponseInfo addSave(@RequestBody @Valid JobDtoSaveForm job) {
        if (!jobService.checkCronExpressionIsValid(job.getCronExpression())) {
            return new ResponseInfo(false, new ErrorInfo(300, "表达式错误"));
        }
        jobService.addPlan(job);
        return new ResponseInfo(true, "新增保存调度成功");
    }

    @ApiOperation(value = "新增任务和用例集关联关系")
    @PostMapping("/addPlanAndTestRelation")
    @Transactional
    public ResponseInfo addPlanAndTestRelation(@RequestBody @Valid JobAndSuiteRelationForm job) {
        jobService.addPlanAndTestRelation(job);
        return new ResponseInfo(true, "新增保存调度成功");
    }

    @ApiOperation(value = "删除任务和用例集关联关系")
    @PostMapping("/delPlanAndTestRelation")
    @Transactional
    public ResponseInfo delPlanAndTestRelation(@RequestBody @Valid DelJobAndSuiteRelationForm form) {
        jobService.delPlanAndTestRelation(form);
        return new ResponseInfo(true, "新增保存调度成功");
    }


    @ApiOperation(value = "禁用任务中的用例集")
    @PostMapping("/disablePlanAndTestRelation")
    @Transactional
    public ResponseInfo disablePlanAndTestRelation(@RequestBody @Valid DisableJobAndSuiteRelationForm form) {
        jobService.disablePlanAndTestRelation(form);
        return new ResponseInfo(true, "新增保存调度成功");
    }



    /**
     * 修改保存调度
     */
    @Deprecated
    @PutMapping("/edit")
    @Transactional
    public ResponseInfo editSave(@RequestBody JobDto job) {
        if (!jobService.checkCronExpressionIsValid(job.getCronExpression())) {
            return new ResponseInfo(false, new ErrorInfo(520, "表达式错误"));
        }
        log.info("修改定时任务==={}", job);
        if (job.getJobType() != null && job.getJobType().equals(4)) {
            tUiTestsuiteService.addUiSuiteToPlan(job.getSuiteList(),job.getJobId());
        } else if (job.getJobType() != null && job.getJobType().equals(3)) {
            planSuiteApiService.addApiSuiteToPlan(job.getApiSuiteList(),job.getJobId());
        }
        jobService.updateJobCron(job);
        return new ResponseInfo(true, "修改保存调度成功");
    }

    @ApiOperation(value = "修改计划")
    @PostMapping("/edit")
    @Transactional
    public ResponseInfo editSave(@RequestBody @Valid JobDtoSaveForm job) {
        if (!jobService.checkCronExpressionIsValid(job.getCronExpression())) {
            return new ResponseInfo(false, new ErrorInfo(520, "表达式错误"));
        }
        log.info("修改定时任务==={}", job);
//        if (job.getJobType() != null && job.getJobType().equals(4)) {
//            tTestsuiteUiService.addUiSuiteToPlan(job.getSuiteList(),job.getJobId());
//        } else if (job.getJobType() != null && job.getJobType().equals(3)) {
//            planSuiteApiService.addApiSuiteToPlan(job.getApiSuiteList(),job.getJobId());
//        }
        job.setMethodParams(JSONObject.toJSONString(job.getJobParams()));
        jobService.updateJobCron(job);
        return new ResponseInfo(true, "修改保存调度成功");
    }


    /**
     * 校验cron表达式是否有效
     */
    @Deprecated
    @PostMapping("/checkCronExpressionIsValid")
    public ResponseInfo checkCronExpressionIsValid(@RequestBody Job job) {
        return new ResponseInfo(true, jobService.checkCronExpressionIsValid(job.getCronExpression()));
    }
    @ApiOperation(value = "校验cron表达式是否有效")
    @PostMapping("/checkCronIsValid")
    public ResponseInfo checkCronExpressionIsValid(@RequestParam (value = "cronExpression") String cronExpression) {
        return new ResponseInfo(true, jobService.checkCronExpressionIsValid(cronExpression));
    }
}
