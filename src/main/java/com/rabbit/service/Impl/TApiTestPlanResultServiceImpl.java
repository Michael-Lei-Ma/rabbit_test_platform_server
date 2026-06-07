package com.rabbit.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dao.TApiTestcaseResultMapper;
import com.rabbit.dao.TApiResultMapper;
import com.rabbit.dao.TApiTestsuiteResultMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.model.TApiTestPlanResult;
import com.rabbit.dao.TApiTestPlanResultMapper;
import com.rabbit.service.TApiTestPlanResultService;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TApiTestPlanResultServiceImpl implements TApiTestPlanResultService {

    @Resource
    private TApiTestPlanResultMapper tApiTestPlanResultMapper;
    @Resource
    private TApiTestsuiteResultMapper testsuiteApiResultMapper;
    @Resource
    private TApiTestcaseResultMapper apiCaseResultMapper;
    @Resource
    private TApiResultMapper apiResultMapper;

    @Override
    @Transactional
    public int deleteByPrimaryKey(Long id) {
        apiResultMapper.deleteByPlanLogId(id);
        apiCaseResultMapper.deleteByPlanLogId(id);
        testsuiteApiResultMapper.deleteByPlanLogId(id);
        return tApiTestPlanResultMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TApiTestPlanResult record) {
        return tApiTestPlanResultMapper.insert(record);
    }

    @Override
    public int insertSelective(TApiTestPlanResult record) {
        return tApiTestPlanResultMapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(TApiTestPlanResult record) {
        return tApiTestPlanResultMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TApiTestPlanResult record) {
        return tApiTestPlanResultMapper.updateByPrimaryKey(record);
    }

    @Override
    public TApiTestPlanResult selectByPrimaryKey(Long id) {
        return tApiTestPlanResultMapper.selectByPrimaryKey(id);
    }

    @Override
    public PageInfo<TApiTestPlanResult> findByAllwithPage(int page, int pageSize, TApiTestPlanResult tApiTestPlanResult) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tApiTestPlanResultMapper.findByAll(tApiTestPlanResult));
    }
}


