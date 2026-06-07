package com.rabbit.service.Impl;

import cn.com.icbf.framework.fastdfs.core.FastDfsTemplate;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dao.TCoverageCodeDiffMapper;
import com.rabbit.dao.TCoverageRecordMapper;
import com.rabbit.dto.ServerFolderAndIpDto;
import com.rabbit.dto.coverage.*;
import com.rabbit.model.SysAction;
import com.rabbit.model.SysActionValue;
import com.rabbit.model.TCoverageCodeDiff;
import com.rabbit.model.TCoverageRecord;
import com.rabbit.service.CoverageService;
import com.rabbit.service.SysActionService;
import com.rabbit.service.SysActionValueService;
import com.rabbit.utils.*;
import com.rabbit.utils.file.FileUtils;
import com.rabbit.vercontrol.VersionControlHandlerFactory;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class CoverageServiceImpl implements CoverageService {
    @Resource
    private DiscoveryClient discoveryClient;

    @Resource
    private FastDfsTemplate fastDfsTemplate;

    @Resource
    private TCoverageRecordMapper tCoverageRecordMapper;

    @Resource
    private TCoverageCodeDiffMapper tCoverageCodeDiffMapper;

    @Resource
    private SysActionService sysActionService;

    @Resource
    private SysActionValueService sysActionValueService;


    @Override
    public String dump(String serverName, Map<String,Object> instanceMap,Long envId){
        String jacocoExecPath = StringUtils.join(System.getProperty("user.dir"),"\\report\\exec\\",serverName,
                "\\",envId,"\\",DateUtils.getDate(),"\\",DateUtils.dateTimeNow()+".exec");
        String host = instanceMap.get("ip").toString();
        //拼接命令
        String command = StringUtils.join("java -jar ","org.jacoco.cli-0.8.7-SNAPSHOT-nodeps.jar",
                " dump ","--address ", host," --port ","8001", " --destfile ",jacocoExecPath);
        log.info("命令-----------------------"+command);
        int exitCode = ExecCommandUtil.execCommand(command);
        if (exitCode == 0){
            TCoverageRecord tCoverageRecord = new TCoverageRecord();
            tCoverageRecord.setServerName(serverName);
            List<TCoverageRecord> list = tCoverageRecordMapper.findByAll(tCoverageRecord);
            if (list.size() == 0){
                tCoverageRecord.setAllStatus(0);
                tCoverageRecord.setChangeStatus(0);
                tCoverageRecord.setCreateBy(UserUtil.getLoginUser().getUsername());
                tCoverageRecordMapper.insertSelective(tCoverageRecord);
            }
            return "命令执行成功";
        }
        throw new IllegalArgumentException("命令执行失败,请检查目标服务是否插桩成功");
    }

    /**
     * 生成增量报告
     **/
    @Override
    public String exeChangeReport(String serverName,String diffCodeFileUrl,List<String> serverDirectories,List<String> serverDirectoriesNew,Long envId) {
        TCoverageRecord tCoverageRecord = new TCoverageRecord();
        String reportName = serverName+"_jacocoChangeReport";
        tCoverageRecord.setServerName(serverName);
        tCoverageRecord.setEnvId(envId);
        List<TCoverageRecord> list = tCoverageRecordMapper.findByAll(tCoverageRecord);
        if (list.size()>0){
            tCoverageRecord = list.get(0);
        }
        String str = spliceCommand(serverName, serverDirectories,serverDirectoriesNew, reportName,"changeReport",envId);
        String command = StringUtils.join(str," --diffCodeFiles ",diffCodeFileUrl);
        log.info("增量报告生成命令----------------"+command);
        int exitCode =  ExecCommandUtil.execCommand(command);
        String filePath = "";
        if (exitCode == 0){
            FileUtils.deleteFile(diffCodeFileUrl);
            String filePathName = StringUtils.join(System.getProperty("user.dir"),"\\report\\changeReport","\\",reportName);
            filePath = handFile(filePathName,filePath);
            tCoverageRecord.setChangeReport(filePath);
            tCoverageRecord.setChangeStatus(1);
            tCoverageRecord.setChangeCreateTime(DateUtils.now());
            tCoverageRecordMapper.updateByPrimaryKeySelective(tCoverageRecord);
        }
        return filePath;
    }

    private String handFile(String filePathName,String filePath) {
        String fileZip = StringUtils.join(filePathName,".zip");
        FileTOZip.createZip(filePathName,fileZip);
        File uploadPath = new File(fileZip);
        try {
            filePath = fastDfsTemplate.upload(uploadPath);
            log.info("-----------上传成功-----------");
            log.info("文件地址================================================"+filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
        FileUtils.delFile(new File(filePathName));
        FileUtils.deleteFile(fileZip);
        return filePath;
    }

    @Override
    public String changeReport1(DiffMethodParams diffMethodParams,String serverName,Map<String,Object> instanceMap,
                                List<String> serverDirectories,List<String> serverDirectoriesNew,Long envId) throws IOException, IllegalAccessException {
        //1.生成代码差异文件  2.将git仓库和分支信息存储至数据库中
        //2.调用exec命令生成 exec文件:先判断文件是否已存在，是则直接用，否则生成
        //3.调用 changeReport生成增量覆盖率文件
        String diffCodeFileUrl = getDiffCode(diffMethodParams,serverName,envId);
        //生成exec文件
        dump(serverName,instanceMap,envId);
        //生成增量覆盖率文件
        return exeChangeReport(serverName,diffCodeFileUrl,serverDirectories,serverDirectoriesNew,envId);
    }

    @Override
    public List<ServiceInstance> getAllInstance(String serverName) {
        //通过服务名称获取nacos注册的ip
        return discoveryClient.getInstances(serverName);
    }

    @Override
    public String execReport(String serverName, List<String> serverDirectories,List<String> serverDirectoriesNew,Long envId) {
        TCoverageRecord tCoverageRecord = new TCoverageRecord();
        tCoverageRecord.setServerName(serverName);
        List<TCoverageRecord> list = tCoverageRecordMapper.findByAll(tCoverageRecord);
        if (list.size()>0){
            tCoverageRecord = list.get(0);
        }
        String reportName = serverName+"_jacocoReport";
        String command = spliceCommand(serverName, serverDirectories,serverDirectoriesNew, reportName,"allReport",envId);
        log.info("全量报告生成命令----------------"+command);
        int exitCode = ExecCommandUtil.execCommand(command);
        String filePath = "";
        if (exitCode == 0){
            String filePathName = StringUtils.join(System.getProperty("user.dir"),"\\report\\allReport","\\",reportName);
            filePath = handFile(filePathName,filePath);
            tCoverageRecord.setAllReport(filePath);
            tCoverageRecord.setAllStatus(1);
            tCoverageRecord.setAllCreateTime(DateUtils.now());
            tCoverageRecordMapper.updateByPrimaryKeySelective(tCoverageRecord);
        }
        return filePath;
    }

    @Override
    public String getDiffCode(DiffMethodParams diffMethodParams,String serverName,Long envId) throws IOException, IllegalAccessException {
        VersionControlDto dto = OrikaMapperUtils.map(diffMethodParams, VersionControlDto.class);
        List<ClassInfoResult> diffCodeList = VersionControlHandlerFactory.processHandler(dto);
        List<CodeDiffResultVO> list = OrikaMapperUtils.mapList(diffCodeList, ClassInfoResult.class, CodeDiffResultVO.class);
        if (list == null){
            throw new IllegalArgumentException("没有差异代码，请检查");
        }
        String diffCodeFileUrl = exportCsv(Collections.singletonList(list));
        if (StringUtils.isNotEmpty(diffCodeFileUrl)){
            TCoverageCodeDiff codeDiffQuery = new TCoverageCodeDiff();
            codeDiffQuery.setEnvId(envId);
            codeDiffQuery.setServerName(serverName);
            List<TCoverageCodeDiff> coverageCodeDiffs = tCoverageCodeDiffMapper.findByAll(codeDiffQuery);
            if (coverageCodeDiffs.size()>0){
                coverageCodeDiffs.get(0).setServerName(serverName);
                coverageCodeDiffs.get(0).setCreateTime(DateUtils.now());
                coverageCodeDiffs.get(0).setGitUrl(diffMethodParams.getRepoUrl());
                coverageCodeDiffs.get(0).setBaseVersion(diffMethodParams.getBaseVersion());
                coverageCodeDiffs.get(0).setNowVersion(diffMethodParams.getNowVersion());
                tCoverageCodeDiffMapper.updateByPrimaryKeySelective(coverageCodeDiffs.get(0));
            }else{
                TCoverageCodeDiff codeDiff = new TCoverageCodeDiff();
                codeDiff.setEnvId(envId);
                codeDiff.setServerName(serverName);
                codeDiff.setCreateTime(DateUtils.now());
                codeDiff.setGitUrl(diffMethodParams.getRepoUrl());
                codeDiff.setBaseVersion(diffMethodParams.getBaseVersion());
                codeDiff.setNowVersion(diffMethodParams.getNowVersion());
                tCoverageCodeDiffMapper.insert(codeDiff);
            }
        }
        return diffCodeFileUrl;
    }

    @Override
    public String exportCsv(List<Object> list) throws IOException, IllegalAccessException {
        String fileName = ExportCsvUtil.exportCsv(list);
//        String fullPath = RabbitConfig.profile + fileName;
        File uploadPath = new File(fileName);
//        try {
//            String filePath = fastDfsTemplate.upload(uploadPath);
//            log.info("-----------上传成功-----------");
//            log.info("文件地址================================================"+filePath);
//            return fileName;
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
        return fileName;
    }

    @Override
    public PageInfo<TCoverageRecord> findByAllwithPage(int page, int pageSize, TCoverageRecord tCoverageRecord) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tCoverageRecordMapper.findByAll(tCoverageRecord));
    }

    @Override
    public TCoverageCodeDiff getServerCodeDiff(String serverName,Long envId) {
        TCoverageCodeDiff tCoverageCodeDiff = new TCoverageCodeDiff();
        tCoverageCodeDiff.setServerName(serverName);
        tCoverageCodeDiff.setEnvId(envId);
        List<TCoverageCodeDiff> list = tCoverageCodeDiffMapper.findByAll(tCoverageCodeDiff);
        if (list.size() > 0){
            return list.get(0);
        }
        return null;
    }

    @Override
    public String report1(JacocoReportForm form, Map<String,Object> instanceMap, List<String> serverDirectories,List<String> serverDirectoriesNew,Long envId) {
        //2.调用exec命令生成 exec文件:先判断文件是否已存在，是则直接用，否则生成
        //生成exec文件
        dump(form.getServerName(),instanceMap,envId);
        //生成增量覆盖率文件
        return execReport(form.getServerName(),serverDirectories,serverDirectoriesNew,envId);
    }

    @Override
    public void save(String serverName,Long envId) {
        TCoverageRecord tCoverageRecord = new TCoverageRecord();
        tCoverageRecord.setServerName(serverName);
        tCoverageRecord.setEnvId(envId);
        List<TCoverageRecord> list = tCoverageRecordMapper.findByAll(tCoverageRecord);
        if (list.size() > 0){
            throw new IllegalArgumentException("该服务已存在");
        }
        tCoverageRecord.setCreateBy(UserUtil.getLoginUser().getUsername());
        tCoverageRecordMapper.insertSelective(tCoverageRecord);
    }

    @Override
    public void del(Long id) {
        TCoverageRecord tCoverageRecord = tCoverageRecordMapper.selectByPrimaryKey(id);
        TCoverageCodeDiff tCoverageCodeDiff = new TCoverageCodeDiff();
        tCoverageCodeDiff.setServerName(tCoverageRecord.getServerName());
        List<TCoverageCodeDiff> list = tCoverageCodeDiffMapper.findByAll(tCoverageCodeDiff);
        if (list.size() > 0){
            //删除差异代码生成记录
            tCoverageCodeDiffMapper.deleteByPrimaryKey(list.get(0).getId());
        }
        //删除报告记录
        tCoverageRecordMapper.deleteByPrimaryKey(id);

    }

    /**
     * 从nacos获取服务器名称
     **/
    public ServerFolderAndIpDto getServerResourceFolder(String serverName,Long envId){
        String groupName = "";
        String jenkinsName = "";
        //获取ip
        if (envId == 1) {
            jenkinsName = "test";
            groupName = "ioscar-test";
        } else if (envId == 2) {
            jenkinsName = "uat";
            groupName = "ioscar-uat";
        }else if(envId == 9){
            jenkinsName = "ant";
            groupName = "ioscar-ant";
        }
        String nacosUrl= StringUtils.join("http://nacos.icbf.plus:8848/nacos/v1/ns/catalog/instances?pageSize=10" +
                "&pageNo=1&serviceName=",serverName,"&groupName="+groupName+"&namespaceId="+groupName+"&" +
                "clusterName=DEFAULT&username=nacos&password=nacos123456.");
        String nacosResp =  HttpUtils.getRequest(nacosUrl);
        List<SysAction> list =  sysActionService.findByKey(serverName);
        if (list.size() == 0){
            throw new IllegalArgumentException("该服务未配置，请联系管理人员");
        }
        List<SysActionValue> actionValues = sysActionValueService.findByActionId(list.get(0).getId());
        List<String> folderNames = FileUtils.getDirectory("C:\\gitwork\\jenkins-server\\"+jenkinsName+"-"+actionValues.get(0).getKey());
        ServerFolderAndIpDto dto = new ServerFolderAndIpDto();
        dto.setServerDirectories(folderNames);
        dto.setNacosResp(JSONArray.parseArray(JSONObject.parseObject(nacosResp).get("list").toString()));
        List<String> folderNamesNew = FileUtils.getDirectory("C:\\gitwork\\jenkins-server-new\\"+jenkinsName+"-"+actionValues.get(0).getKey());
        dto.setServerDirectoriesNew(folderNamesNew);
        return dto;
    }

    private String spliceCommand(String serverName,List<String> serverDirectories,List<String> serverDirectoriesNew,String reportName,String reportDir,Long envId){
        String classFiles = "";
        String sourceFiles = "";
        //循环文件夹，将所有源码文件拼接到命令中
        if (serverDirectories.size() > 0 && serverDirectoriesNew.size() == 0){
            for (String serverDirectory : serverDirectories) {
                if (FileUtils.getDirectory(StringUtils.join(serverDirectory,"\\target\\classes")).size() > 0){
                    classFiles = StringUtils.join(classFiles,StringUtils.join(" --classfiles ",serverDirectory,"\\target\\classes "));
                }
                if (FileUtils.getDirectory(StringUtils.join(serverDirectory,"\\src\\main\\java")).size() > 0){
                    sourceFiles = StringUtils.join(sourceFiles,StringUtils.join(" --sourcefiles ",serverDirectory,"\\src\\main\\java "));
                }
            }
        }else if (serverDirectories.size() == 0 && serverDirectoriesNew.size() > 0){
            for (String serverDirectory : serverDirectoriesNew) {
                if (FileUtils.getDirectory(StringUtils.join(serverDirectory,"\\target\\classes")).size() > 0){
                    classFiles = StringUtils.join(classFiles,StringUtils.join(" --classfiles ",serverDirectory,"\\target\\classes "));
                }
                if (FileUtils.getDirectory(StringUtils.join(serverDirectory,"\\src\\main\\java")).size() > 0){
                    sourceFiles = StringUtils.join(sourceFiles,StringUtils.join(" --sourcefiles ",serverDirectory,"\\src\\main\\java "));
                }
            }
        }else if (serverDirectories.size() > 0 && serverDirectoriesNew.size() > 0){
            throw new IllegalArgumentException("请排查是否有多个文件源，需手动删除");
        }else{
            throw new IllegalArgumentException("请重新启动项目");
        }
        String reportPath =  StringUtils.join(System.getProperty("user.dir"),"\\report\\",reportDir+"\\",reportName);
        String jacocoExecFolder = StringUtils.join(System.getProperty("user.dir"),"\\report\\exec\\",serverName,
                "\\",envId,"\\",DateUtils.getDate());
        List<String> folderNames = FileUtils.getFiles(jacocoExecFolder);
        String jacocoExecPathAll = "";
        if (folderNames.size() > 0){
            for (String s:folderNames){
                jacocoExecPathAll = StringUtils.join(jacocoExecPathAll," "+s);
            }
        }
        String command = StringUtils.join("java -jar ","org.jacoco.cli-0.8.7-SNAPSHOT-nodeps.jar", " report ",
                jacocoExecPathAll, classFiles,sourceFiles, "--encoding utf8 --html ",
                reportPath);
        return command;
    }

}
