package com.rabbit.service.Impl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dao.SysActionValueMapper;
import com.rabbit.model.SysActionValue;
import com.rabbit.service.SysActionValueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class SysActionValueServiceImpl implements SysActionValueService {
    @Autowired
    private SysActionValueMapper sysActionValueMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return sysActionValueMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insertSelective(SysActionValue record) {
        return sysActionValueMapper.insertSelective(record);
    }

    @Override
    public SysActionValue selectByPrimaryKey(Long id) {
        return sysActionValueMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(SysActionValue record) {
        return sysActionValueMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(SysActionValue record) {
        return sysActionValueMapper.updateByPrimaryKey(record);
    }

    @Override
    public List<SysActionValue> findByActionId(Long actionId) {
        return sysActionValueMapper.findByActionId(actionId);
    }

    @Override
    public List<SysActionValue> findByActionIdAndKey(Long actionId, String key) {
        return sysActionValueMapper.findByActionIdAndKey(actionId, key);
    }

    @Override
    public List<SysActionValue> findByActionIdAndKeyAndIdNot(Long actionId, String key, Long notId) {
        return sysActionValueMapper.findByActionIdAndKeyAndIdNot(actionId, key, notId);
    }
    @Override
    public PageInfo<SysActionValue> findByAllwithPage(int page, int pageSize, SysActionValue sysActionValue) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(sysActionValueMapper.findByAll(sysActionValue));
    }

}


