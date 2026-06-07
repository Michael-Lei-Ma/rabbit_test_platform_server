package com.rabbit.service.Impl;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TApiSuiteCaseMapper;
import com.rabbit.model.TApiSuiteCase;
import com.rabbit.service.TApiSuiteCaseService;

import java.util.List;

@Service
public class TApiSuiteCaseServiceImpl implements TApiSuiteCaseService {

    @Resource
    private TApiSuiteCaseMapper tApiSuiteCaseMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return tApiSuiteCaseMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TApiSuiteCase record) {
        return tApiSuiteCaseMapper.insert(record);
    }

    @Override
    public int insertSelective(TApiSuiteCase record) {
        return tApiSuiteCaseMapper.insertSelective(record);
    }

    @Override
    public TApiSuiteCase selectByPrimaryKey(Long id) {
        return tApiSuiteCaseMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TApiSuiteCase record) {
        return tApiSuiteCaseMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TApiSuiteCase record) {
        return tApiSuiteCaseMapper.updateByPrimaryKey(record);
    }

    @Override
    public void updateCaseSort(List<TApiSuiteCase> tApiSuiteCases) {
        int sort = 0;
        for (TApiSuiteCase tApiSuiteCase : tApiSuiteCases) {
            tApiSuiteCase.setSort(sort);
            updateByPrimaryKeySelective(tApiSuiteCase);
            sort++;
        }
    }

    @Override
    public void addCaseToSuite(List<TApiSuiteCase> tApiSuiteCases) {
        Integer maxSortBySuiteId = tApiSuiteCaseMapper.findMaxSortBySuiteId(tApiSuiteCases.get(0).getSuiteId());
        int sort = 0;
        if (maxSortBySuiteId != null) {
            sort = maxSortBySuiteId + 1;
        }
        for (TApiSuiteCase tSuiteCaseUi : tApiSuiteCases) {
            tSuiteCaseUi.setSort(sort);
            tApiSuiteCaseMapper.insertSelective(tSuiteCaseUi);
            sort++;
        }
    }

    @Override
    public List<TApiSuiteCase> selectBySuiteId(Long id) {
        return tApiSuiteCaseMapper.selectBySuiteId(id);
    }
}
