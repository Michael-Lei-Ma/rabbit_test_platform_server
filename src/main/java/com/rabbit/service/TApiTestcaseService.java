package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.TApiTestcaseResultDto;
import com.rabbit.dto.ApiTestcaseDto;
import com.rabbit.model.TApiTestcase;
import com.rabbit.model.TApiTestsuite;

import java.util.Date;
import java.util.List;

public interface TApiTestcaseService {

    int deleteByPrimaryKey(Long id);

    int copyByPrimaryKey(Long id);

    int insert(TApiTestcase record);

    int insertSelective(TApiTestcase record);

    TApiTestcase selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestcase record);

    int updateByPrimaryKey(TApiTestcase record);

    PageInfo<TApiTestcase> findByAllwithPage(int page, int pageSize, TApiTestcase tApiTestcase);

    List<TApiTestcase> findByCaseTypeAndProjectId(Integer caseType, Long projectId, String username);

    void add(ApiTestcaseDto testcaseApi);

    void edit(ApiTestcaseDto testcaseApi);

    ApiTestcaseDto selectDtoByPrimaryKey(Long id);

    ApiTestcaseDto selectDtoByIdAndCaseType(Long id, Integer caseType);

    TApiTestcaseResultDto excCase(ApiTestcaseDto testcaseApi);

    List<TApiTestcase> findBySuiteId(Long id);

    List<ApiTestcaseDto> selectDtoBySuiteId(Long id);

    List<TApiTestcase> selectBetweenTimeApiCases(Date startOfDay, Long projectId, String username);

    List<TApiTestsuite> selectSuitApiBySuitGroupCaseId(List<Long> apiSuitIds, List<Long> apiCaseIds);
}




