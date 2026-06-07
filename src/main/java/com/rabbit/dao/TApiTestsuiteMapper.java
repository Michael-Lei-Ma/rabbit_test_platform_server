package com.rabbit.dao;

import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

import com.rabbit.model.TApiTestsuite;

public interface TApiTestsuiteMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApiTestsuite record);

    int insertSelective(TApiTestsuite record);

    TApiTestsuite selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestsuite record);

    int updateByPrimaryKey(TApiTestsuite record);

    List<TApiTestsuite> findByAll(TApiTestsuite tApiTestsuite);

    List<TApiTestsuite> findByProjectId(@Param("projectId") Long projectId, @Param("createBy")String createBy);

    List<TApiTestsuite> selectByNameAndProjectId(@Param("name") String name, @Param("projectId") Long projectId);

    List<TApiTestsuite> selectByNameAndProjectIdAndIdNot(@Param("name") String name, @Param("projectId") Long projectId, @Param("notId") Long notId);


    List<TApiTestsuite> selectBetweenTimeApiSuites(Map<String, Object> map);

}