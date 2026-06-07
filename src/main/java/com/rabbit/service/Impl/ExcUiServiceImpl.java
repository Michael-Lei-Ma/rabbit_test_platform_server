package com.rabbit.service.Impl;

import com.alibaba.fastjson.JSONObject;
import com.rabbit.dao.TUiPlanSuiteMapper;
import com.rabbit.dao.TUiTestsuiteResultMapper;
import com.rabbit.dto.JobDto;
import com.rabbit.dto.UiTemplateParams;
import com.rabbit.dto.ui.UiTestcaseDto;
import com.rabbit.hessian.factory.config.ClientFactory;
import com.rabbit.model.*;
import com.rabbit.service.*;
import com.rabbit.utils.DateUtil;
import com.rabbit.utils.DateUtils;
import com.rabbit.utils.NetUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class ExcUiServiceImpl implements ExcUiService {

    @Autowired
    private ClientFactory clientFactory;

    @Autowired
    private ClientService clientService;

    @Autowired
    private TUiTestPlanResultService testPlanUiNewLogService;

    @Autowired
    private TUiPlanSuiteMapper tUiPlanSuiteMapper;

    @Autowired
    private TUiTestsuiteResultMapper testSuiteUiLogMapper;

    @Autowired
    private TUiTestsuiteResultService testSuiteUiLogService;


    @Autowired
    private SendMailSevice sendMailSevice;

    @Autowired
    private IJobService jobService;

    @Autowired
    private TUiTestcaseService tUiTestcaseService;

    @Autowired
    private TUiTestsuiteService tUiTestsuiteService;

    @Autowired
    private ExcApiService excApiService;

    @Autowired
    private ProjectService projectService;

    private static String EMAIL_REGEX = "^[a-z0-9A-Z]+[- | a-z0-9A-Z . _]+@([a-z0-9A-Z]+(-[a-z0-9A-Z]+)?\\.)+[a-z]{2,}$";

    @Value("${server.servlet.context-path}")
    private String contextPath;

    @Value("${server.port}")
    private String webPort;

    @Value("${rabbit.reportEmailDoman}")
    private String reportEmailDoman;

    @Autowired
    private SendFeiShuService sendFeiShuService;

    @Override
    public void excJob(Job job) {
        JSONObject jsonObject = JSONObject.parseObject(job.getMethodParams());
        JobParams jobParams = JSONObject.toJavaObject(jsonObject, JobParams.class);
        Client client = clientService.findById(jobParams.getClientId());
        log.info("开始执行ui自动化任务,测试自动化计划日志");
        TUiTestPlanResult tTestPlanUiLog = new TUiTestPlanResult();
        tTestPlanUiLog.setCreateTime(DateUtils.now());
        tTestPlanUiLog.setName(job.getJobGroup());
        tTestPlanUiLog.setJobId(job.getJobId());
        tTestPlanUiLog.setProjectId(job.getProjectId());
        tTestPlanUiLog.setStatus(1);
        testPlanUiNewLogService.insertSelective(tTestPlanUiLog);
        TUiTestPlanResult endPlanLog = new TUiTestPlanResult();
        endPlanLog.setId(tTestPlanUiLog.getId());
        JobDto jobDto = jobService.selectJobById(job.getJobId());
        if (CollectionUtils.isEmpty(jobDto.getSuiteList())) {
            pauseJob(endPlanLog, job);
        }
        jobDto.getSuiteList().forEach(o -> {
            List<UiTestcaseDto> testcaseUiNewDtos = tUiTestcaseService.selectDtoBySuiteId(o.getSuiteId());
            if (CollectionUtils.isEmpty(testcaseUiNewDtos)) {
                pauseJob(endPlanLog, job);
            }
            testcaseUiNewDtos.forEach(step -> {
                if (CollectionUtils.isEmpty(step.getTestSteps())) {
                    pauseJob(endPlanLog, job);
                }
            });
        });
        Result result = null;
        try {
            log.info("调用执行机执行用例");
            result = clientFactory.clientUiTestNewService(client.getClientIp(), client.getClientPort()).runPlan(job, tTestPlanUiLog.getId());
        } catch (Exception e) {
            endPlanLog.setStatus(4);
            endPlanLog.setRemark("连接客户端【" + client.getClientIp() + ":" + client.getClientPort() + "】失败");
            log.error("连接客户端【" + client.getClientIp() + ":" + client.getClientPort() + "】失败", e);
        }
        if (result != null && result.getFlag()) {
            endPlanLog.setRemark("执行完毕");
            endPlanLog.setStatus(2);
        } else {
            endPlanLog.setRemark(result == null ? "执行失败" : result.getMsg());
            endPlanLog.setStatus(5);
        }
        int totalCount = tUiPlanSuiteMapper.countByJobId(job.getJobId()).intValue();
        int succCount = testSuiteUiLogMapper.countByPlanLogIdAndStatus(tTestPlanUiLog.getId(), 0).intValue();
        int failCount = testSuiteUiLogMapper.countByPlanLogIdAndStatus(tTestPlanUiLog.getId(), 1).intValue();
        endPlanLog.setSuiteTotalCount(totalCount);
        endPlanLog.setSuiteSuccCount(succCount);
        endPlanLog.setSuiteFailCount(failCount);
        endPlanLog.setEndTime(DateUtils.now());
        testPlanUiNewLogService.updateByPrimaryKeySelective(endPlanLog);
        if (jobParams.getIsSendEmail().equals(1)) {
            try {
//                sendUiReportMail(jobParams.getReceivers(), tTestPlanUiLog.getId(), tTestPlanUiLog.getName(), totalCount, tTestPlanUiLog.getCreateTime());
                sendUiFeiShuReportMail(tTestPlanUiLog.getId(), tTestPlanUiLog.getName(), totalCount,
                        tTestPlanUiLog.getCreateTime(), false);
            } catch (Exception e) {
                log.info("邮件发送失败", e);
            }
        }
        log.info("执行ui自动化任务结束");
    }

    private String pauseJob(TUiTestPlanResult endPlanLog, Job job) {
        endPlanLog.setRemark("任务【" + job.getJobGroup() + "】无可执行步骤,退出执行,任务已关闭");
        endPlanLog.setStatus(5);
        jobService.pauseJob(job);
        return "任务【" + job.getJobGroup() + "】无可执行步骤,退出执行,任务已关闭";
    }

    private void sendUiReportMail(String sendTo, Long planLogId, String planLogName, int businesscount, Date createTime) throws Exception {
        String[] split = sendTo.replace("；", ";").split(";");
        List list = new ArrayList();
        for (String to : split) {
            String trim = to.trim();
            if (trim.matches(EMAIL_REGEX)) {
                list.add(trim);
            }
        }
        if (list.size() > 0) {
            UiTemplateParams uiTemplateParams = new UiTemplateParams();
            TUiTestsuiteResult byPlanIdCount = testSuiteUiLogService.findByPlanIdCount(planLogId);
            if (byPlanIdCount != null) {
                Long businesstime = (byPlanIdCount.getEndTime().getTime() - byPlanIdCount.getCreateTime().getTime()) / 1000;
                uiTemplateParams.setBusinesstime(businesstime.intValue());
                uiTemplateParams.setCasecount(byPlanIdCount.getCaseTotalCount());
                uiTemplateParams.setCasesuc(byPlanIdCount.getCaseSuccCount());
                uiTemplateParams.setCasefail(byPlanIdCount.getCaseFailCount());
                uiTemplateParams.setCaseskip(byPlanIdCount.getCaseSkipCount());
            }
            uiTemplateParams.setPlanLogId(planLogId);
            uiTemplateParams.setCreateTime(DateUtil.format(createTime, "yyyy-MM-dd HH:mm:ss"));
            uiTemplateParams.setJobname(planLogName);
//            uiTemplateParams.setWebip(InetAddress.getLocalHost().getHostAddress());
            if (reportEmailDoman == null || reportEmailDoman.trim().equals("")) {
                uiTemplateParams.setWebip(NetUtil.getLocalIpv4Address());
            } else {
                uiTemplateParams.setWebip(reportEmailDoman);
            }
            uiTemplateParams.setWebport(webPort);
            uiTemplateParams.setContextpath(contextPath);
            uiTemplateParams.setBusinesscount(businesscount);

            sendMailSevice.sendMailTemplate(list, "任务：【" + planLogName + "】自动化测试结果邮件通知！", "ui-test-new.ftl", uiTemplateParams);
        }
    }

    private void sendUiFeiShuReportMail(Long planLogId, String planLogName, int businesscount, Date createTime, Boolean isApi)
            throws Exception {
        UiTemplateParams uiTemplateParams = new UiTemplateParams();
        TUiTestsuiteResult byPlanIdCount = testSuiteUiLogService.findByPlanIdCount(planLogId);
        if (byPlanIdCount != null) {
            long businesstime = 0L;
            if (byPlanIdCount.getEndTime() != null){
                businesstime = (byPlanIdCount.getEndTime().getTime() - byPlanIdCount.getCreateTime().getTime()) / 1000;
            }
            uiTemplateParams.setBusinesstime((int) businesstime);
            uiTemplateParams.setCasecount(byPlanIdCount.getCaseTotalCount());
            uiTemplateParams.setCasesuc(byPlanIdCount.getCaseSuccCount());
            uiTemplateParams.setCasefail(byPlanIdCount.getCaseFailCount());
            uiTemplateParams.setCaseskip(byPlanIdCount.getCaseSkipCount());
        }
        uiTemplateParams.setPlanLogId(planLogId);
        uiTemplateParams.setCreateTime(DateUtil.format(createTime, "yyyy-MM-dd HH:mm:ss"));
        uiTemplateParams.setJobname(planLogName);
//            uiTemplateParams.setWebip(InetAddress.getLocalHost().getHostAddress());
        if (reportEmailDoman == null || reportEmailDoman.trim().equals("")) {
            uiTemplateParams.setWebip(NetUtil.getLocalIpv4Address());
        } else {
            uiTemplateParams.setWebip(reportEmailDoman);
        }
        uiTemplateParams.setWebport(webPort);
        uiTemplateParams.setContextpath(contextPath);
        uiTemplateParams.setBusinesscount(businesscount);
        Project project = projectService.selectByPrimaryKey(byPlanIdCount.getProjectId());
        String jsonStr = excApiService.buildMessageBody(uiTemplateParams, isApi);
        sendFeiShuService.sendReportFeiShu(jsonStr,isApi);
//            sendMailSevice.sendMailTemplate(list, "任务：【" + planLogName + "】自动化测试结果邮件通知！", "ui-test-new.ftl", uiTemplateParams);
    }

}