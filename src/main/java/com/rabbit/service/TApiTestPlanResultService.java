package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.model.TApiTestPlanResult;

public interface TApiTestPlanResultService {



    int insert(TApiTestPlanResult record);

    int insertSelective(TApiTestPlanResult record);


    int updateByPrimaryKeySelective(TApiTestPlanResult record);

    int updateByPrimaryKey(TApiTestPlanResult record);

    int deleteByPrimaryKey(Long id);

    TApiTestPlanResult selectByPrimaryKey(Long id);

    PageInfo<TApiTestPlanResult> findByAllwithPage(int page, int pageSize, TApiTestPlanResult tApiTestPlanResult);
}


