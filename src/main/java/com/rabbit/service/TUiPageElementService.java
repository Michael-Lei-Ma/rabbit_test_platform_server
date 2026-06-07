package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.ui.TUiPageElementSaveForm;
import com.rabbit.model.TUiPageElement;
import com.rabbit.utils.valid.ValidList;

import java.util.List;

public interface TUiPageElementService {


    int deleteByPrimaryKey(Long id);

    int insertSelective(TUiPageElement record);

    TUiPageElement selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TUiPageElement record);

    int updateByPrimaryKey(TUiPageElement record);

    PageInfo<TUiPageElement> findByAllwithPage(int page, int pageSize, TUiPageElement TUiPageElement);

    List<TUiPageElement> findByPageIdAndElementName(Long pageId, String elementName);

    List<TUiPageElement> findByPageIdAndElementNameAndIdNot(Long pageId, String elementName, Long notId);

    List<TUiPageElement> findByProjectId(Long projectId);

    void copyElemenById(Long id);

    void batchSaveElements(ValidList<TUiPageElementSaveForm> pageElements);
}




