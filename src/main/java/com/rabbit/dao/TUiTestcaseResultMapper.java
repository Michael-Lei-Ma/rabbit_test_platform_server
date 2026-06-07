package com.rabbit.dao;

import com.rabbit.dto.TestcaseUiTestcaseResultDto;
import org.apache.ibatis.annotations.Param;

import com.rabbit.model.TUiTestcaseResult;

import java.util.List;

public interface TUiTestcaseResultMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiTestcaseResult record);

    int insertSelective(TUiTestcaseResult record);

    TUiTestcaseResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestcaseResult record);

    int updateByPrimaryKey(TUiTestcaseResult record);

    List<TUiTestcaseResult> findByAll(TUiTestcaseResult tUiTestcaseResult);

    int deleteByPlanLogId(@Param("planLogId") Long planLogId);

    Long countBySuiteLogIdAndStatus(@Param("suiteLogId") Long suiteLogId, @Param("status") Integer status);

    List<TestcaseUiTestcaseResultDto> findDtoByPlanLogId(@Param("planLogId") Long planLogId);

}