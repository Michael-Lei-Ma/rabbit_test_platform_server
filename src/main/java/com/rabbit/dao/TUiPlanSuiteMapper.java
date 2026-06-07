package com.rabbit.dao;

import org.apache.ibatis.annotations.Param;

import java.util.List;

import com.rabbit.model.TUiPlanSuite;

public interface TUiPlanSuiteMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiPlanSuite record);

    int insertSelective(TUiPlanSuite record);

    TUiPlanSuite selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiPlanSuite record);

    int updateByPrimaryKey(TUiPlanSuite record);

    List<TUiPlanSuite> findByJobId(@Param("jobId") Long jobId);

    int deleteByJobId(@Param("jobId") Long jobId);

    Long countByJobId(@Param("jobId") Long jobId);
}