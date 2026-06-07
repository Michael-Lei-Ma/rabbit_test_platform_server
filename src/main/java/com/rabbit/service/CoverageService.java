package com.rabbit.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.ServerFolderAndIpDto;
import com.rabbit.dto.TCoverageDto;
import com.rabbit.dto.api.TApiPageDto;
import com.rabbit.dto.coverage.ClassInfoResult;
import com.rabbit.dto.coverage.CodeDiffResultVO;
import com.rabbit.dto.coverage.DiffMethodParams;
import com.rabbit.dto.coverage.JacocoReportForm;
import com.rabbit.model.TCoverageCodeDiff;
import com.rabbit.model.TCoverageRecord;
import org.springframework.cloud.client.ServiceInstance;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface CoverageService {
    /**
     * 生成exec文件
     * @param serverName
     * @param instanceMap
     * @return
     */
    String dump(String serverName, Map<String,Object> instanceMap,Long envId);

    /**
     * 生成增量覆盖率报告
     * @param serverName
     * @param diffCodeFileUrl
     * @return
     */
    String exeChangeReport(String serverName,String diffCodeFileUrl,List<String> serverDirectories,List<String> serverDirectoriesNew,Long envId);


    /**
     * 生成增量覆盖率报告
     * @param diffMethodParams
     * @param serverName
     * @param instanceMap
     * @return
     */
    String changeReport1(DiffMethodParams diffMethodParams,String serverName,Map<String,Object> instanceMap,
                         List<String> serverDirectories,List<String> serverDirectoriesNew,Long envId) throws IOException, IllegalAccessException;

    /**
     * 通过服务名称获取服务注册信息
     * @param serverName
     * @return
     */
    List<ServiceInstance> getAllInstance(String serverName);

    /**
     * 全量覆盖率报告
     * @param serverName
     * @return
     */
    String execReport(String serverName, List<String> serverDirectories,List<String> serverDirectoriesNew,Long envId);


    /**
     *获取差异代码
     * @param diffMethodParams
     * @return
     */
    String getDiffCode(DiffMethodParams diffMethodParams,String serverName,Long envId) throws IOException, IllegalAccessException;

    /**
     *
     */
    String exportCsv(List<Object> list) throws IOException, IllegalAccessException;

    PageInfo<TCoverageRecord> findByAllwithPage(int page, int pageSize, TCoverageRecord tCoverageRecord);

    TCoverageCodeDiff  getServerCodeDiff(String serverName,Long envId);

    String report1(JacocoReportForm form, Map<String,Object> instanceMap,List<String> serverDirectories,List<String> serverDirectoriesNew,Long envId);

    void save(String serverName,Long envId);

    void del(Long id);

    ServerFolderAndIpDto getServerResourceFolder(String serverName,Long envId);
}
