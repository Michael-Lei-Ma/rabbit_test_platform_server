package com.rabbit.service;

import com.rabbit.model.TApiSuiteCase;

import java.util.List;

public interface TApiSuiteCaseService {


    int deleteByPrimaryKey(Long id);

    int insert(TApiSuiteCase record);

    int insertSelective(TApiSuiteCase record);

    TApiSuiteCase selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiSuiteCase record);

    int updateByPrimaryKey(TApiSuiteCase record);

    void updateCaseSort(List<TApiSuiteCase> suiteCaseUis);

    void addCaseToSuite(List<TApiSuiteCase> suiteCaseUis);

    List<TApiSuiteCase> selectBySuiteId(Long id);


}
