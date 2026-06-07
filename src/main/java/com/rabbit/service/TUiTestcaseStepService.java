package com.rabbit.service;

import com.rabbit.dto.UiTestcaseStepDto;
import com.rabbit.model.TUiTestcaseStep;

import java.util.List;

public interface TUiTestcaseStepService {


    int deleteByPrimaryKey(Long id);

    int insert(TUiTestcaseStep record);

    int insertSelective(TUiTestcaseStep record);

    TUiTestcaseStep selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestcaseStep record);

    int updateByPrimaryKey(TUiTestcaseStep record);

    String savaStep(List<TUiTestcaseStep> uiTestStepList);


    List<UiTestcaseStepDto> findDtoByTestcaseId(Long testcaseId);

    List<TUiTestcaseStep> findStepByGroupPageIds(List<Long> pageIds, String username);
}

