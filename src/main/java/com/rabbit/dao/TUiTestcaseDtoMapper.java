package com.rabbit.dao;

import com.rabbit.dto.ui.UiTestcaseDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TUiTestcaseDtoMapper {
    UiTestcaseDto selectDtoByPrimaryKey(Long id);

    UiTestcaseDto selectByDtoByPrimaryKeyAndCaseType(@Param("id") Long id, @Param("caseType") Integer caseType);

    List<UiTestcaseDto> selectDtoBySuiteId(Long id);
}