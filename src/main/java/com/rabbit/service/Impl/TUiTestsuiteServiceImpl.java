package com.rabbit.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Maps;
import com.rabbit.dao.TUiPlanSuiteMapper;
import com.rabbit.dao.TUiSuiteCaseMapper;
import com.rabbit.dao.TUiTestsuiteResultMapper;
import com.rabbit.dao.TUiTestsuiteMapper;
import com.rabbit.dto.UiTestsuiteDto;
import com.rabbit.dto.board.SuiteRunExplainDto;
import com.rabbit.dto.ui.AddCaseToSuitesFormSuiteCase;
import com.rabbit.model.TUiPlanSuite;
import com.rabbit.model.TUiSuiteCase;
import com.rabbit.model.TUiTestsuite;
import com.rabbit.service.TUiTestsuiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class TUiTestsuiteServiceImpl implements TUiTestsuiteService {

    @Resource
    private TUiTestsuiteMapper tUiTestsuiteMapper;

    @Autowired
    private TUiSuiteCaseMapper suiteCaseUiMapper;

    @Autowired
    private TUiPlanSuiteMapper planSuiteUiMapper;

    @Autowired
    private TUiTestsuiteResultMapper testSuiteUiLogMapper;

    @Override
    @Transactional
    public int deleteByPrimaryKey(Long id) {
        suiteCaseUiMapper.deleteBySuiteId(id);
        return tUiTestsuiteMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TUiTestsuite record) {
        return tUiTestsuiteMapper.insert(record);
    }

    @Override
    public int insertSelective(TUiTestsuite record) {
        return tUiTestsuiteMapper.insertSelective(record);
    }

    @Override
    public TUiTestsuite selectByPrimaryKey(Long id) {
        return tUiTestsuiteMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiTestsuite record) {
        return tUiTestsuiteMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiTestsuite record) {
        return tUiTestsuiteMapper.updateByPrimaryKey(record);
    }

    @Override
    public PageInfo<TUiTestsuite> findByAllwithPage(int page, int pageSize, TUiTestsuite tUiTestsuite) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tUiTestsuiteMapper.findByAll(tUiTestsuite));
    }

    @Override
    public List<TUiTestsuite> selectByNameAndProjectId(String name, Long projectId) {
        return tUiTestsuiteMapper.selectByNameAndProjectId(name, projectId);
    }

    @Override
    public List<TUiTestsuite> selectByNameAndProjectIdAndIdNot(String name, Long projectId, Long notId) {
        return tUiTestsuiteMapper.selectByNameAndProjectIdAndIdNot(name, projectId, notId);
    }

    @Override
    public List<TUiTestsuite> findByProjectId(Long projectId, String username) {
        return tUiTestsuiteMapper.findByProjectId(projectId,username);
    }

    @Override
    public void updateCaseSort(List<AddCaseToSuitesFormSuiteCase> suiteCaseUis) {
        int sort = 0;
        for (TUiSuiteCase tUiSuiteCase : suiteCaseUis) {
            tUiSuiteCase.setSort(sort);
            suiteCaseUiMapper.updateByPrimaryKeySelective(tUiSuiteCase);
            sort++;
        }
    }

    @Override
    public void addCaseToSuite(List<AddCaseToSuitesFormSuiteCase> suiteCaseUis) {
        Integer maxSortBySuiteId = suiteCaseUiMapper.findMaxSortBySuiteId(suiteCaseUis.get(0).getSuiteId());
        int sort = 0;
        if (maxSortBySuiteId != null) {
            sort = maxSortBySuiteId + 1;
        }
        for (TUiSuiteCase tUiSuiteCase : suiteCaseUis) {
            tUiSuiteCase.setSort(sort);
            suiteCaseUiMapper.insertSelective(tUiSuiteCase);
            sort++;
        }
    }

    @Override
    public int deleteSuiteCaseById(Long id) {
        return suiteCaseUiMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional
    public void addUiSuiteToPlan(List<UiTestsuiteDto> suiteList, Long jobId) {
//        planSuiteUiMapper.deleteByJobId(jobId);
//        List<TestsuiteUiDto> suiteList = jobDto.getSuiteList();
        if (suiteList.size() > 0) {
//            List<TPlanSuiteUi> dataSuiteList = planSuiteUiMapper.findByJobId(jobId);
//            for (TPlanSuiteUi planSuiteUi : dataSuiteList) {
//                boolean flag = false;
//                for (TestsuiteUiDto testsuiteUiDto : suiteList) {
//                    if (testsuiteUiDto.getId() != null && planSuiteUi.getSuiteId().equals(testsuiteUiDto.getId())) {
//                        //如果存在步骤id不为空且在数据库存在，就不需要删除
//                        flag = true;
//                        break;
//                    }
//                }
//                if (!flag) {
////                    删除
//                    planSuiteUiMapper.deleteByPrimaryKey(planSuiteUi.getId());
//                }
//            }
            int sort = 0;
            for (UiTestsuiteDto testsuite : suiteList) {
                TUiPlanSuite planSuiteUi = new TUiPlanSuite();
                planSuiteUi.setSort(sort);
                planSuiteUi.setJobId(jobId);
                planSuiteUi.setSuiteId(testsuite.getId());
                planSuiteUi.setIsValid(testsuite.getIsValid());
                sort = sort + 1;
//                if (testsuite.getId() == null) {
//                    planSuiteUiMapper.insertSelective(planSuiteUi);
//                } else {
                    planSuiteUi.setId(testsuite.getId());
                    planSuiteUiMapper.insertSelective(planSuiteUi);
//                    planSuiteUiMapper.updateByPrimaryKey(planSuiteUi);
//                }
            }
        }
    }

    @Override
    public List<UiTestsuiteDto> findDtoByJobId(Long jobId) {
        return tUiTestsuiteMapper.findDtoByJobId(jobId);
    }

    @Override
    public List<TUiTestsuite> selectBetweenTimeSuites(Date startOfDay, Long projectId, String username) {
        Map<String,Object> map = Maps.newHashMap();
        map.put("startOfDay",startOfDay);
        map.put("projectId",projectId);
        map.put("createBy",username);
        return tUiTestsuiteMapper.selectBetweenTimeSuites(map);
    }

    @Override
    public List<TUiTestsuite> selectSuitUiBySuitGroupCaseId(List<Long> suitIds, List<Long> caseIds) {
        Map<String,Object> map = Maps.newHashMap();
        map.put("suitIds",suitIds);
        map.put("caseIds",caseIds);
        return suiteCaseUiMapper.selectSuitUiBySuitGroupCaseId(map);
    }

    @Override
    public List<SuiteRunExplainDto> selectBetweenTimeResult(Date startOfDay,Long projectId) {
        return testSuiteUiLogMapper.selectBetweenTimeResult(startOfDay,projectId);
    }

    @Override
    public int delUiSuiteToPlan(Long id) {
        return planSuiteUiMapper.deleteByPrimaryKey(id);
    }
}

