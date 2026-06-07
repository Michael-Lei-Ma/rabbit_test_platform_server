package com.rabbit.service;

import java.util.List;

import com.rabbit.model.TApiTestcaseResult;

public interface TApiTestcaseResultService {


    int insert(TApiTestcaseResult record);

    int insertSelective(TApiTestcaseResult record);

    int updateByPrimaryKeySelective(TApiTestcaseResult record);

    int updateByPrimaryKey(TApiTestcaseResult record);

    int deleteByPrimaryKey(Long id);

    TApiTestcaseResult selectByPrimaryKey(Long id);
    List<TApiTestcaseResult> findByAll(TApiTestcaseResult tApiTestcaseResult);
}





