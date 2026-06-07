package com.rabbit.dao;

import com.rabbit.model.TProjectEnv;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TProjectEnvMapper {
    int addProjectEnvDomain(TProjectEnv tProjectEnv);

    TProjectEnv selectByPrimaryKey(Long id);

    List<TProjectEnv> selectByObj(TProjectEnv tProjectEnv);

    int updateByPrimaryKeySelective(TProjectEnv tProjectEnv);

    int deleteByEnvId(@Param("envId")Long id);
}
