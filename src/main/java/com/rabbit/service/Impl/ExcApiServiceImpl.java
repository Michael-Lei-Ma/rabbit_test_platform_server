package com.rabbit.service.Impl;

import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.rabbit.dao.*;
import com.rabbit.dto.*;
import com.rabbit.model.*;
import com.rabbit.service.*;
import com.rabbit.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;

@Slf4j
@Service
public class ExcApiServiceImpl implements ExcApiService {

    @Resource
    private TApiTestPlanResultService planResultApiService;
    @Resource
    private TApiPlanSuiteMapper planSuiteApiMapper;
    @Resource
    private TApiSuiteCaseService tApiSuiteCaseService;
    @Resource
    private TApiTestcaseService tApiTestcaseService;
    @Resource
    private TApiTestsuiteResultMapper testsuiteApiResultMapper;
    @Resource
    private TApiTestcaseResultMapper apiCaseResultMapper;
    @Resource
    private TApiResultMapper apiResultMapper;
    @Autowired
    private SendMailSevice sendMailSevice;

    @Autowired
    private SendFeiShuService sendFeiShuService;

    @Autowired
    private ProjectService projectService;

    @Autowired
    private IJobService jobService;

    @Value("${server.servlet.context-path}")
    private String contextPath;

    @Value("${server.port}")
    private String webPort;

    @Value("${rabbit.reportEmailDoman}")
    private String reportEmailDoman;

    private static String EMAIL_REGEX = "^[a-z0-9A-Z]+[- | a-z0-9A-Z . _]+@([a-z0-9A-Z]+(-[a-z0-9A-Z]+)?\\.)+[a-z]{2,}$";


    @Override
    public TApiTestPlanResult excJob(Job job, Integer invoker) {
        JobParams jobParams = FastJSONHelper.deserialize(job.getMethodParams(), JobParams.class);
        log.info("开始执行接口自动化任务,测试自动化计划日志");
        TApiTestPlanResult planResultApi = new TApiTestPlanResult();
        planResultApi.setCreateTime(DateUtils.now());
        switch (invoker){
            case 1:
                planResultApi.setName(StringUtils.join("jenkins构建任务[",job.getJobGroup(),"]"));
                break;
            default:
                planResultApi.setName(job.getJobGroup());
                break;
        }
        planResultApi.setJobId(job.getJobId());
        planResultApi.setStatus(1);
        planResultApi.setProjectId(job.getProjectId());
        JobDto jobDto = jobService.selectJobById(job.getJobId());
        planResultApiService.insertSelective(planResultApi);
        if (CollectionUtils.isEmpty(jobDto.getApiSuiteList())){
            planResultApi.setRemark("任务【"+job.getJobGroup()+"】无可执行步骤,退出执行,任务已关闭");
            jobService.pauseJob(job);
        }
        jobDto.getApiSuiteList().forEach(o->{
            if (o.getIsValid() != 1){ //用例集启用状态
                return;
            }
            List<TApiSuiteCase> tApiSuiteCases = tApiSuiteCaseService.selectBySuiteId(o.getSuiteId());
            if (CollectionUtils.isEmpty(tApiSuiteCases)){
                planResultApi.setRemark("任务【"+job.getJobGroup()+"】无可执行步骤,退出执行,任务已关闭");
                jobService.pauseJob(job);
            }
        });
        try{
            log.info("调用执行机执行用例");
            excApiPlan(job.getJobId(), planResultApi, jobParams.getEnvId());
        } catch (Exception e){
            planResultApi.setStatus(4);
            planResultApi.setRemark("连接超时，任务【" + job.getJobGroup()+ "】执行失败");
            log.error("连接超时，任务【" + job.getJobGroup()+ "】执行失败", e);
        }
        if (planResultApi.getStatus().equals(0)) {
            planResultApi.setRemark("执行完毕");
            planResultApi.setStatus(2);
        } else {
            planResultApi.setStatus(5);
        }
        planResultApi.setEndTime(DateUtils.now());
        planResultApiService.updateByPrimaryKeySelective(planResultApi);
        if (jobParams.getIsSendEmail().equals(1)) {
            try {

                sendApiReportFeiShu(planResultApi.getId(), planResultApi.getName(), planResultApi.getSuiteTotalCount(),
                        planResultApi.getCreateTime(),planResultApi.getEndTime(),planResultApi.getJobId(),true);
//                sendApiReportMail(jobParams.getReceivers(), planResultApi.getId(), planResultApi.getName(),
//                planResultApi.getSuiteTotalCount(), planResultApi.getCreateTime());
            } catch (Exception e) {
                log.info("邮件发送失败", e);
                e.printStackTrace();
            }
        }
        return planResultApi;
    }

