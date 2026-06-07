package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.TUiPageDto;
import com.rabbit.model.TUiPage;

import java.util.Date;
import java.util.List;

public interface TUiPageService {

    int deleteByPrimaryKey(Long id);

    int insertSelective(TUiPage record);

    int updateByPrimaryKeySelective(TUiPage record);

    int updateByPrimaryKey(TUiPage record);

    TUiPageDto selectDtoByPrimaryKey(Long id);

    List<TUiPageDto> findDtoByProjectId(Long projectId, String username);

    List<TUiPageDto> findDtoByProjectIdAndPageName(Long projectId, String pageName);

    List<TUiPageDto> findDtoByProjectIdAndPageNameAndIdNot(Long projectId, String pageName, Long notId);

    PageInfo<TUiPageDto> findDtoByAllwithPage(int page, int pageSize, TUiPage TUiPage);

    void copyPageById(Long id) ;

    List<TUiPage> selectBetweenTimePages(Date startOfDay,Long projectId, String userName);
}


