package com.rabbit.dao;

import com.rabbit.dto.UiTestcaseStepDto;
import com.rabbit.model.TUiTestcaseStep;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface TUiTestcaseStepMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TUiTestcaseStep record);

    int insertSelective(TUiTestcaseStep record);

    TUiTestcaseStep selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiTestcaseStep record);

    int updateByPrimaryKey(TUiTestcaseStep record);

    List<TUiTestcaseStep> findByTestcaseId(@Param("testcaseId") Long testcaseId);

    int deleteByTestcaseId(@Param("testcaseId") Long testcaseId);

    @Select("SELECT t1.by_type,t1.by_value,t.* FROM t_ui_testcase_step t LEFT JOIN t_ui_page_element t1 ON t.element_id = t1.id WHERE  t.testcase_id = #{testcaseId} order by t.sort")
    List<UiTestcaseStepDto> findDtoByTestcaseId(@Param("testcaseId") Long testcaseId);

    int insertList(@Param("list") List<TUiTestcaseStep> list);

    List<TUiTestcaseStep> findByActionTypeAndElementId(@Param("actionType")String actionType, @Param("elementId")Long elementId);


    List<TUiTestcaseStep> findStepByGroupPageIds(@Param("pageIds") List<Long> pageIds, @Param("createBy") String createBy);
}