    private void excApiPlan(Long jobId, TApiTestPlanResult planResultApi, Integer envId) {
        planResultApi.setStatus(0);
        List<TApiPlanSuiteDto> byJobId = planSuiteApiMapper.findDtoByJobId(jobId);
        planResultApi.setSuiteTotalCount(byJobId.size());
        if (byJobId == null) {
            return;
        }
        int succCount = 0;
        int failCount = 0;
        for (TApiPlanSuiteDto planSuiteApi : byJobId) {
            TApiTestsuiteResult testsuiteApiResult = new TApiTestsuiteResult();
            testsuiteApiResult.setPlanLogId(planResultApi.getId());
            testsuiteApiResult.setProjectId(planResultApi.getProjectId());
            testsuiteApiResult.setSuiteId(planSuiteApi.getId());
            testsuiteApiResult.setSuiteName(planSuiteApi.getSuiteName());
            testsuiteApiResultMapper.insertSelective(testsuiteApiResult);
            if (planSuiteApi.getIsValid().equals(2)){  //禁用的不执行
                continue;
            }
            excApiSuite(planSuiteApi.getSuiteId(), testsuiteApiResult, envId);
            if (testsuiteApiResult.getStatus().equals(0)) {
                succCount = succCount + 1;
            } else {
                failCount = failCount + 1;
                planResultApi.setStatus(1);
            }
            testsuiteApiResult.setEndTime(DateUtils.now());
            testsuiteApiResultMapper.updateByPrimaryKeySelective(testsuiteApiResult);
        }
        planResultApi.setSuiteSuccCount(succCount);
        planResultApi.setSuiteFailCount(failCount);
    }

    private void excApiSuite(Long suiteId, TApiTestsuiteResult testsuiteApiResult, Integer envId){
        testsuiteApiResult.setStatus(0);
        List<ApiTestcaseDto> bySuiteId = tApiTestcaseService.selectDtoBySuiteId(suiteId);
        if (bySuiteId == null) {
            return;
        }
        int succCount = 0;
        int failCount = 0;
        for (ApiTestcaseDto testcaseApi : bySuiteId) {
            testcaseApi.setEnvId(Long.valueOf(envId));
            TApiTestcaseResultDto caseResultDto = tApiTestcaseService.excCase(testcaseApi);
            caseResultDto.setSuiteResultId(testsuiteApiResult.getId());
            if (caseResultDto.getStatus().equals(0)) {
                succCount = succCount + 1;
            } else {
                failCount = failCount + 1;
                testsuiteApiResult.setStatus(1);
            }
            caseResultDto.setPlanLogId(testsuiteApiResult.getPlanLogId());
            caseResultDto.setSuiteId(testsuiteApiResult.getSuiteId());
            caseResultDto.setSuiteName(testsuiteApiResult.getSuiteName());
            apiCaseResultMapper.insertSelective(caseResultDto);
            List<TApiResult> steps = caseResultDto.getSteps();
            for (TApiResult tApiResult : steps) {
                tApiResult.setCaseResultId(caseResultDto.getId());
                tApiResult.setPlanLogId(testsuiteApiResult.getPlanLogId());
                apiResultMapper.insertSelective(tApiResult);
            }
        }
        testsuiteApiResult.setCaseTotalCount(bySuiteId.size());
        testsuiteApiResult.setCaseSuccCount(succCount);
        testsuiteApiResult.setCaseFailCount(failCount);
    }

