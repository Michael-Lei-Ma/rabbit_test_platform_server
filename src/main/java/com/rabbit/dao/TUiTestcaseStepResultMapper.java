package com.rabbit.dao;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.rabbit.model.TUiTestcaseStepResult;

public interface TUiTestcaseStepResultMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiTestcaseStepResult record);

    int insertSelective(TUiTestcaseStepResult record);

    TUiTestcaseStepResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestcaseStepResult record);

    int updateByPrimaryKey(TUiTestcaseStepResult record);

    int deleteByPlanJobId(@Param("planJobId")Long planJobId);

    List<TUiTestcaseStepResult> findByAll(TUiTestcaseStepResult tUiTestcaseStepResult);

    List<TUiTestcaseStepResult> findByPlanJobId(@Param("planJobId")Long planJobId);

    List<TUiTestcaseStepResult> findByCaseLogId(@Param("caseLogId")Integer caseLogId);
}