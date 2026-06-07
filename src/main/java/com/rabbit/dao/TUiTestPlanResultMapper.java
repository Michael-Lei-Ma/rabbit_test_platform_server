package com.rabbit.dao;
import java.util.List;

import com.rabbit.model.TUiTestPlanResult;

public interface TUiTestPlanResultMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiTestPlanResult record);

    int insertSelective(TUiTestPlanResult record);

    TUiTestPlanResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestPlanResult record);

    int updateByPrimaryKey(TUiTestPlanResult record);

    List<TUiTestPlanResult> findByAll(TUiTestPlanResult tUiTestPlanResult);

}