package com.rabbit.service.Impl;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.model.TUiTestsuiteResult;
import com.rabbit.dao.TUiTestsuiteResultMapper;
import com.rabbit.service.TUiTestsuiteResultService;

@Service
public class TUiTestsuiteResultServiceImpl implements TUiTestsuiteResultService {

    @Resource
    private TUiTestsuiteResultMapper tUiTestsuiteResultMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return tUiTestsuiteResultMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TUiTestsuiteResult record) {
        return tUiTestsuiteResultMapper.insert(record);
    }

    @Override
    public int insertSelective(TUiTestsuiteResult record) {
        return tUiTestsuiteResultMapper.insertSelective(record);
    }

    @Override
    public Long insertSelectiveReturnKey(TUiTestsuiteResult record) {
        tUiTestsuiteResultMapper.insertSelective(record);
        return record.getId();
    }

    @Override
    public TUiTestsuiteResult insertSelectiveReturnObj(TUiTestsuiteResult record) {
        tUiTestsuiteResultMapper.insertSelective(record);
        return record;
    }

    @Override
    public TUiTestsuiteResult selectByPrimaryKey(Long id) {
        return tUiTestsuiteResultMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiTestsuiteResult record) {
        return tUiTestsuiteResultMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiTestsuiteResult record) {
        return tUiTestsuiteResultMapper.updateByPrimaryKey(record);
    }

    @Override
    public TUiTestsuiteResult findByPlanIdCount(Long planLogId) {
        return tUiTestsuiteResultMapper.findByPlanIdCount(planLogId);
    }
}
