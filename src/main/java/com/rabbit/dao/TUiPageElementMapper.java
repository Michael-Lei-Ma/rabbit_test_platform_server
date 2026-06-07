package com.rabbit.dao;

import com.rabbit.model.TUiPageElement;import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface TUiPageElementMapper {
    int deleteByPrimaryKey(Long id);

    int insertSelective(TUiPageElement record);

    TUiPageElement selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiPageElement record);

//    int updateByPrimaryKey(PageElement record);

    List<TUiPageElement> findByAll(TUiPageElement TUiPageElement);

    List<TUiPageElement> findByPageIdAndElementName(@Param("pageId") Long pageId, @Param("elementName") String elementName);

    List<TUiPageElement> findByPageIdAndElementNameAndIdNot(@Param("pageId") Long pageId, @Param("elementName") String elementName, @Param("notId") Long notId);

    List<TUiPageElement> findByPageId(@Param("pageId")Long pageId);

    int deleteByPageId(@Param("pageId")Long pageId);

    @Select("SELECT pe.* FROM t_ui_page tp , t_ui_page_element pe WHERE  tp.id = pe.page_id AND tp.project_id = #{projectId}")
    List<TUiPageElement> findByProjectId(@Param("projectId") Long projectId);

    int insertList(@Param("list")List<TUiPageElement> list);


}