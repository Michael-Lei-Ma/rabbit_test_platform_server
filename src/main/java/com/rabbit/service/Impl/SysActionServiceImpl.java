package com.rabbit.service.Impl;


import com.rabbit.dao.SysActionDtoMapper;
import com.rabbit.dao.SysActionMapper;
import com.rabbit.dto.SysActionDto;
import com.rabbit.model.SysAction;
import com.rabbit.service.SysActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class SysActionServiceImpl implements SysActionService {
    @Autowired
    private SysActionMapper sysActionMapper;
    @Autowired
    private SysActionDtoMapper sysActionDtoMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return sysActionMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insertSelective(SysAction record) {
        return sysActionMapper.insertSelective(record);
    }

    @Override
    public SysAction selectByPrimaryKey(Long id) {
        return sysActionMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(SysAction record) {
        return sysActionMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(SysAction record) {
        return sysActionMapper.updateByPrimaryKey(record);
    }
    @Override
    public List<SysAction> findAll() {
        return sysActionMapper.findAll();
    }

    @Override
    public List<SysActionDto> findUiActions() {
        return sysActionDtoMapper.findUiActions();
    }
    @Override
    public List<SysAction> findByKey(String key) {
        return sysActionMapper.findByKey(key);
    }
    @Override
    public List<SysActionDto> findApiActions() {
        return sysActionDtoMapper.findApiActions();
    }
}


