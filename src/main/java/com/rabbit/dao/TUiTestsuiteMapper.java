package com.rabbit.dao;
import com.rabbit.dto.UiTestsuiteDto;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

import com.rabbit.model.TUiTestsuite;
import org.apache.ibatis.annotations.Select;

public interface TUiTestsuiteMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiTestsuite record);

    int insertSelective(TUiTestsuite record);

    TUiTestsuite selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestsuite record);

    int updateByPrimaryKey(TUiTestsuite record);

    List<TUiTestsuite> findByAll(TUiTestsuite tUiTestsuite);

    List<TUiTestsuite> selectByNameAndProjectId(@Param("name")String name, @Param("projectId")Long projectId);

    List<TUiTestsuite> selectByNameAndProjectIdAndIdNot(@Param("name")String name, @Param("projectId")Long projectId, @Param("notId")Long notId);

    List<TUiTestsuite> findByProjectId(@Param("projectId")Long projectId, @Param("createBy")String createBy);

    @Select("SELECT tf.* ,ta.*,tf.id AS suite_id,ta.id AS plan_suite_id FROM t_ui_plan_suite ta INNER JOIN  t_ui_testsuite tf ON ta.suite_id = tf.id AND ta.job_id = #{jobId}")
    List<UiTestsuiteDto> findDtoByJobId(Long jobId);

    List<TUiTestsuite> selectBetweenTimeSuites(Map<String, Object> map);
}