    private void sendApiReportMail(String sendTo, Long planLogId, String planLogName, int businesscount, Date createTime) throws Exception {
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
            TApiTestsuiteResult byPlanIdCount = testsuiteApiResultMapper.findByPlanIdCount(planLogId);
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
            sendMailSevice.sendMailTemplate(list, "任务：【" + planLogName + "】自动化测试结果邮件通知！", "api-test.ftl", uiTemplateParams);
        }
    }

    private void sendApiReportFeiShu(Long planLogId, String planLogName, int businesscount, Date createTime,Date endTime,
                                     Long jobId,boolean isApi)
            throws Exception {
        UiTemplateParams uiTemplateParams = new UiTemplateParams();
        TApiTestsuiteResult byPlanIdCount = testsuiteApiResultMapper.findByPlanIdCount(planLogId);
        Long businesstime = (endTime.getTime() - createTime.getTime()) / 1000;
        if (byPlanIdCount != null) {
           // uiTemplateParams.setBusinesstime(businesstime.intValue());   用例执行完成的时间不能插入后立即查询，会存在当前时间未更新，查询时间为负数情况
            uiTemplateParams.setCasecount(byPlanIdCount.getCaseTotalCount());
            uiTemplateParams.setCasesuc(byPlanIdCount.getCaseSuccCount());
            uiTemplateParams.setCasefail(byPlanIdCount.getCaseFailCount());
            uiTemplateParams.setCaseskip(byPlanIdCount.getCaseSkipCount());
        }
        uiTemplateParams.setPlanLogId(planLogId);
        uiTemplateParams.setCreateTime(DateUtil.format(createTime, "yyyy-MM-dd HH:mm:ss"));
        uiTemplateParams.setBusinesstime(businesstime.intValue());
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
        String jsonStr = buildMessageBody(uiTemplateParams,isApi);
        sendFeiShuService.sendReportFeiShu(jsonStr,isApi);

    }

    public String buildMessageBody(UiTemplateParams uiTemplateParams,Boolean isApi) {
        Map<String, Object> model = Maps.newHashMap();
        model.put("msg_type","post"); //富文本消息
        Map<String,Object> content = Maps.newHashMap();
        Map<String,Object> post = Maps.newHashMap();
        Map<String,Object> zhCN = Maps.newHashMap();
        String isApiStr = isApi ? "接口" : "web-UI";
        zhCN.put("title","亲爱的Tester：" +
                "以下是"+uiTemplateParams.getJobname()+"场景"+isApiStr+"覆盖的执行情况");
        List<Map<String,Object>> content1  = Lists.newArrayList();
        Map<String,Object> content1List1 = Maps.newHashMap();
        content1List1.put("tag","text");
        content1List1.put("text","构建日期："+uiTemplateParams.getCreateTime());
        content1.add(content1List1);

        List<Map<String,Object>> content2  = Lists.newArrayList();
        Map<String,Object> content2List1 = Maps.newHashMap();
        content2List1.put("tag","text");
        content2List1.put("text","本次共覆盖业务场景"+uiTemplateParams.getBusinesscount()+"个,耗时【"+uiTemplateParams.getBusinesstime()+"】秒");
        content2.add(content2List1);

        List<Map<String,Object>> content3  = Lists.newArrayList();
        Map<String,Object> content3List1 = Maps.newHashMap();
        content3List1.put("tag","text");
        content3List1.put("text","本次共覆盖业务场景用例【"+uiTemplateParams.getCasecount()+"】条");
        content3.add(content3List1);

        List<Map<String,Object>> content4  = Lists.newArrayList();
        Map<String,Object> content4List1 = Maps.newHashMap();
        content4List1.put("tag","text");
        content4List1.put("text","用例执行成功：【"+uiTemplateParams.getCasesuc()+"】条");
        content4.add(content4List1);

        List<Map<String,Object>> content5  = Lists.newArrayList();
        Map<String,Object> content5List1 = Maps.newHashMap();
        content5List1.put("tag","text");
        content5List1.put("text","用例执行失败：【"+uiTemplateParams.getCasefail()+"】条");
        content5.add(content5List1);

        Map<String,Object> content1List2 = Maps.newHashMap();
        content1List2.put("tag","a");
        content1List2.put("text","点击查看");
//        String apiUrl = StringUtils.join("http://",uiTemplateParams.getWebip(),":",uiTemplateParams.getWebport(),uiTemplateParams.getContextpath(),
//                "/#/apiTest/report/detail?id=",uiTemplateParams.getPlanLogId());
//        String uiUrl = StringUtils.join("http://",uiTemplateParams.getWebip(),":",uiTemplateParams.getWebport(),uiTemplateParams.getContextpath(),
//                "/#/uiTestNew/result/detail?id=",uiTemplateParams.getPlanLogId());
        String apiUrl = StringUtils.join("http://10.255.100.21:9528",
                "/#/apiTest/report/detail?id=",uiTemplateParams.getPlanLogId());
        String uiUrl = StringUtils.join("http://10.255.100.21:9528",
                "/#/uiTestNew/result/detail?id=",uiTemplateParams.getPlanLogId());
        String url = isApi ? apiUrl : uiUrl;
        content1List2.put("href",url);
        content1.add(content1List2);
        List<Object> list = Lists.newArrayList();
        list.add(content1);
        list.add(content2);
        list.add(content3);
        list.add(content4);
        list.add(content5);

        zhCN.put("content",list);
        post.put("zh-CN",zhCN);
        content.put("post",post);
        model.put("content",content);
        return JSON.toJSONString(model);
    }

}
