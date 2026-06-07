package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.ui.UiTestcaseDto;
import com.rabbit.dto.ui.UiTestcaseEditForm;
import com.rabbit.dto.ui.UiTestcaseSaveForm;
import com.rabbit.model.TUiTestcase;

import java.util.Date;
import java.util.List;

public interface TUiTestcaseService {


    int deleteByPrimaryKey(Long id);

    int insert(TUiTestcase record);

    int insertSelective(TUiTestcase record);

    TUiTestcase selectByPrimaryKey(Long id);

    UiTestcaseDto selectDtoByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestcase record);

    int updateByPrimaryKey(TUiTestcase record);

    PageInfo<TUiTestcase> findByAllwithPage(int page, int pageSize, TUiTestcase tUiTestcase);

    List<TUiTestcase> findByNameAndProjectId(String name, Long projectId);

    List<TUiTestcase> findByNameAndProjectIdAndIdNot(String name, Long projectId, Long notId);

    TUiTestcase add(UiTestcaseSaveForm testcaseUiNewDto);

    TUiTestcase edit(UiTestcaseEditForm testcaseUiNewDto);

    List<UiTestcaseDto> selectDtoBySuiteId(Long id);

    Long countBySuiteId(Long suiteId);

    UiTestcaseDto selectByDtoByPrimaryKeyAndCaseType(Long id, Integer caseType);

    List<TUiTestcase> findByCaseTypeAndProjectId(Long caseType, Long projectId, String username);

    TUiTestcase copyCaseById(Long id);

    TUiTestcase businesstoCase(Long id);

    List<TUiTestcase> selectBetweenTimeCases(Date startOfDay, Long projectId, String username);
}








