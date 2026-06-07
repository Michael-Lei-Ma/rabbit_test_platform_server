package com.rabbit.dao;

import java.util.List;

import com.rabbit.model.TApiTestPlanResult;

public interface TApiTestPlanResultMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApiTestPlanResult record);

    int insertSelective(TApiTestPlanResult record);

    TApiTestPlanResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestPlanResult record);

    int updateByPrimaryKey(TApiTestPlanResult record);

    List<TApiTestPlanResult> findByAll(TApiTestPlanResult tApiTestPlanResult);


}