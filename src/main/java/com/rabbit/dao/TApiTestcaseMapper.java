package com.rabbit.dao;


import com.rabbit.model.TApiTestcase;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface TApiTestcaseMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApiTestcase record);

    int insertSelective(TApiTestcase record);

    TApiTestcase selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestcase record);

    int updateByPrimaryKey(TApiTestcase record);

    List<TApiTestcase> findByAll(TApiTestcase tApiTestcase);

    List<TApiTestcase> findByCaseTypeAndProjectId(@Param("caseType") Integer caseType, @Param("projectId") Long projectId, @Param("createBy")String createBy);

    TApiTestcase selectByIdAndCaseType(@Param("id") Long id, @Param("caseType") Integer caseType);

    List<TApiTestcase> findByProjectIdAndName(@Param("projectId") Long projectId, @Param("name") String name);

    List<TApiTestcase> findByProjectIdAndNameAndIdNot(@Param("projectId") Long projectId, @Param("name") String name, @Param("notId") Long notId);

    @Select(value = "select t.* from t_api_testcase t ,t_api_suite_case ta where ta.case_id = t.id and ta.suite_id = #{id} order by ta.sort")
    List<TApiTestcase> findBySuiteId(Long id);

    List<TApiTestcase> selectBetweenTimeApiCases(Map<String, Object> map);

}