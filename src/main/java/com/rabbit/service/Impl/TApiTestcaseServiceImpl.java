package com.rabbit.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Maps;
import com.rabbit.dao.*;
import com.rabbit.dto.ApiTestcaseStepDto;
import com.rabbit.dto.TApiTestcaseResultDto;
import com.rabbit.dto.ApiTestcaseDto;
import com.rabbit.model.*;
import com.rabbit.model.po.CaseVar;
import com.rabbit.service.*;
import com.rabbit.utils.DateUtils;
import com.rabbit.utils.UserUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
@Slf4j
@Service
public class TApiTestcaseServiceImpl implements TApiTestcaseService {

    @Resource
    private TApiTestcaseMapper tApiTestcaseMapper;
    @Autowired
    private TApiTestcaseDtoMapper tApiTestcaseDtoMapper;

    @Resource
    private TApiTestcaseStepService stepApiService;
    @Autowired
    private TFileInfoService fileInfoService;

    @Resource
    private TApiTestcaseStepMapper stepApiMapper;

    @Resource
    private TApiService apiService;

    @Resource
    private GlobalParamService globalParamService;

    @Resource
    private TApiSuiteCaseMapper tApiSuiteCaseMapper;

    @Resource
    private TEnvService tEnvService;

    @Override
    @Transactional
    public int deleteByPrimaryKey(Long id) {
        fileInfoService.deleteBySourceTypeAndSourceId(3, id);
        List<TApiTestcaseStep> byTestcaseId = stepApiService.findByTestcaseId(id);
        if (byTestcaseId.size() > 0) {
            for (TApiTestcaseStep stepApi : byTestcaseId) {
                fileInfoService.deleteBySourceTypeAndSourceId(4, stepApi.getId());
            }
        }
        stepApiMapper.deleteByTestcaseId(id);
        return tApiTestcaseMapper.deleteByPrimaryKey(id);
    }
    @Override
    public int copyByPrimaryKey(Long id) {
        TApiTestcase tApiTestcase = tApiTestcaseMapper.selectByPrimaryKey(id);
        tApiTestcase.setName(StringUtils.join(tApiTestcase.getName(),"_temp"));
        tApiTestcase.setCreateTime(DateUtils.now());
        tApiTestcase.setUpdateTime(DateUtils.now());
        tApiTestcase.setCreateBy(UserUtil.getLoginUser().getUsername());
        tApiTestcase.setUpdateBy(UserUtil.getLoginUser().getUsername());
        int i = tApiTestcaseMapper.insertSelective(tApiTestcase);

        List<TApiTestcaseStep> byTestcaseId = stepApiService.findByTestcaseId(id);
        if (byTestcaseId.size() > 0) {
            for (TApiTestcaseStep stepApi : byTestcaseId) {
                stepApi.setTestcaseId(tApiTestcase.getId());
                stepApiMapper.insert(stepApi);
            }
        }
        return i;
    }

    @Override
    public int insert(TApiTestcase record) {
        return tApiTestcaseMapper.insert(record);
    }

    @Override
    public int insertSelective(TApiTestcase record) {
        return tApiTestcaseMapper.insertSelective(record);
    }

    @Override
    public TApiTestcase selectByPrimaryKey(Long id) {
        return tApiTestcaseMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TApiTestcase record) {
        return tApiTestcaseMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TApiTestcase record) {
        return tApiTestcaseMapper.updateByPrimaryKey(record);
    }

