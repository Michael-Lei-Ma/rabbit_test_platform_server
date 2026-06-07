package com.rabbit.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.github.pagehelper.PageInfo;
import com.rabbit.common.enums.CodeManageTypeEnum;
import com.rabbit.dto.ServerFolderAndIpDto;
import com.rabbit.dto.coverage.DiffMethodParams;
import com.rabbit.dto.coverage.GitDiffCodeForm;
import com.rabbit.dto.coverage.JacocoReportForm;
import com.rabbit.model.ErrorInfo;
import com.rabbit.model.ResponseInfo;
import com.rabbit.model.TCoverageCodeDiff;
import com.rabbit.model.TCoverageRecord;
import com.rabbit.service.CoverageService;
import com.rabbit.utils.HttpUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/jacoco")
@Api(tags = "覆盖率监管")
public class CoverageController {
    @Resource
    private CoverageService coverageService;


    @ApiOperation("git获取差异代码")
    @PostMapping(value = "/git/diffCode")
    public ResponseInfo getGitList(@RequestBody GitDiffCodeForm form) {
        TCoverageCodeDiff diffCode = coverageService.getServerCodeDiff(form.getServerName(),form.getEnvId());
        return new ResponseInfo(true,JSON.toJSONString(diffCode, SerializerFeature.WriteNullListAsEmpty));
    }

    //生成增量覆盖率文件，已整合
    @PostMapping("/changeReport1")
    public ResponseInfo changeReport1(@RequestBody GitDiffCodeForm form) throws IOException, IllegalAccessException {
        DiffMethodParams diffMethodParams = DiffMethodParams.builder()
                .repoUrl(StringUtils.trim(form.getGitUrl()))
                .baseVersion(StringUtils.trim(form.getBaseVersion()))
                .nowVersion(StringUtils.trim(form.getNowVersion()))
                .codeManageTypeEnum(CodeManageTypeEnum.GIT)
                .build();
        ServerFolderAndIpDto serverFolderAndIpDto = coverageService.getServerResourceFolder(form.getServerName(),form.getEnvId());
        log.info("文件夹名称--------------------"+serverFolderAndIpDto.getServerDirectoriesNew());
        log.info("文件夹名称--------------------"+serverFolderAndIpDto.getServerDirectories());
        if (serverFolderAndIpDto.getNacosResp().size() == 0){
            return new ResponseInfo(false, new ErrorInfo(520, "服务未启动"));
        }
        String jsonIns = serverFolderAndIpDto.getNacosResp().get(0).toString();
        log.info("nacos注册实例------------------"+serverFolderAndIpDto.getNacosResp());
        Map<String,Object> map = JSONObject.toJavaObject(JSONObject.parseObject(jsonIns), Map.class);
        String diffCodeFileUrl = coverageService.changeReport1(diffMethodParams,form.getServerName(),map,
                serverFolderAndIpDto.getServerDirectories(),serverFolderAndIpDto.getServerDirectoriesNew(),form.getEnvId());
        return new ResponseInfo(true,diffCodeFileUrl);
    }

    //生成全量覆盖率文件，已整合
    @PostMapping("/report1")
    public ResponseInfo report1(@RequestBody JacocoReportForm form) {
        ServerFolderAndIpDto serverFolderAndIpDto = coverageService.getServerResourceFolder(form.getServerName(),form.getEnvId());
        if (serverFolderAndIpDto.getNacosResp().size() == 0){
            return new ResponseInfo(false, new ErrorInfo(520, "服务未启动"));
        }
        log.info("文件夹名称--------------------"+serverFolderAndIpDto.getServerDirectoriesNew());
        log.info("文件夹名称--------------------"+serverFolderAndIpDto.getServerDirectories());
        log.info("nacos注册实例------------------"+serverFolderAndIpDto.getNacosResp());
        String jsonIns = serverFolderAndIpDto.getNacosResp().get(0).toString();
        Map<String,Object> map = JSONObject.toJavaObject(JSONObject.parseObject(jsonIns), Map.class);
        String diffCodeFileUrl = coverageService.report1(form,map,serverFolderAndIpDto.getServerDirectories(),
                serverFolderAndIpDto.getServerDirectoriesNew(),form.getEnvId());
        return new ResponseInfo(true,diffCodeFileUrl);
    }


    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchData",
                                            defaultValue = "{\"name\":\"\"}") String serchData) {
        JSONObject jsonObject = JSONObject.parseObject(serchData);
        TCoverageRecord tCoverageRecord = JSONObject.toJavaObject(jsonObject, TCoverageRecord.class);
        PageInfo pageInfo = coverageService.findByAllwithPage(pageNum, pageSize, tCoverageRecord);
        return new ResponseInfo(true, pageInfo);
    }

    //新增报告
    @PostMapping("/save")
    public ResponseInfo save(@RequestBody GitDiffCodeForm form) {
        coverageService.save(form.getServerName(),form.getEnvId());
        return new ResponseInfo(true,"保存成功");
    }

    //删除报告
    @PostMapping("/del")
    public ResponseInfo del(@RequestParam(value = "id") Long id) {
        coverageService.del(id);
        return new ResponseInfo(true,"保存成功");
    }
}
