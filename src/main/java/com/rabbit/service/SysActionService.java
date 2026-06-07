package com.rabbit.service;
import com.rabbit.dto.SysActionDto;
import com.rabbit.model.SysAction;

import java.util.List;

public interface SysActionService {
    int deleteByPrimaryKey(Long id);

    int insertSelective(SysAction record);

    SysAction selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SysAction record);

    int updateByPrimaryKey(SysAction record);

    List<SysAction> findAll();

    List<SysActionDto> findUiActions();

    List<SysAction> findByKey(String key);

    List<SysActionDto> findApiActions();
}


