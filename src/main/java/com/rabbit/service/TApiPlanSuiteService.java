package com.rabbit.service;

import com.rabbit.dto.TApiPlanSuiteDto;
import com.rabbit.model.TApiPlanSuite;

import java.util.List;

public interface TApiPlanSuiteService {


    int deleteByPrimaryKey(Long id);

    int insert(TApiPlanSuite record);

    int insertSelective(TApiPlanSuite record);

    TApiPlanSuite selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiPlanSuite record);

    int updateByPrimaryKey(TApiPlanSuite record);

    int deleteByJobId(Long jobId);

    void addApiSuiteToPlan(List<TApiPlanSuiteDto> suiteList, Long jobId);

    int delApiSuiteToPlan(Long id);
}

