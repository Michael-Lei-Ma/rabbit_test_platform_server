package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.DelJobAndSuiteRelationForm;
import com.rabbit.dto.DisableJobAndSuiteRelationForm;
import com.rabbit.dto.JobAndSuiteRelationForm;
import com.rabbit.dto.JobDto;
import com.rabbit.dto.ui.JobChangeStatusForm;
import com.rabbit.dto.ui.JobDtoSaveForm;
import com.rabbit.model.Job;

import java.net.SocketException;
import java.util.List;

/**
 * 定时任务调度信息信息 服务层
 * 
 * @author ruoyi
 */
public interface IJobService
{
    /**
     * 获取quartz调度器的计划任务
     * 
     * @param job 调度信息
     * @return 调度任务集合
     */
    List<Job> selectJobList(Job job);

    PageInfo selectJobListPage(int pageNum, int pageSize, Job job);

//    获取客户化job
    PageInfo selectCustomJobListPage(int pageNum, int pageSize, Job job);

    /**
     * 通过调度任务ID查询调度信息
     * 
     * @param jobId 调度任务ID
     * @return 调度任务对象信息
     */
    JobDto selectJobById(Long jobId);

    JobDto selectJobByXxlId(Long xxljobId);

    /**
     * 暂停任务
     * 
     * @param job 调度信息
     * @return 结果
     */
    int pauseJob(Job job);

    /**
     * 恢复任务
     * 
     * @param job 调度信息
     * @return 结果
     */
    int resumeJob(Job job);

    /**
     * 删除任务后，所对应的trigger也将被删除
     * 
     * @param id 调度信息
     * @return 结果
     */
    int deleteJob(Long id);

    /**
     * 批量删除调度信息
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    void deleteJobByIds(String ids);

    /**
     * 任务调度状态修改
     * 
     * @param job 调度信息
     * @return 结果
     */
    int changeStatus(JobChangeStatusForm job);

    /**
     * 立即运行任务
     * 
     * @param id 调度信息
     * @return 结果
     */
    int run(Long id) throws SocketException;

    /**
     * 新增任务表达式
     * 
     * @param job 调度信息
     * @return 结果
     */
    int insertJobCron(JobDtoSaveForm job);

    /**
     * 更新任务的时间表达式
     * 
     * @param job 调度信息
     * @return 结果
     */
    int updateJobCron(Job job);
    
    /**
     * 校验cron表达式是否有效
     * 
     * @param cronExpression 表达式
     * @return 结果
     */
    boolean checkCronExpressionIsValid(String cronExpression);


    void addPlan(JobDtoSaveForm job);

    void addPlanAndTestRelation(JobAndSuiteRelationForm testCaseForm);

    void delPlanAndTestRelation(DelJobAndSuiteRelationForm form);

    void disablePlanAndTestRelation(DisableJobAndSuiteRelationForm form);

    List<Job> selectJobListByProjects(List<Long> projectIds,int jobType);
}
