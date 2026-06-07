package com.rabbit.service.Impl;

import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dao.TUiTestcaseResultMapper;
import com.rabbit.dao.TUiTestPlanResultMapper;
import com.rabbit.dao.TUiTestsuiteResultMapper;
import com.rabbit.dto.TestcaseUiTestcaseResultDto;
import com.rabbit.model.TUiTestPlanResult;
import com.rabbit.model.TUiTestsuiteResult;
import com.rabbit.service.SendMailSevice;
import com.rabbit.utils.FreemarkerUtil;
import com.rabbit.utils.file.FileUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TUiTestcaseStepResultMapper;
import com.rabbit.model.TUiTestcaseStepResult;
import com.rabbit.service.TUiTestcaseStepResultService;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TUiTestcaseStepResultServiceImpl implements TUiTestcaseStepResultService {

    @Resource
    private TUiTestcaseStepResultMapper tUiTestcaseStepResultMapper;

    @Resource
    private TUiTestsuiteResultMapper testSuiteUiLogMapper;
    @Resource
    private TUiTestPlanResultMapper tUiTestPlanResultMapper;

    @Resource
    private TUiTestcaseResultMapper testCaseUiNewLogMapper;
    @Resource
    private SendMailSevice sendMailSevice;

    @Value("${fdfs.domain:}")
    private String domain;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return tUiTestcaseStepResultMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TUiTestcaseStepResult record) {
        return tUiTestcaseStepResultMapper.insert(record);
    }

    @Override
    public int insertSelective(TUiTestcaseStepResult record) {
        return tUiTestcaseStepResultMapper.insertSelective(record);
    }

    @Override
    public TUiTestcaseStepResult selectByPrimaryKey(Long id) {
        return tUiTestcaseStepResultMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiTestcaseStepResult record) {
        return tUiTestcaseStepResultMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiTestcaseStepResult record) {
        return tUiTestcaseStepResultMapper.updateByPrimaryKey(record);
    }

    @Override
    public PageInfo<TUiTestcaseStepResult> findByAllwithPage(int page, int pageSize, TUiTestcaseStepResult tUiTestcaseStepResult) {
        PageHelper.startPage(page, pageSize);
        List<TUiTestcaseStepResult> stepUiNewLogs = tUiTestcaseStepResultMapper.findByAll(tUiTestcaseStepResult);
        stepUiNewLogs.forEach(o->{
            String imgname = o.getImgname();
            //将图片的path转成base64
            String fullPath = imgname;
            o.setImgname(fullPath);
        });
        return new PageInfo<>(stepUiNewLogs);
    }

    @Override
    public String getReportHtml(Long logId, String language) {
        TUiTestsuiteResult planIdCountInfo = testSuiteUiLogMapper.findByPlanIdCount(logId);
        TUiTestPlanResult tUiTestPlanResult = tUiTestPlanResultMapper.selectByPrimaryKey(logId);
        List<TestcaseUiTestcaseResultDto> tTestCaseUiNewLogs = testCaseUiNewLogMapper.findDtoByPlanLogId(logId);
        if (!CollectionUtils.isEmpty(tTestCaseUiNewLogs)) {
            for (TestcaseUiTestcaseResultDto uiNewLogDto : tTestCaseUiNewLogs) {
                List<TUiTestcaseStepResult> testStepLogs = uiNewLogDto.getTestStepLogs();
                if (uiNewLogDto.getStatus() != 1) {
                    if (!CollectionUtils.isEmpty(testStepLogs)) {
                        for (TUiTestcaseStepResult testStepUiNewLog : testStepLogs) {
                            testStepUiNewLog.setImgname("");
                        }
                    }
                } else {
                    if (!CollectionUtils.isEmpty(testStepLogs)) {
                        for (TUiTestcaseStepResult testStepUiNewLog : testStepLogs) {
                            String imgname = testStepUiNewLog.getImgname();
                            //将图片的path转成base64
                            String fullPath = imgname;
                            File file = new File(fullPath);
                            if (file.exists()) {
                                String s = StrUtil.removeAllLineBreaks(FileUtils.ImageToBase64(fullPath));
                                testStepUiNewLog.setImgname(s);
                            } else {
                                testStepUiNewLog.setImgname("");
                            }
                        }
                    }
                }
            }
        }

        String process = "";
        Map<String, Object> model = new HashMap<>();
        model.put("suiteLog", planIdCountInfo);
        model.put("planLog", tUiTestPlanResult);
        model.put("dataList", tTestCaseUiNewLogs);
        try {
            if (language.equals("en")) {
                process = FreemarkerUtil.process("web-report-en.ftl", model);
            } else {
                process = FreemarkerUtil.process("web-report-zh.ftl", model);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
//        try {
//            sendMailSevice.sendMail("237371257@qq.com", "测试邮件", "邮件内容", "附件.html", process);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        return process;
    }
}
