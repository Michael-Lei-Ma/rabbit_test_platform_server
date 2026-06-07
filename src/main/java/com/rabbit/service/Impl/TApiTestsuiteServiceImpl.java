package com.rabbit.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Maps;
import com.rabbit.dao.TApiPlanSuiteMapper;
import com.rabbit.dao.TApiSuiteCaseMapper;
import com.rabbit.dao.TApiTestsuiteResultMapper;
import com.rabbit.dto.board.SuiteRunExplainDto;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TApiTestsuiteMapper;
import com.rabbit.model.TApiTestsuite;
import com.rabbit.service.TApiTestsuiteService;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class TApiTestsuiteServiceImpl implements TApiTestsuiteService {

    @Resource
    private TApiTestsuiteMapper tApiTestsuiteMapper;
    @Resource
    private TApiSuiteCaseMapper suiteCaseApiMapper;
    @Resource
    private TApiPlanSuiteMapper planSuiteApiMapper;
    @Resource
    private TApiTestsuiteResultMapper tapiTestsuiteResultMapper;

    @Override
    @Transactional
    public int deleteByPrimaryKey(Long id) {
        suiteCaseApiMapper.deleteBySuiteId(id);
        planSuiteApiMapper.deleteBySuiteId(id);
        return tApiTestsuiteMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TApiTestsuite record) {
        return tApiTestsuiteMapper.insert(record);
    }

    @Override
    public int insertSelective(TApiTestsuite record) {
        return tApiTestsuiteMapper.insertSelective(record);
    }

    @Override
    public TApiTestsuite selectByPrimaryKey(Long id) {
        return tApiTestsuiteMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TApiTestsuite record) {
        return tApiTestsuiteMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TApiTestsuite record) {
        return tApiTestsuiteMapper.updateByPrimaryKey(record);
    }

    @Override
    public PageInfo<TApiTestsuite> findByAllwithPage(int page, int pageSize, TApiTestsuite tApiTestsuite) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tApiTestsuiteMapper.findByAll(tApiTestsuite));
    }

    @Override
    public List<TApiTestsuite> findByProjectId(Long projectId, String username) {
        return tApiTestsuiteMapper.findByProjectId(projectId,username);
    }

    @Override
    public List<TApiTestsuite> selectByNameAndProjectId(String name, Long projectId) {
        return tApiTestsuiteMapper.selectByNameAndProjectId(name, projectId);
    }

    @Override
    public List<TApiTestsuite> selectByNameAndProjectIdAndIdNot(String name, Long projectId, Long notId) {
        return tApiTestsuiteMapper.selectByNameAndProjectIdAndIdNot(name, projectId, notId);
    }

    @Override
    public List<TApiTestsuite> selectBetweenTimeApiSuites(Date startOfDay, Long projectId, String username) {
        Map<String,Object> map = Maps.newHashMap();
        map.put("startOfDay",startOfDay);
        map.put("projectId",projectId);
        map.put("createBy",username);
        return tApiTestsuiteMapper.selectBetweenTimeApiSuites(map);
    }

    @Override
    public List<SuiteRunExplainDto> selectBetweenTimeResult(Date startOfDay,Long projectId) {
        return tapiTestsuiteResultMapper.selectBetweenTimeResult(startOfDay,projectId);
    }
}
