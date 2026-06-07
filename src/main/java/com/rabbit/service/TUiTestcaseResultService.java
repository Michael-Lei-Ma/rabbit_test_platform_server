package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.model.TUiTestcaseResult;

public interface TUiTestcaseResultService {


    int deleteByPrimaryKey(Long id);

    int insert(TUiTestcaseResult record);

    int insertSelective(TUiTestcaseResult record);

    Long insertSelectiveReturnKey(TUiTestcaseResult record);

    TUiTestcaseResult insertSelectiveReturnObj(TUiTestcaseResult record);

    TUiTestcaseResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestcaseResult record);

    int updateByPrimaryKey(TUiTestcaseResult record);

    PageInfo<TUiTestcaseResult> findByAllwithPage(int page, int pageSize, TUiTestcaseResult tUiTestcaseResult);

    Long countBySuiteLogIdAndStatus(Long suiteLogId, Integer status);

}

