package com.rabbit.dao;

import com.rabbit.model.TApiTestcaseStep;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface TApiTestcaseStepMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApiTestcaseStep record);

    int insertSelective(TApiTestcaseStep record);

    TApiTestcaseStep selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestcaseStep record);

    int updateByPrimaryKey(TApiTestcaseStep record);

    List<TApiTestcaseStep> findByTestcaseId(@Param("testcaseId") Long testcaseId);

    Integer findMaxSortByTestcaseId(@Param("testcaseId") Long testcaseId);

    int deleteByTestcaseId(@Param("testcaseId") Long testcaseId);

    List<TApiTestcaseStep> findByTypeAndSourceId(@Param("type") Integer type, @Param("sourceId") Long sourceId);


    List<TApiTestcaseStep> selectStepGroupTapiId(Map<String,Object> map);
}