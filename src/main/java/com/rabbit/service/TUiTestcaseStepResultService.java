package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.model.TUiTestcaseStepResult;

public interface TUiTestcaseStepResultService {


    int deleteByPrimaryKey(Long id);

    int insert(TUiTestcaseStepResult record);

    int insertSelective(TUiTestcaseStepResult record);

    TUiTestcaseStepResult selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestcaseStepResult record);

    int updateByPrimaryKey(TUiTestcaseStepResult record);

    PageInfo<TUiTestcaseStepResult> findByAllwithPage(int page, int pageSize, TUiTestcaseStepResult tUiTestcaseStepResult);

    String getReportHtml(Long logId,String language);
}
