package com.rabbit.dao;

import java.util.List;
import java.util.Date;

import com.rabbit.dto.TApiTestsuiteResultDto;
import com.rabbit.dto.board.SuiteRunExplainDto;
import com.rabbit.model.TApiTestsuiteResult;
import org.apache.ibatis.annotations.Param;

 public interface TApiTestsuiteResultMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApiTestsuiteResult record);

    int insertSelective(TApiTestsuiteResult record);

    TApiTestsuiteResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestsuiteResult record);

    int updateByPrimaryKey(TApiTestsuiteResult record);

    int deleteByPlanLogId(@Param("planLogId") Long planLogId);

    List<TApiTestsuiteResult> findByAll(TApiTestsuiteResult tapiTestsuiteResult);

    List<TApiTestsuiteResultDto> findDtoByAll(TApiTestsuiteResult tapiTestsuiteResult);

    TApiTestsuiteResult findByPlanIdCount(@Param("planId") Long planLogId);

    List<SuiteRunExplainDto> selectBetweenTimeResult(@Param("startOfDay") Date startOfDay,@Param("projectId") Long projectId);
}