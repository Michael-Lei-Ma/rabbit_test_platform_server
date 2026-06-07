package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.pub.TEnvSaveForm;
import com.rabbit.model.TEnv;
import com.rabbit.model.TEnvDto;
import com.rabbit.model.TProjectEnv;

import java.util.List;

public interface TEnvService {


    int deleteByPrimaryKey(Long id);

    int insert(TEnv record);

    int insertSelective(TEnvSaveForm record);

    TEnv selectByPrimaryKey(Long id);

    void updateByPrimaryKeySelective(TEnvSaveForm tEnvSaveForm);

    void updateByPrimaryKey(TEnvSaveForm record);

    PageInfo<TEnvDto> findByAllwithPage(int page, int pageSize, TEnvDto tEnv);

    List<TEnvDto> findAll(Long projectId);

    List<TEnv> findByName(String name);

    List<TEnv> findByNameAndIdNot(String name, Long notId);

    TEnvDto selectByPrimaryKeyAndProject(TEnvDto tEnv);

    List<TProjectEnv> selectTProjectEnvListByObj(Long envId, Long projectId);
}
