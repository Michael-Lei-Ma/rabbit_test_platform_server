package com.rabbit.service.Impl;

import com.rabbit.dto.TApiTestsuiteResultDto;
import com.rabbit.dto.api.QuerySuiteReportForm;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TApiTestsuiteResultMapper;
import com.rabbit.model.TApiTestsuiteResult;
import com.rabbit.service.TApiTestsuiteResultService;

import java.util.List;

@Service
public class TApiTestsuiteResultServiceImpl implements TApiTestsuiteResultService {

    @Resource
    private TApiTestsuiteResultMapper tapiTestsuiteResultMapper;

    @Override
    public int insert(TApiTestsuiteResult record) {
        return tapiTestsuiteResultMapper.insert(record);
    }

    @Override
    public int insertSelective(TApiTestsuiteResult record) {
        return tapiTestsuiteResultMapper.insertSelective(record);
    }


    @Override
    public int updateByPrimaryKeySelective(TApiTestsuiteResult record) {
        return tapiTestsuiteResultMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TApiTestsuiteResult record) {
        return tapiTestsuiteResultMapper.updateByPrimaryKey(record);
    }

    @Override
    public int deleteByPrimaryKey(Long id) {
        return tapiTestsuiteResultMapper.deleteByPrimaryKey(id);
    }

    @Override
    public TApiTestsuiteResult selectByPrimaryKey(Long id) {
        return tapiTestsuiteResultMapper.selectByPrimaryKey(id);
    }

    @Override
    public TApiTestsuiteResult findByPlanIdCount(Long planLogId) {
        return tapiTestsuiteResultMapper.findByPlanIdCount(planLogId);
    }
    @Override
    public List<TApiTestsuiteResultDto> findDtoByAll(QuerySuiteReportForm tTestsuiteApiResult) {
        List<TApiTestsuiteResultDto> tTestsuiteApiResultDtos = tapiTestsuiteResultMapper.findDtoByAll(tTestsuiteApiResult);
        tTestsuiteApiResultDtos.forEach(o->{
            o.setCaseName(o.getSuiteName());
        });
        return tTestsuiteApiResultDtos;
    }
}


