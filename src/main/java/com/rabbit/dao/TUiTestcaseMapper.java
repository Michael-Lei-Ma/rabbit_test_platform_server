package com.rabbit.dao;

import com.rabbit.model.TUiTestcase;import org.apache.ibatis.annotations.Param;import java.util.List;
import java.util.Map;

public interface TUiTestcaseMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiTestcase record);

    int insertSelective(TUiTestcase record);

    TUiTestcase selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestcase record);

    int updateByPrimaryKey(TUiTestcase record);

    List<TUiTestcase> findByAll(TUiTestcase tUiTestcase);

    List<TUiTestcase> findByCaseTypeAndProjectId(@Param("caseType") Long caseType, @Param("projectId") Long projectId, @Param("createBy") String createBy);

    List<TUiTestcase> findByNameAndProjectId(@Param("name") String name, @Param("projectId") Long projectId);

    List<TUiTestcase> findByNameAndProjectIdAndIdNot(@Param("name") String name, @Param("projectId") Long projectId, @Param("notId") Long notId);

    List<TUiTestcase> findByProjectIdAndCaseTypeAndName(@Param("projectId")Long projectId, @Param("caseType")Long caseType, @Param("name")String name);

    List<TUiTestcase> selectBetweenTimeCases(Map<String, Object> map);
}