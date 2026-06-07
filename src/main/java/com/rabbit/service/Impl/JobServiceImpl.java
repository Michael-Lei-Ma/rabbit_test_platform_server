package com.rabbit.service.Impl;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.common.constant.MessageConstants;
import com.rabbit.common.constant.ScheduleConstants;
import com.rabbit.common.constant.XxlJobTaskConstants;
import com.rabbit.dao.*;
import com.rabbit.dto.DelJobAndSuiteRelationForm;
import com.rabbit.dto.DisableJobAndSuiteRelationForm;
import com.rabbit.dto.JobAndSuiteRelationForm;
import com.rabbit.dto.JobDto;
import com.rabbit.dto.ui.JobChangeStatusForm;
import com.rabbit.dto.ui.JobDtoSaveForm;
import com.rabbit.model.Job;
import com.rabbit.model.TApiPlanSuite;
import com.rabbit.model.TUiPlanSuite;
import com.rabbit.service.IJobService;
import com.rabbit.service.TApiPlanSuiteService;
import com.rabbit.service.TUiTestsuiteService;
import com.rabbit.utils.*;
import com.rabbit.utils.xxlJob.CronUtils;
import com.rabbit.utils.xxlJob.XxlJobInfo;
import com.rabbit.utils.xxlJob.XxlJobUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.net.SocketException;
import java.util.Base64;
import java.util.List;

/**
 * 定时任务调度信息 服务层
 */
@Service
public class JobServiceImpl implements IJobService {

    private static final Logger log = LoggerFactory.getLogger(JobServiceImpl.class);


//    @Qualifier("schedulerFactoryBean")
//    @Autowired
//    private Scheduler scheduler;

    @Autowired
    private JobMapper jobMapper;

    @Autowired
    private TUiTestsuiteMapper tUiTestsuiteMapper;

    @Resource
    private TApiPlanSuiteMapper planSuiteApiMapper;
    @Autowired
    private TUiPlanSuiteMapper planSuiteUiMapper;

    @Resource
    private TApiPlanSuiteService planSuiteApiService;

    @Resource
    private TUiTestsuiteService tUiTestsuiteService;

    @Resource
    private XxlJobUtil xxlJobUtil;

    private final static String tokenName = "token";

    private final String base64Token = Base64.getEncoder().encodeToString(tokenName.getBytes());

    @Value("${xxl.job.executor.port}")
    private int port;
    /**
     * 项目启动时，初始化定时器
     */
    @PostConstruct
    public void init() {
        log.info("开始初始化定时器==============================");
        List<Job> jobList = jobMapper.selectJobAll();
        for (Job job : jobList) {
            XxlJobInfo xxlJobInfo = new XxlJobInfo();
            xxlJobInfo.setId(job.getXxlJobId().intValue());
            setJobHandler(xxlJobInfo,job.getJobType());
            xxlJobInfo.setAuthor(job.getCreateBy());
            xxlJobInfo.setScheduleConf(job.getCronExpression());
            xxlJobInfo.setJobDesc(job.getJobGroup());
            String editResult = xxlJobUtil.updateXxlJobInfo(xxlJobInfo,base64Token);
            Integer editCode = JSONObject.parseObject(editResult).getInteger("code");
            if (!editCode.equals(200)){ //修改失败说明任务不存在
                xxlJobInfo.setId(null);
                String addResult = xxlJobUtil.addXxlJobInfo(xxlJobInfo,base64Token);
                JSONObject addResultObject = JSONObject.parseObject(addResult);
                String content = addResultObject.get("content").toString();
                job.setXxlJobId(Long.valueOf(content));
            }
            jobMapper.updateJob(job);
        }
    }

    /**
     * 设置执行器
     * @param xxlJobInfo
     * @param jobType
     */
    private void setJobHandler(XxlJobInfo xxlJobInfo, Integer jobType) {
        switch (jobType){
            case 3:
                xxlJobInfo.setExecutorHandler(MessageConstants.EXECUTOR_API_HANDLER);
                break;
            case 4:
                xxlJobInfo.setExecutorHandler(MessageConstants.EXECUTOR_UI_HANDLER);
                break;
        }
    }


    /**
     * 获取quartz调度器的计划任务列表
     *
     * @param job 调度信息
     * @return
     */
    @Override
    public List<Job> selectJobList(Job job) {
        return jobMapper.selectJobList(job);
    }

    @Override
    public PageInfo selectJobListPage(int pageNum, int pageSize, Job job) {
        PageHelper.startPage(pageNum, pageSize);
        List<Job> list = jobMapper.selectJobList(job);
        PageInfo page = new PageInfo(list);
        return page;
    }

