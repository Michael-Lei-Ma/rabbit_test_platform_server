package com.rabbit.task;


import com.alibaba.fastjson.JSON;
import com.rabbit.common.enums.InvokerEnum;
import com.rabbit.model.*;
import com.rabbit.service.*;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * 自动化定时任务
 */
@Slf4j
@Component
public class AutoTestNewTask {

    @Autowired
    private ExcUiService excUiService;

    @Resource
    private ExcApiService excApiService;

    @Resource
    private IJobService jobService;

    @Resource
    private AssessVerificationService assessVerificationService;

    @XxlJob("UITestTaskJob")
    public void uiTest() throws Exception {
        XxlJobHelper.log("ui测试");
        Job jobParams = jobService.selectJobByXxlId(XxlJobHelper.getJobId());
        XxlJobHelper.log(jobParams == null ? null : JSON.toJSONString(jobParams));
//        if(jobParams == null){
//            return;
//        }
        final ExecutorService exec = Executors.newFixedThreadPool(1);

        try{
            Callable<String> call = new Callable<String>() {

                @Override
                public String call() throws Exception {
                    XxlJobHelper.log("线程执行开始");
                    excUiService.excJob(jobParams);
                    XxlJobHelper.log("线程执行结束");
                    return "线程执行完成.";
                }
            };
            XxlJobHelper.log("submit开始");
            exec.submit(call).get();
            XxlJobHelper.log("submit结束");
        }finally {
            XxlJobHelper.log("资源释放开始");
            exec.shutdownNow();
            XxlJobHelper.log("资源释放结束");
        }
        XxlJobHelper.log("ui测试end");
    }

    @XxlJob("APITestTaskJob")
    public void apiTest() throws Exception {
        XxlJobHelper.log("api测试");
        final ExecutorService exec = Executors.newFixedThreadPool(1);
        Job jobParams = jobService.selectJobByXxlId(XxlJobHelper.getJobId());
        XxlJobHelper.log(jobParams == null ? null : JSON.toJSONString(jobParams));
//        if(jobParams == null){
//            return;
//        }
        try{
            Callable<String> call = new Callable<String>() {
                @Override
                public String call() throws Exception {
                    XxlJobHelper.log("线程执行开始");
                    excApiService.excJob(jobParams, InvokerEnum.ADMIN.getCode());
                    XxlJobHelper.log("线程执行结束");
                    return "线程执行完成.";
                }
            };
            XxlJobHelper.log("submit开始");
            exec.submit(call).get();
            XxlJobHelper.log("submit结束");
        }finally {
            XxlJobHelper.log("资源释放开始");
            exec.shutdownNow();
            XxlJobHelper.log("资源释放结束");
            XxlJobHelper.log("api测试end");
        }
    }

    @XxlJob("assessTaskJob")
    public void assessTaskJob() throws Exception {
        XxlJobHelper.log("存储考核数据");
        final ExecutorService exec = Executors.newFixedThreadPool(1);
        Job jobParams = jobService.selectJobByXxlId(XxlJobHelper.getJobId());
        XxlJobHelper.log(jobParams == null ? null : JSON.toJSONString(jobParams));
        try{
            Callable<String> call = new Callable<String>() {
                @Override
                public String call() throws Exception {
                    assessVerificationService.ExecJob();
                    return "线程执行完成.";
                }
            };
            exec.submit(call).get();
        }finally {
            exec.shutdownNow();
        }
    }
}
