package com.rabbit.dao;

import com.rabbit.dto.ApiTestcaseStepDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TStepApiDtoMapper {
    List<ApiTestcaseStepDto> findDtoByTestcaseId(@Param("testcaseId") Long testcaseId);
}