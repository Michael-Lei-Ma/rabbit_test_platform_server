package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.UiTestsuiteDto;
import com.rabbit.dto.board.SuiteRunExplainDto;
import com.rabbit.dto.ui.AddCaseToSuitesFormSuiteCase;
import com.rabbit.model.TUiTestsuite;

import java.util.Date;
import java.util.List;

public interface TUiTestsuiteService {


    int deleteByPrimaryKey(Long id);

    int insert(TUiTestsuite record);

    int insertSelective(TUiTestsuite record);

    TUiTestsuite selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestsuite record);

    int updateByPrimaryKey(TUiTestsuite record);

    PageInfo<TUiTestsuite> findByAllwithPage(int page, int pageSize, TUiTestsuite tUiTestsuite);

    List<TUiTestsuite> selectByNameAndProjectId(String name, Long projectId);

    List<TUiTestsuite> selectByNameAndProjectIdAndIdNot(String name, Long projectId, Long notId);

    List<TUiTestsuite> findByProjectId(Long projectId, String username);

    void updateCaseSort(List<AddCaseToSuitesFormSuiteCase> suiteCaseUis);

    void addCaseToSuite(List<AddCaseToSuitesFormSuiteCase> suiteCaseUis);

    int deleteSuiteCaseById(Long id);

    void  addUiSuiteToPlan(List<UiTestsuiteDto> suiteList, Long jobId);

    List<UiTestsuiteDto> findDtoByJobId(Long jobId);

    List<TUiTestsuite> selectBetweenTimeSuites(Date startOfDay, Long projectId, String username);

    List<TUiTestsuite> selectSuitUiBySuitGroupCaseId(List<Long> suitIds, List<Long> caseIds);

    List<SuiteRunExplainDto> selectBetweenTimeResult(Date startDay,Long projectId);

    int delUiSuiteToPlan(Long id);
}

