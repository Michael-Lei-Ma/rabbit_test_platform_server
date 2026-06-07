package com.rabbit.service.Impl;

import cn.com.icbf.framework.fastdfs.core.FastDfsTemplate;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dao.TUiTestcaseResultMapper;
import com.rabbit.dao.TUiTestcaseStepResultMapper;
import com.rabbit.dao.TUiTestsuiteResultMapper;
import com.rabbit.model.TUiTestcaseStepResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.model.TUiTestPlanResult;
import com.rabbit.dao.TUiTestPlanResultMapper;
import com.rabbit.service.TUiTestPlanResultService;

@Service
public class TUiTestPlanResultServiceImpl implements TUiTestPlanResultService {

    @Resource
    private TUiTestPlanResultMapper tUiTestPlanResultMapper;
    @Autowired
    private TUiTestsuiteResultMapper tUiTestsuiteResultMapper;
    @Autowired
    private TUiTestcaseResultMapper tUiTestcaseResultMapper;
    @Autowired
    private TUiTestcaseStepResultMapper tUiTestcaseStepResultMapper;

    @Autowired
    private FastDfsTemplate fastDfsTemplate;

    @Override
    public int deleteByPrimaryKey(Long id) {
        TUiTestcaseStepResult log = tUiTestcaseStepResultMapper.selectByPrimaryKey(id);
        if (log != null){
            fastDfsTemplate.delete(log.getImgname());
        }
        tUiTestcaseStepResultMapper.deleteByPlanJobId(id);
        tUiTestcaseResultMapper.deleteByPlanLogId(id);
        tUiTestsuiteResultMapper.deleteByPlanLogId(id);
        return tUiTestPlanResultMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TUiTestPlanResult record) {
        return tUiTestPlanResultMapper.insert(record);
    }

    @Override
    public int insertSelective(TUiTestPlanResult record) {
        return tUiTestPlanResultMapper.insertSelective(record);
    }

    @Override
    public TUiTestPlanResult selectByPrimaryKey(Long id) {
        return tUiTestPlanResultMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiTestPlanResult record) {
        return tUiTestPlanResultMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiTestPlanResult record) {
        return tUiTestPlanResultMapper.updateByPrimaryKey(record);
    }

    @Override
    public PageInfo<TUiTestPlanResult> findByAllwithPage(int page, int pageSize, TUiTestPlanResult tUiTestPlanResult) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tUiTestPlanResultMapper.findByAll(tUiTestPlanResult));
    }
}

