package com.rabbit.dao;

import com.rabbit.model.TApiTestcaseResult;import org.apache.ibatis.annotations.Param;import java.util.List;

public interface TApiTestcaseResultMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApiTestcaseResult record);

    int insertSelective(TApiTestcaseResult record);

    TApiTestcaseResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestcaseResult record);

    int updateByPrimaryKey(TApiTestcaseResult record);

    int deleteByPlanLogId(@Param("planLogId") Long planLogId);

    List<TApiTestcaseResult> findByAll(TApiTestcaseResult tApiTestcaseResult);

    List<TApiTestcaseResult> findBySuiteResultId(@Param("suiteResultId")Long suiteResultId);


}