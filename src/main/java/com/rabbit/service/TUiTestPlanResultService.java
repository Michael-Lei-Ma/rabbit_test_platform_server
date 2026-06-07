package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.model.TUiTestPlanResult;

public interface TUiTestPlanResultService {


    int deleteByPrimaryKey(Long id);

    int insert(TUiTestPlanResult record);

    int insertSelective(TUiTestPlanResult record);

    TUiTestPlanResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestPlanResult record);

    int updateByPrimaryKey(TUiTestPlanResult record);

    PageInfo<TUiTestPlanResult> findByAllwithPage(int page, int pageSize, TUiTestPlanResult tUiTestPlanResult);

}

