package com.rabbit.dao;
import java.util.List;
import java.util.Map;

import com.rabbit.model.TUiTestsuite;
import org.apache.ibatis.annotations.Param;

import com.rabbit.model.TUiSuiteCase;

public interface TUiSuiteCaseMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiSuiteCase record);

    int insertSelective(TUiSuiteCase record);

    TUiSuiteCase selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiSuiteCase record);

    int updateByPrimaryKey(TUiSuiteCase record);

    Integer findMaxSortBySuiteId(@Param("suiteId")Long suiteId);

    int deleteByCaseId(@Param("caseId")Long caseId);

    int deleteBySuiteId(@Param("suiteId")Long suiteId);

    Long countBySuiteId(@Param("suiteId")Long suiteId);

    List<TUiSuiteCase> findByCaseId(@Param("caseId")Long caseId);


    List<TUiTestsuite> selectSuitUiBySuitGroupCaseId(Map<String, Object> map);


}