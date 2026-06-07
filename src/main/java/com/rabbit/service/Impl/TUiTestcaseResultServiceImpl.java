package com.rabbit.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TUiTestcaseResultMapper;
import com.rabbit.model.TUiTestcaseResult;
import com.rabbit.service.TUiTestcaseResultService;

@Service
public class TUiTestcaseResultServiceImpl implements TUiTestcaseResultService {

    @Resource
    private TUiTestcaseResultMapper tUiTestcaseResultMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return tUiTestcaseResultMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TUiTestcaseResult record) {
        return tUiTestcaseResultMapper.insert(record);
    }

    @Override
    public int insertSelective(TUiTestcaseResult record) {
        return tUiTestcaseResultMapper.insertSelective(record);
    }

    @Override
    public Long insertSelectiveReturnKey(TUiTestcaseResult record) {
        tUiTestcaseResultMapper.insertSelective(record);
        return record.getId();
    }

    @Override
    public TUiTestcaseResult insertSelectiveReturnObj(TUiTestcaseResult record) {
        tUiTestcaseResultMapper.insertSelective(record);
        return record;
    }

    @Override
    public TUiTestcaseResult selectByPrimaryKey(Long id) {
        return tUiTestcaseResultMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiTestcaseResult record) {
        return tUiTestcaseResultMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiTestcaseResult record) {
        return tUiTestcaseResultMapper.updateByPrimaryKey(record);
    }

    @Override
    public PageInfo<TUiTestcaseResult> findByAllwithPage(int page, int pageSize, TUiTestcaseResult tUiTestcaseResult) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tUiTestcaseResultMapper.findByAll(tUiTestcaseResult));
    }

    @Override
    public Long countBySuiteLogIdAndStatus(Long suiteLogId, Integer status) {
        return tUiTestcaseResultMapper.countBySuiteLogIdAndStatus(suiteLogId, status);
    }

}

