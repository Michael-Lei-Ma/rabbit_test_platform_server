package com.rabbit.service.Impl;

import com.google.common.collect.Maps;
import com.rabbit.dao.TStepApiDtoMapper;
import com.rabbit.dto.ApiTestcaseStepDto;
import com.rabbit.dto.api.ApiCopyStepForm;
import com.rabbit.model.TApi;
import com.rabbit.model.TApiTestcase;
import com.rabbit.service.TApiService;
import com.rabbit.service.TFileInfoService;
import com.rabbit.service.TApiTestcaseService;
import com.rabbit.utils.BeanUtils;
import com.rabbit.utils.DateUtils;
import com.rabbit.utils.UserUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.model.TApiTestcaseStep;
import com.rabbit.dao.TApiTestcaseStepMapper;
import com.rabbit.service.TApiTestcaseStepService;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class TApiTestcaseStepServiceImpl implements TApiTestcaseStepService {

    @Resource
    private TApiTestcaseStepMapper tApiTestcaseStepMapper;
    @Resource
    private TApiTestcaseService tApiTestcaseService;
    @Autowired
    private TStepApiDtoMapper tStepApiDtoMapper;
    @Autowired
    private TFileInfoService fileInfoService;
    @Resource
    private TApiService tApiService;

    @Override
    public int deleteByPrimaryKey(Long id) {
        fileInfoService.deleteBySourceTypeAndSourceId(4, id);
        return tApiTestcaseStepMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TApiTestcaseStep record) {
        return tApiTestcaseStepMapper.insert(record);
    }

    @Override
    public int insertSelective(TApiTestcaseStep record) {
        return tApiTestcaseStepMapper.insertSelective(record);
    }

    @Override
    public TApiTestcaseStep selectByPrimaryKey(Long id) {
        return tApiTestcaseStepMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TApiTestcaseStep record) {
        return tApiTestcaseStepMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TApiTestcaseStep record) {
        return tApiTestcaseStepMapper.updateByPrimaryKey(record);
    }

    @Override
    @Transactional
    public void insertApis(List<TApiTestcaseStep> stepApiList) {
        if (stepApiList.size() > 0) {
            TApiTestcaseStep stepApi1 = stepApiList.get(0);
            TApiTestcase testcaseApi = tApiTestcaseService.selectByPrimaryKey(stepApi1.getTestcaseId());
            if (testcaseApi == null) {
                throw new IllegalArgumentException("该用例已被删除");
            }
            Integer maxSortByTestcaseId = tApiTestcaseStepMapper.findMaxSortByTestcaseId(stepApi1.getTestcaseId());
            int maxSort = 0;
            if (maxSortByTestcaseId != null) {
                maxSort = maxSortByTestcaseId;
            }
            for (TApiTestcaseStep stepApi : stepApiList) {
                TApi tApi = tApiService.selectByPrimaryKey(stepApi.getSourceId());
                BeanUtils.copyBeanProp(stepApi,tApi);
                stepApi.setCreateBy(UserUtil.getLoginUser().getUsername());
                stepApi.setStatus(1);
                maxSort = maxSort + 1;
                stepApi.setType(1);
                stepApi.setSort(maxSort);
                insertSelective(stepApi);
            }
        }
    }

    @Override
    public List<ApiTestcaseStepDto> findDtoByTestcaseId(Long testcaseId) {
        return tStepApiDtoMapper.findDtoByTestcaseId(testcaseId);
    }

    @Override
    public void saveSteps(List<ApiTestcaseStepDto> testSteps) {
        if (testSteps.size() > 0) {
            int sort = 1;
            for (ApiTestcaseStepDto stepApiDto : testSteps) {
                stepApiDto.setSort(sort);
                sort = sort + 1;
                saveSingleSteps(stepApiDto);
            }
        }
    }

    @Override
    public List<TApiTestcaseStep> findByTestcaseId(Long testcaseId) {
        return tApiTestcaseStepMapper.findByTestcaseId(testcaseId);
    }


    @Override
    public List<TApiTestcaseStep> selectStepGroupTapiId(List<Long> tapiIds, List<Long> apiCaseIds, String username) {
        Map<String,Object> map = Maps.newHashMap();
        map.put("tapiIds",tapiIds);
        map.put("apiCaseIds",apiCaseIds);
        map.put("createBy",username);
        return tApiTestcaseStepMapper.selectStepGroupTapiId(map);
    }

    @Override
    public void saveSingleSteps(ApiTestcaseStepDto stepApiDto) {
        if (stepApiDto.getId() == null) {
            stepApiDto.setUpdateBy(UserUtil.getLoginUser().getUsername());
            stepApiDto.setCreateBy(UserUtil.getLoginUser().getUsername());
            tApiTestcaseStepMapper.insertSelective(stepApiDto);
        } else {
            stepApiDto.setUpdateBy(UserUtil.getLoginUser().getUsername());
            tApiTestcaseStepMapper.updateByPrimaryKey(stepApiDto);
        }
    }

    @Override
    @Transactional
    public void copyStep(ApiCopyStepForm testStep) {
        List<TApiTestcaseStep> byTestcaseId = tApiTestcaseStepMapper.findByTestcaseId(testStep.getTestcaseId());
        List<ApiTestcaseStepDto> newSteps = new ArrayList<>();
        if (byTestcaseId != null) {
            for (TApiTestcaseStep stepApi : byTestcaseId) {
                ApiTestcaseStepDto stepApiDto = new ApiTestcaseStepDto();
                BeanUtils.copyBeanProp(stepApiDto, stepApi);
                newSteps.add(stepApiDto);
                if (testStep.getId().equals(stepApi.getId())) {
                    ApiTestcaseStepDto stepApiDto1 = new ApiTestcaseStepDto();
                    BeanUtils.copyBeanProp(stepApiDto1, stepApi);
                    stepApiDto1.setId(null);
                    newSteps.add(stepApiDto1);
                }
            }
        }
        saveSteps(newSteps);
    }
}












