package com.rabbit.service;

import com.rabbit.dto.ApiTestcaseStepDto;
import com.rabbit.dto.api.ApiCopyStepForm;
import com.rabbit.model.TApiTestcaseStep;

import java.util.List;

public interface TApiTestcaseStepService {


    int deleteByPrimaryKey(Long id);
    int insert(TApiTestcaseStep record);

    int insertSelective(TApiTestcaseStep record);

    TApiTestcaseStep selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestcaseStep record);

    int updateByPrimaryKey(TApiTestcaseStep record);

    void insertApis(List<TApiTestcaseStep> stepApiList);

    List<ApiTestcaseStepDto> findDtoByTestcaseId(Long testcaseId);

    void saveSteps(List<ApiTestcaseStepDto> testSteps);

    void copyStep(ApiCopyStepForm testStep);

    List<TApiTestcaseStep> findByTestcaseId(Long testcaseId);

    List<TApiTestcaseStep> selectStepGroupTapiId(List<Long> tapiIds, List<Long> apiCaseIds, String username);

    void saveSingleSteps(ApiTestcaseStepDto stepApiDto);
}












