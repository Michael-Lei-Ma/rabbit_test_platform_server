package com.rabbit.service.Impl;

import cn.hutool.core.collection.CollectionUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Maps;
import com.rabbit.dao.TUiPageElementMapper;
import com.rabbit.dao.TUiPageDtoMapper;
import com.rabbit.dto.TUiPageDto;
import com.rabbit.model.TUiPageElement;
import com.rabbit.model.TUiPage;
import com.rabbit.utils.UUIDUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TUiPageMapper;
import com.rabbit.service.TUiPageService;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class TUiPageServiceImpl implements TUiPageService {

    @Resource
    private TUiPageMapper TUiPageMapper;
    @Resource
    private TUiPageElementMapper TUiPageElementMapper;
    @Autowired
    private TUiPageDtoMapper TUiPageDtoMapper;


    @Override
    @Transactional
    public int deleteByPrimaryKey(Long id) {
        TUiPageElementMapper.deleteByPageId(id);
        return TUiPageMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insertSelective(TUiPage record) {
        return TUiPageMapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiPage record) {
        return TUiPageMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiPage record) {
        return TUiPageMapper.updateByPrimaryKey(record);
    }

    @Override
    public TUiPageDto selectDtoByPrimaryKey(Long id) {
        return TUiPageDtoMapper.selectDtoByPrimaryKey(id);
    }

    @Override
    public List<TUiPageDto> findDtoByProjectId(Long projectId, String username) {
        return TUiPageDtoMapper.findDtoByProjectId(projectId,username);
    }

    @Override
    public List<TUiPageDto> findDtoByProjectIdAndPageName(Long projectId, String pageName) {
        return TUiPageDtoMapper.findDtoByProjectIdAndPageName(projectId, pageName);
    }

    @Override
    public List<TUiPageDto> findDtoByProjectIdAndPageNameAndIdNot(Long projectId, String pageName, Long notId) {
        return TUiPageDtoMapper.findDtoByProjectIdAndPageNameAndIdNot(projectId, pageName, notId);
    }

    @Override
    public PageInfo<TUiPageDto> findDtoByAllwithPage(int page, int pageSize, TUiPage TUiPage) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(TUiPageDtoMapper.findDtoByAll(TUiPage));
    }

    @Transactional
    @Override
    public void copyPageById(Long id) {
        TUiPage TUiPage = TUiPageMapper.findById(id);
        if (TUiPage == null) {
            throw new IllegalArgumentException("该页面元素已删除");
        }
        String newPageName = generateNewPageName(TUiPage.getProjectId(), TUiPage.getPageName());
        TUiPage.setPageName(newPageName);
        TUiPageMapper.insertSelective(TUiPage);
        List<TUiPageElement> TUiPageElements = TUiPageElementMapper.findByPageId(id);
        if (CollectionUtils.isNotEmpty(TUiPageElements)) {
            for (TUiPageElement TUiPageElement : TUiPageElements) {
                TUiPageElement.setId(null);
                TUiPageElement.setPageId(TUiPage.getId());
            }
            TUiPageElementMapper.insertList(TUiPageElements);
        }
    }

    @Override
    public List<TUiPage> selectBetweenTimePages(Date startOfDay, Long projectId, String userName) {
        Map<String,Object> map = Maps.newHashMap();
        map.put("startOfDay",startOfDay);
        map.put("projectId",projectId);
        map.put("createBy",userName);
        return TUiPageMapper.selectBetweenTimePages(map);
    }

    private String generateNewPageName(Long projectId, String pageName) {
        int i = 1;
        while (true) {
            pageName = pageName + "_temp";
            List<TUiPage> byProjectIdAndPageName = TUiPageMapper.findByProjectIdAndPageName(projectId, pageName);
            if (CollectionUtil.isEmpty(byProjectIdAndPageName)) {
                return pageName;
            }
            i++;
            if (i >= 10) {
                return pageName + UUIDUtil.getUUID();
            }
        }
    }
}