    @Override
    public PageInfo selectCustomJobListPage(int pageNum, int pageSize, Job job) {
        PageHelper.startPage(pageNum, pageSize);
        List<JobDto> list = jobMapper.selectCustomJobList(job);
        PageInfo page = new PageInfo(list);
        return page;
    }

    /**
     * 通过调度任务ID查询调度信息
     *
     * @param jobId 调度任务ID
     * @return 调度任务对象信息
     */
    @Override
    public JobDto selectJobById(Long jobId) {
        JobDto jobDto = jobMapper.selectJobById(jobId);
        if (jobDto.getJobType().equals(4)) {
            jobDto.setSuiteList(tUiTestsuiteMapper.findDtoByJobId(jobId));
        } else if (jobDto.getJobType().equals(3)) {
            jobDto.setApiSuiteList(planSuiteApiMapper.findDtoByJobId(jobId));
        }
        jobDto.setJobStatus(jobDto.getStatus());
        return jobDto;
    }

    @Override
    public JobDto selectJobByXxlId(Long xxljobId){
        return jobMapper.selectJobByXxlId(xxljobId);
    }

    /**
     * 暂停任务
     *
     * @param job 调度信息
     */
    @Override
    public int pauseJob(Job job) {
        job.setStatus(ScheduleConstants.Status.PAUSE.getValue());
        job.setUpdateBy(UserUtil.getLoginUser() == null ? null : UserUtil.getLoginUser().getUsername());
        int rows = jobMapper.updateJob(job);
        if (rows > 0){
            xxlJobUtil.pauseXxlJobInfo(job.getXxlJobId().intValue(),base64Token);
        }
        return rows;
    }

    /**
     * 恢复任务
     *
     * @param job 调度信息
     */
    @Override
    public int resumeJob(Job job) {
        job.setStatus(ScheduleConstants.Status.NORMAL.getValue());
        job.setUpdateBy(UserUtil.getLoginUser().getUsername());
        int rows = jobMapper.updateJob(job);
        if (rows > 0) {
            xxlJobUtil.startXxlJobInfo(job.getXxlJobId().intValue(),base64Token);
        }
        return rows;
    }

    /**
     * 删除任务后，所对应的trigger也将被删除
     *
     */
    @Override
    @Transactional
    public int deleteJob(Long id) {
        JobDto job = jobMapper.selectJobById(id);
        if (job.getJobType() != null && job.getJobType().equals(4)) {
            planSuiteUiMapper.deleteByJobId(job.getJobId());
        } else if (job.getJobType() != null && job.getJobType().equals(3)) {
            planSuiteApiService.deleteByJobId(job.getJobId());
        }
        int rows = jobMapper.deleteJobById(job.getJobId());
        if (rows > 0) {
            xxlJobUtil.removeXxlJobInfo(job.getXxlJobId().intValue(),base64Token);
        }
        return rows;
    }

    /**
     * 批量删除调度信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public void deleteJobByIds(String ids) {
        Long[] jobIds = Convert.toLongArray(ids);
        for (Long jobId : jobIds) {
            deleteJob(jobId);
        }
    }

    /**
     * 任务调度状态修改
     *
     * @param jobForm 调度信息
     */
    @Override
    public int changeStatus(JobChangeStatusForm jobForm) {
        String status = jobForm.getStatus();
        Job job = jobMapper.selectJobById(jobForm.getJobId());
        if (XxlJobTaskConstants.NORMAL.getValue().equals(status)) {
            xxlJobUtil.startXxlJobInfo(job.getXxlJobId().intValue(),base64Token);
        } else if (XxlJobTaskConstants.PAUSE.getValue().equals(status)) {
            xxlJobUtil.pauseXxlJobInfo(job.getXxlJobId().intValue(),base64Token);
        }
        job.setStatus(status);
        jobMapper.updateJob(job);
        return jobMapper.updateJob(job);
    }

    /**
     * 立即运行任务
     *
     * @param id 调度信息
     */
    @Override
    public int run(Long id) throws SocketException {
        Job job = selectJobById(id);
        String ipAddress = StringUtils.join("http://",NetUtil.getIp(),":", port);
        String jobTaskResult = xxlJobUtil.triggersJob(job.getXxlJobId().intValue(),JSONObject.toJSONString(job),ipAddress,base64Token);
        JSONObject jsonObject = JSONObject.parseObject(jobTaskResult);
        return jsonObject.getInteger(MessageConstants.CODE);
    }

