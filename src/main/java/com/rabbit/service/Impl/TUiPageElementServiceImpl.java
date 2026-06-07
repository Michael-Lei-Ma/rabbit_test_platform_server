package com.rabbit.service.Impl;

import cn.hutool.core.collection.CollectionUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.ui.TUiPageElementSaveForm;
import com.rabbit.model.TUiPageElement;
import com.rabbit.utils.UUIDUtil;
import com.rabbit.utils.UserUtil;
import com.rabbit.utils.valid.ValidList;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TUiPageElementMapper;
import com.rabbit.service.TUiPageElementService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class TUiPageElementServiceImpl implements TUiPageElementService {

    @Resource
    private TUiPageElementMapper TUiPageElementMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return TUiPageElementMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insertSelective(TUiPageElement record) {
        record.setUpdateBy(UserUtil.getLoginUser().getUsername());
        record.setCreateBy(UserUtil.getLoginUser().getUsername());
        return TUiPageElementMapper.insertSelective(record);
    }

    @Override
    public TUiPageElement selectByPrimaryKey(Long id) {
        return TUiPageElementMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiPageElement record) {
        return TUiPageElementMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiPageElement record) {
        record.setUpdateBy(UserUtil.getLoginUser().getUsername());
        return TUiPageElementMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public PageInfo<TUiPageElement> findByAllwithPage(int page, int pageSize, TUiPageElement TUiPageElement) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(TUiPageElementMapper.findByAll(TUiPageElement));
    }

    @Override
    public List<TUiPageElement> findByPageIdAndElementName(Long pageId, String elementName) {
        return TUiPageElementMapper.findByPageIdAndElementName(pageId, elementName);
    }

    @Override
    public List<TUiPageElement> findByPageIdAndElementNameAndIdNot(Long pageId, String elementName, Long notId) {
        return TUiPageElementMapper.findByPageIdAndElementNameAndIdNot(pageId, elementName, notId);
    }

    @Override
    public List<TUiPageElement> findByProjectId(Long projectId) {
        return TUiPageElementMapper.findByProjectId(projectId);
    }

    @Override
    public void copyElemenById(Long id) {
        TUiPageElement TUiPageElement = TUiPageElementMapper.selectByPrimaryKey(id);
        if (TUiPageElement == null) {
            throw new IllegalArgumentException("该页面元素已删除");
        }
        String newElementName = generateNewElementName(TUiPageElement.getPageId(), TUiPageElement.getElementName());
        TUiPageElement.setElementName(newElementName);
        TUiPageElementMapper.insertSelective(TUiPageElement);
    }

    @Override
    @Transactional
    public void batchSaveElements(ValidList<TUiPageElementSaveForm> pageElements) {
        if (CollectionUtils.isNotEmpty(pageElements.getList())) {
            int i = 1;
            for (TUiPageElement TUiPageElement : pageElements.getList()) {
                if (StringUtils.isEmpty(TUiPageElement.getElementName())
                        || StringUtils.isEmpty(TUiPageElement.getByType())
                        || StringUtils.isEmpty(TUiPageElement.getByValue())) {
                    throw new IllegalArgumentException("第[" + i + "]行有必填项为空");
                }
                i++;
            }
            for (TUiPageElement TUiPageElement : pageElements.getList()) {
                TUiPageElement.setCreateBy(UserUtil.getLoginUser().getUsername());
                TUiPageElement.setUpdateBy(UserUtil.getLoginUser().getUsername());
                if (TUiPageElement.getId() == null) {
                    TUiPageElementMapper.insertSelective(TUiPageElement);
                } else {
                    TUiPageElementMapper.updateByPrimaryKeySelective(TUiPageElement);
                }
            }
        }
    }

    private String generateNewElementName(Long pageId, String elementName) {
        int i = 1;
        while (true) {
            elementName = elementName + "_temp";
            List<TUiPageElement> byPageIdAndElementName = TUiPageElementMapper.findByPageIdAndElementName(pageId, elementName);
            if (CollectionUtil.isEmpty(byPageIdAndElementName)) {
                return elementName;
            }
            i++;
            if (i >= 10) {
                return elementName + UUIDUtil.getUUID();
            }
        }
    }
}




