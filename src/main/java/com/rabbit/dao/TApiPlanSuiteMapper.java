package com.rabbit.dao;

import com.rabbit.dto.TApiPlanSuiteDto;
import com.rabbit.model.TApiPlanSuite;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface TApiPlanSuiteMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TApiPlanSuite record);

    int insertSelective(TApiPlanSuite record);

    TApiPlanSuite selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiPlanSuite record);

    int updateByPrimaryKey(TApiPlanSuite record);

    int deleteByJobId(@Param("jobId") Long jobId);

    List<TApiPlanSuite> findByJobId(@Param("jobId") Long jobId);

    int deleteBySuiteId(@Param("suiteId")Long suiteId);

    @Select("SELECT tf.name AS suite_name ,ta.* FROM t_api_plan_suite ta INNER JOIN t_api_testsuite tf ON ta.suite_id = tf.id AND ta.job_id = #{jobId}")
    List<TApiPlanSuiteDto> findDtoByJobId(Long jobId);

    Long countByJobId(@Param("jobId")Long jobId);

}