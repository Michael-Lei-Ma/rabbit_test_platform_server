package com.rabbit.dao;
import com.rabbit.model.SysAction;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface SysActionMapper {
    int deleteByPrimaryKey(Long id);

    int insert(SysAction record);

    int insertSelective(SysAction record);

    SysAction selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SysAction record);

    int updateByPrimaryKey(SysAction record);

    List<SysAction> findAll();
    List<SysAction> findByKey(@Param("key")String key);

}