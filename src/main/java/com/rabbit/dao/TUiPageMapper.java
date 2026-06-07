package com.rabbit.dao;
import java.util.List;
import java.util.Map;

import com.rabbit.model.TUiPage;
import org.apache.ibatis.annotations.Param;

public interface TUiPageMapper {
    int deleteByPrimaryKey(Long id);

    int insertSelective(TUiPage record);

    int updateByPrimaryKeySelective(TUiPage record);

    int updateByPrimaryKey(TUiPage record);

    TUiPage findById(@Param("id")Long id);

    List<TUiPage> findByProjectIdAndPageName(@Param("projectId")Long projectId, @Param("pageName")String pageName);

    List<TUiPage> findByProjectIdAndPageNameAndIdNot(@Param("projectId")Long projectId, @Param("pageName")String pageName, @Param("notId")Long notId);

    List<TUiPage> selectBetweenTimePages(Map<String,Object> map);
}