    /**
     * 新增任务
     *
     * @param job 调度信息 调度信息
     */
    @Override
    public int insertJobCron(JobDtoSaveForm job) {
        job.setCreateBy(UserUtil.getLoginUser().getUsername());
        job.setMethodParams(JSONObject.toJSONString(job.getJobParams()));
        XxlJobInfo xxlJobInfo = new XxlJobInfo();
        xxlJobInfo.setAuthor(job.getCreateBy());
        xxlJobInfo.setScheduleConf(job.getCronExpression());
        xxlJobInfo.setJobDesc(job.getJobGroup());
        setJobHandler(xxlJobInfo,job.getJobType());
        String addResult = xxlJobUtil.addXxlJobInfo(xxlJobInfo,base64Token);
        JSONObject addResultObject = JSONObject.parseObject(addResult);
        String content = addResultObject.get("content").toString();
        job.setXxlJobId(Long.valueOf(content));
        return jobMapper.insertJob(job);
    }

    /**
     * 更新任务的时间表达式
     *
     * @param job 调度信息
     */
    @Override
    public int updateJobCron(Job job) {
        Job oldJob = jobMapper.selectJobById(job.getJobId());
        job.setUpdateBy(UserUtil.getLoginUser().getUsername());
        job.setXxlJobId(oldJob.getXxlJobId());
        int rows = jobMapper.updateJob(job);
        if (rows > 0) {
            XxlJobInfo xxlJobInfo = new XxlJobInfo();
            xxlJobInfo.setAuthor(job.getCreateBy());
            xxlJobInfo.setScheduleConf(job.getCronExpression());
            xxlJobInfo.setId(job.getXxlJobId().intValue());
            xxlJobInfo.setJobDesc(job.getJobGroup());
            xxlJobInfo.setAuthor(UserUtil.getLoginUser().getUsername());
            setJobHandler(xxlJobInfo,job.getJobType());
            xxlJobUtil.updateXxlJobInfo(xxlJobInfo,base64Token);
        }
        return rows;
    }

    /**
     * 校验cron表达式是否有效
     *
     * @param cronExpression 表达式
     * @return 结果
     */
    @Override
    public boolean checkCronExpressionIsValid(String cronExpression) {
        return CronUtils.isValid(cronExpression);
    }

    @Override
    public void addPlan(JobDtoSaveForm job) {
        this.insertJobCron(job);
        JobAndSuiteRelationForm form = new JobAndSuiteRelationForm();
        form.setSuiteList(job.getSuiteList());
        form.setApiSuiteList(job.getApiSuiteList());
        form.setJobType(job.getJobType());
        form.setJobId(job.getJobId());
        addPlanAndTestRelation(form);
    }

    @Override
    public void addPlanAndTestRelation(JobAndSuiteRelationForm testCaseForm) {
        if (testCaseForm.getJobType() != null && testCaseForm.getJobType().equals(4)) {
            tUiTestsuiteService.addUiSuiteToPlan(testCaseForm.getSuiteList(),testCaseForm.getJobId());
        } else if (testCaseForm.getJobType() != null && testCaseForm.getJobType().equals(3)) {
            planSuiteApiService.addApiSuiteToPlan(testCaseForm.getApiSuiteList(),testCaseForm.getJobId());
        }
    }

    @Override
    public void delPlanAndTestRelation(DelJobAndSuiteRelationForm form) {
        if (form.getJobType() != null && form.getJobType().equals(4)) {
            tUiTestsuiteService.delUiSuiteToPlan(form.getId());
        } else if (form.getJobType() != null && form.getJobType().equals(3)) {
            planSuiteApiService.delApiSuiteToPlan(form.getId());
        }

    }

    @Override
    public void disablePlanAndTestRelation(DisableJobAndSuiteRelationForm form) {
        if (form.getJobType() != null && form.getJobType().equals(4)) {
            TUiPlanSuite tUiPlanSuite = planSuiteUiMapper.selectByPrimaryKey(form.getId());
            tUiPlanSuite.setIsValid(form.getIsValid());
            planSuiteUiMapper.updateByPrimaryKeySelective(tUiPlanSuite);
        } else if (form.getJobType() != null && form.getJobType().equals(3)) {
            TApiPlanSuite tApiPlanSuite = planSuiteApiService.selectByPrimaryKey(form.getId());
            tApiPlanSuite.setIsValid(form.getIsValid());
            planSuiteApiService.updateByPrimaryKeySelective(tApiPlanSuite);
        }
    }

    @Override
    public List<Job> selectJobListByProjects(List<Long> projectIds,int jobType) {
        List<Job> jobs = jobMapper.selectJobListByProjects(projectIds,jobType);
        return jobs;
    }
}
