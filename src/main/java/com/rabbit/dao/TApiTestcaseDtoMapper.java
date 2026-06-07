package com.rabbit.dao;

import com.rabbit.dto.ApiTestcaseDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface TApiTestcaseDtoMapper {
    ApiTestcaseDto selectDtoByPrimaryKey(Long id);

    ApiTestcaseDto selectDtoByIdAndCaseType(@Param("id") Long id, @Param("caseType") Integer caseType);

    List<ApiTestcaseDto> selectDtoBySuiteId(Long id);
}