    @Override
    public PageInfo<TApiTestcase> findByAllwithPage(int page, int pageSize, TApiTestcase tApiTestcase) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tApiTestcaseMapper.findByAll(tApiTestcase));
    }

    @Override
    public List<TApiTestcase> findByCaseTypeAndProjectId(Integer caseType, Long projectId, String username) {
        return tApiTestcaseMapper.findByCaseTypeAndProjectId(caseType, projectId,username);
    }

    @Override
    @Transactional
    public void add(ApiTestcaseDto testcaseApi) {
        List<TApiTestcase> byProjectIdAndName = tApiTestcaseMapper.findByProjectIdAndName(testcaseApi.getProjectId(), testcaseApi.getName());
        if (byProjectIdAndName.size() > 0) {
            throw new IllegalArgumentException("用例【" + testcaseApi.getName() + "】已存在");
        }
        testcaseApi.setCreateBy(UserUtil.getLoginUser().getUsername());
        tApiTestcaseMapper.insertSelective(testcaseApi);
        if (!CollectionUtils.isEmpty(testcaseApi.getTestSteps())){
            List<ApiTestcaseStepDto> testSteps = testcaseApi.getTestSteps();
            for (ApiTestcaseStepDto stepApiDto : testSteps) {
                stepApiDto.setId(null);
                stepApiDto.setTestcaseId(testcaseApi.getId());
            }
            stepApiService.saveSteps(testSteps);
        }
    }

    @Override
    @Transactional
    public void edit(ApiTestcaseDto testcaseApi) {
        List<TApiTestcase> byProjectIdAndName = tApiTestcaseMapper.findByProjectIdAndNameAndIdNot(testcaseApi.getProjectId(), testcaseApi.getName(), testcaseApi.getId());
        if (byProjectIdAndName.size() > 0) {
            throw new IllegalArgumentException("用例【" + testcaseApi.getName() + "】已存在");
        }
        testcaseApi.setUpdateBy(UserUtil.getLoginUser().getUsername());
        tApiTestcaseMapper.updateByPrimaryKey(testcaseApi);
        List<ApiTestcaseStepDto> testSteps = testcaseApi.getTestSteps();
        testSteps.forEach(o->{
            if (testcaseApi.getEnvId() == -1){
                o.setDomain("http://localhost");
            }else {
                TEnvDto dto = new TEnvDto();
                dto.setProjectId(testcaseApi.getProjectId());
                dto.setId(testcaseApi.getEnvId());
//                TEnvDto tEnvDto = tEnvService.selectByPrimaryKeyAndProject(dto);
//                if (StringUtils.isEmpty(tEnvDto.getDomain())){
//                    throw new IllegalArgumentException("该环境暂时没有可使用域名，请到环境配置中配置");
//                }
                if (StringUtils.isEmpty(o.getDomain())){
                    o.setDomain(o.getApi().getDomain());
                }
            }
        });
        stepApiService.saveSteps(testSteps);
    }

    @Override
    public ApiTestcaseDto selectDtoByPrimaryKey(Long id) {
        return tApiTestcaseDtoMapper.selectDtoByPrimaryKey(id);
    }

    @Override
    public ApiTestcaseDto selectDtoByIdAndCaseType(Long id, Integer caseType) {
        return tApiTestcaseDtoMapper.selectDtoByIdAndCaseType(id, caseType);
    }

    @Override
    public TApiTestcaseResultDto excCase(ApiTestcaseDto testcaseApi){
        Map<String, Object> gVars = globalParamService.findByProjectIdAndTypeAndEnvId(testcaseApi.getProjectId(), 2, testcaseApi.getEnvId());
        Map<String, Object> caseVars = new ConcurrentHashMap<>();
        TApiTestcaseResultDto tApiCaseResult = new TApiTestcaseResultDto();
        tApiCaseResult.setCreateTime(DateUtils.now());
        tApiCaseResult.setCaseId(testcaseApi.getId());
        tApiCaseResult.setCaseName(testcaseApi.getName());
        tApiCaseResult.setStatus(0);
        List<CaseVar> caseVarList = testcaseApi.getCaseVars();
        if (!CollectionUtils.isEmpty(caseVarList)) {
            for (CaseVar caseVar : caseVarList) {
                caseVars.put(caseVar.getName(), caseVar.getValue());
            }
        }
        List<ApiTestcaseStepDto> testSteps = testcaseApi.getTestSteps();
        List<TApiResult> stepResults = new ArrayList();
        int success = 0;
        int failed = 0;
        int skipped = 0;
        if (testSteps == null) {
            return tApiCaseResult;
        }
        for (ApiTestcaseStepDto stepApiDto : testSteps) {
            if (stepApiDto.getStatus() == 0) {
                continue;
            }
            TApi tApi = stepApiDto.getApi();
            if (tApi == null){
                continue;
            }
            tApi.setEnvId(testcaseApi.getEnvId());
            if(StringUtils.isEmpty(stepApiDto.getDomain())){
                tApi.setDomain("http://localhost");
            }else{
                tApi.setDomain(stepApiDto.getDomain());
            }
            tApi.setReqHeader(stepApiDto.getReqHeader());
            tApi.setBeforeExcs(stepApiDto.getBeforeExcs());
            tApi.setReqAssert(stepApiDto.getReqAssert());
            tApi.setReqExtract(stepApiDto.getReqExtract());
            tApi.setReqBodyType(stepApiDto.getReqBodyType());
            tApi.setReqBodyJson(stepApiDto.getReqBodyJson());
            tApi.setReqBodyData(stepApiDto.getReqBodyData());
            TApiResult tApiResult = null;
            try {
                tApiResult = apiService.excApi(tApi, gVars, caseVars, stepApiDto.getApiParams());
                if (tApiResult.getResultType().equals(1)) {
                    success = success + 1;
                } else {
                    failed = failed + 1;
                    tApiCaseResult.setStatus(1);
                }
            }catch(Exception e){
                failed = failed + 1;
                tApiCaseResult.setStatus(1);
            }
            tApiResult.setStepId(stepApiDto.getId());
            tApiResult.setStepName(stepApiDto.getName());
            stepResults.add(tApiResult);
        }
        tApiCaseResult.setTotal(testSteps.size());
        tApiCaseResult.setSuccess(success);
        tApiCaseResult.setFailed(failed);
        tApiCaseResult.setSkipped(skipped);
        tApiCaseResult.setSteps(stepResults);
        tApiCaseResult.setEndTime(DateUtils.now());
        tApiCaseResult.setRspTime(tApiCaseResult.getEndTime().getTime()-tApiCaseResult.getCreateTime().getTime());
        return tApiCaseResult;
    }

    @Override
    public List<TApiTestcase> findBySuiteId(Long id) {
        return tApiTestcaseMapper.findBySuiteId(id);
    }

    @Override
    public List<ApiTestcaseDto> selectDtoBySuiteId(Long id) {
        return tApiTestcaseDtoMapper.selectDtoBySuiteId(id);
    }

    @Override
    public List<TApiTestcase> selectBetweenTimeApiCases(Date startOfDay, Long projectId, String username) {
        Map<String,Object> map = Maps.newHashMap();
        map.put("startOfDay",startOfDay);
        map.put("projectId",projectId);
        map.put("createBy",username);
        return tApiTestcaseMapper.selectBetweenTimeApiCases(map);
    }

    @Override
    public List<TApiTestsuite> selectSuitApiBySuitGroupCaseId(List<Long> apiSuitIds, List<Long> apiCaseIds) {
        Map<String,Object> map = Maps.newHashMap();
        map.put("apiSuitIds",apiSuitIds);
        map.put("apiCaseIds",apiCaseIds);
        return tApiSuiteCaseMapper.selectSuitApiBySuitGroupCaseId(map);
    }
}




