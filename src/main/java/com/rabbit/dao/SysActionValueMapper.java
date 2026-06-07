package com.rabbit.dao;

import com.rabbit.model.SysActionValue;
import org.apache.ibatis.annotations.Param;import java.util.List;

public interface SysActionValueMapper {
    int deleteByPrimaryKey(Long id);

    int insertSelective(SysActionValue record);

    SysActionValue selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SysActionValue record);

    int updateByPrimaryKey(SysActionValue record);

    List<SysActionValue> findByAll(SysActionValue sysActionValue);

    List<SysActionValue> findByActionId(@Param("actionId")Long actionId);

    List<SysActionValue> findByActionIdAndKey(@Param("actionId")Long actionId, @Param("key")String key);

    List<SysActionValue> findByActionIdAndKeyAndIdNot(@Param("actionId")Long actionId, @Param("key")String key, @Param("notId")Long notId);

}