package com.rabbit.dao;

import com.rabbit.model.TCoverageRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TCoverageRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TCoverageRecord tCoverageRecord);

    int insertSelective(TCoverageRecord tCoverageRecord);

    TCoverageRecord selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TCoverageRecord tCoverageRecord);

    List<TCoverageRecord> findByAll(TCoverageRecord tCoverageRecord);

}
