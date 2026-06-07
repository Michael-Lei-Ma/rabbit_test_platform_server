package com.rabbit.dao;

import com.rabbit.model.TEnvDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Date;

import com.rabbit.model.TEnv;

public interface TEnvMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TEnv record);

    int insertSelective(TEnv record);

    TEnv selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TEnv record);

    int updateByPrimaryKey(TEnv record);

    List<TEnvDto> findByAll(TEnvDto tEnv);

    List<TEnv> findByName(@Param("name") String name);

    List<TEnv> findByNameAndIdNot(@Param("name") String name, @Param("notId") Long notId);

    TEnvDto selectByPrimaryKeyAndProject(TEnvDto tEnv);
}