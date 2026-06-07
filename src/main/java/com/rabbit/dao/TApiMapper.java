package com.rabbit.dao;

import com.rabbit.model.TApi;import org.apache.ibatis.annotations.Param;import java.util.List;
import java.util.Map;

public interface TApiMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApi record);

    int insertSelective(TApi record);

    TApi selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApi record);

    int updateByPrimaryKey(TApi record);

    List<TApi> findByAll(Map<String,Object> tApi);

    List<TApi> findByProjectId(@Param("projectId") Long projectId,@Param("createBy") String createBy);

    List<TApi> findByNameAndProjectId(@Param("name") String name, @Param("projectId") Long projectId);

    List<TApi> findByNameAndProjectIdAndIdNot(@Param("name") String name, @Param("projectId") Long projectId, @Param("notId") Long notId);

    List<TApi> findByApiSuiteId(@Param("apiSuiteId") Long apiSuiteId);

    int deleteByApiSuiteId(@Param("apiSuiteId") Long apiSuiteId);

    List<TApi> findByOperationIdAndName(@Param("operationId") String operationId, @Param("name") String name, @Param("projectId") Long projectId);

    List<TApi> selectBetweenTimeApis(Map<String, Object> map);
}