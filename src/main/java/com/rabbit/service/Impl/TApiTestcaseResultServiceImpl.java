package com.rabbit.service.Impl;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

import com.rabbit.dao.TApiTestcaseResultMapper;
import com.rabbit.model.TApiTestcaseResult;
import com.rabbit.service.TApiTestcaseResultService;

@Service
public class TApiTestcaseResultServiceImpl implements TApiTestcaseResultService {

    @Resource
    private TApiTestcaseResultMapper tApiTestcaseResultMapper;

    @Override
    public int insert(TApiTestcaseResult record) {
        return tApiTestcaseResultMapper.insert(record);
    }

    @Override
    public int insertSelective(TApiTestcaseResult record) {
        return tApiTestcaseResultMapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(TApiTestcaseResult record) {
        return tApiTestcaseResultMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TApiTestcaseResult record) {
        return tApiTestcaseResultMapper.updateByPrimaryKey(record);
    }

    @Override
    public int deleteByPrimaryKey(Long id) {
        return tApiTestcaseResultMapper.deleteByPrimaryKey(id);
    }

    @Override
    public TApiTestcaseResult selectByPrimaryKey(Long id) {
        return tApiTestcaseResultMapper.selectByPrimaryKey(id);
    }
    @Override
    public List<TApiTestcaseResult> findByAll(TApiTestcaseResult tApiTestcaseResult) {
        return tApiTestcaseResultMapper.findByAll(tApiTestcaseResult);
    }
}





