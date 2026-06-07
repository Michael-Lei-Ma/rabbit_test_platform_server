package com.rabbit.dao;
import com.rabbit.model.TApiTestsuite;
import org.apache.ibatis.annotations.Param;

import com.rabbit.model.TApiSuiteCase;

import java.util.List;
import java.util.Map;

public interface TApiSuiteCaseMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApiSuiteCase record);

    int insertSelective(TApiSuiteCase record);

    TApiSuiteCase selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiSuiteCase record);

    int updateByPrimaryKey(TApiSuiteCase record);

    Integer findMaxSortBySuiteId(@Param("suiteId")Long suiteId);

    int deleteBySuiteId(@Param("suiteId")Long suiteId);

    List<TApiTestsuite> selectSuitApiBySuitGroupCaseId(Map<String, Object> map);

    List<TApiSuiteCase> selectBySuiteId(@Param("suiteId")Long id);
}