package com.rabbit.dao;

import com.rabbit.dto.board.SuiteRunExplainDto;
import com.rabbit.model.TUiTestsuiteResult;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface TUiTestsuiteResultMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiTestsuiteResult record);

    int insertSelective(TUiTestsuiteResult record);

    TUiTestsuiteResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestsuiteResult record);

    int updateByPrimaryKey(TUiTestsuiteResult record);

    TUiTestsuiteResult findByPlanIdCount(@Param("planId")Long planLogId);

    int deleteByPlanLogId(@Param("planLogId")Long planLogId);

    Long countByPlanLogIdAndStatus(@Param("planLogId")Long planLogId,@Param("status")Integer status);

    List<SuiteRunExplainDto> selectBetweenTimeResult(@Param("startOfDay") Date startOfDay,@Param("projectId") Long projectId);
}