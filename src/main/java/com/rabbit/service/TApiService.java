package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.api.TApiPageDto;
import com.rabbit.model.Result;
import com.rabbit.model.TApi;
import com.rabbit.model.TApiResult;
import com.rabbit.model.po.Action;
import com.rabbit.model.po.ApiParam;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface TApiService {


    int deleteByPrimaryKey(Long id);

    int insert(TApi record);

    int insertSelective(TApi record);

    TApi selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApi record);

    int updateByPrimaryKey(TApi record);

    PageInfo<TApiPageDto> findByAllwithPage(int page, int pageSize, Map<String,Object> tApi);

    List<TApi> findByProjectId(Long projectId,String username);

    List<TApi> findByNameAndProjectId(String name, Long projectId);

    List<TApi> findByNameAndProjectIdAndIdNot(String name, Long projectId, Long notId);

    Result runAction(Action action, Map<String, Object> gVars, Map<String, Object> caseVars);

    TApiResult excApi(TApi api, Map<String, Object> gVars, Map<String, Object> caseVars,List<ApiParam> params) throws Exception;

    List<TApi> findByOperationIdAndName(String operationId, String name,Long projectId);

    List<TApi> selectBetweenTimeApis(Date startOfDay, Long projectId,String username);
}












