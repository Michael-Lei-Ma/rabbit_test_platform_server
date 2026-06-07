package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.board.SuiteRunExplainDto;
import com.rabbit.model.TApiTestsuite;

import java.util.Date;
import java.util.List;

public interface TApiTestsuiteService {


    int deleteByPrimaryKey(Long id);

    int insert(TApiTestsuite record);

    int insertSelective(TApiTestsuite record);

    TApiTestsuite selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TApiTestsuite record);

    int updateByPrimaryKey(TApiTestsuite record);

    PageInfo<TApiTestsuite> findByAllwithPage(int page, int pageSize, TApiTestsuite tApiTestsuite);

    List<TApiTestsuite> findByProjectId(Long projectId, String username);

    List<TApiTestsuite> selectByNameAndProjectId(String name, Long projectId);

    List<TApiTestsuite> selectByNameAndProjectIdAndIdNot(String name, Long projectId, Long notId);

    List<TApiTestsuite> selectBetweenTimeApiSuites(Date startOfDay, Long projectId, String username);

    List<SuiteRunExplainDto> selectBetweenTimeResult(Date startOfDay,Long projectId);
}
