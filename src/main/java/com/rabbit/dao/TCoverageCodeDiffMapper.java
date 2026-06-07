package com.rabbit.dao;

import com.rabbit.model.TCoverageCodeDiff;
import com.rabbit.model.TCoverageRecord;

import java.util.List;

public interface TCoverageCodeDiffMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TCoverageCodeDiff tCoverageCodeDiff);

    int insertSelective(TCoverageCodeDiff tCoverageCodeDiff);

    TCoverageCodeDiff selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TCoverageCodeDiff tCoverageCodeDiff);

    List<TCoverageCodeDiff> findByAll(TCoverageCodeDiff tCoverageCodeDiff);

}
