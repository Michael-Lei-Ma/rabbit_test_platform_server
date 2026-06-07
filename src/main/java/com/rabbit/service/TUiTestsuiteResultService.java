package com.rabbit.service;

import com.rabbit.model.TUiTestsuiteResult;

public interface TUiTestsuiteResultService {


    int deleteByPrimaryKey(Long id);

    int insert(TUiTestsuiteResult record);

    int insertSelective(TUiTestsuiteResult record);

    Long insertSelectiveReturnKey(TUiTestsuiteResult record);

    TUiTestsuiteResult insertSelectiveReturnObj(TUiTestsuiteResult record);

    TUiTestsuiteResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestsuiteResult record);

    int updateByPrimaryKey(TUiTestsuiteResult record);

    TUiTestsuiteResult findByPlanIdCount(Long planLogId);

}
