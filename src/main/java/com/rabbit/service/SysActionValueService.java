package com.rabbit.service;
import com.github.pagehelper.PageInfo;
import com.rabbit.model.SysActionValue;

import java.util.List;

public interface SysActionValueService {
    int deleteByPrimaryKey(Long id);

    int insertSelective(SysActionValue record);

    SysActionValue selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SysActionValue record);

    int updateByPrimaryKey(SysActionValue record);

    List<SysActionValue> findByActionId(Long actionId);

    List<SysActionValue> findByActionIdAndKey(Long actionId, String key);

    List<SysActionValue> findByActionIdAndKeyAndIdNot(Long actionId, String key, Long notId);

    PageInfo<SysActionValue> findByAllwithPage(int page, int pageSize, SysActionValue sysActionValue);
}


