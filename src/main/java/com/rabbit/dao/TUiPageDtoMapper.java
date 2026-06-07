package com.rabbit.dao;

import com.rabbit.dto.TUiPageDto;
import com.rabbit.model.TUiPage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TUiPageDtoMapper {
    TUiPageDto selectDtoByPrimaryKey(Long id);

    List<TUiPageDto> findDtoByAll(TUiPage TUiPage);

    List<TUiPageDto> findDtoByProjectId(@Param("projectId") Long projectId, @Param("createBy") String createBy);

    List<TUiPageDto> findDtoByProjectIdAndPageName(@Param("projectId") Long projectId, @Param("pageName") String pageName);

    List<TUiPageDto> findDtoByProjectIdAndPageNameAndIdNot(@Param("projectId") Long projectId, @Param("pageName") String pageName, @Param("notId") Long notId);
}