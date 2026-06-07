package com.rabbit.service;

import com.rabbit.dto.TApiTestsuiteResultDto;
import com.rabbit.dto.api.QuerySuiteReportForm;
import com.rabbit.model.TApiTestsuiteResult;

import java.util.List;

public interface TApiTestsuiteResultService {

    int insert(TApiTestsuiteResult record);

    int insertSelective(TApiTestsuiteResult record);

    int updateByPrimaryKeySelective(TApiTestsuiteResult record);

    int updateByPrimaryKey(TApiTestsuiteResult record);

    int deleteByPrimaryKey(Long id);

    TApiTestsuiteResult selectByPrimaryKey(Long id);

    TApiTestsuiteResult findByPlanIdCount(Long planLogId);
    List<TApiTestsuiteResultDto> findDtoByAll(QuerySuiteReportForm tTestsuiteApiResult);
}


