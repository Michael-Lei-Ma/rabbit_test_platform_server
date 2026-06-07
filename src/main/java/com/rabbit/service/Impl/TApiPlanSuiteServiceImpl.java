package com.rabbit.service.Impl;

import com.rabbit.dto.TApiPlanSuiteDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.model.TApiPlanSuite;
import com.rabbit.dao.TApiPlanSuiteMapper;
import com.rabbit.service.TApiPlanSuiteService;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class TApiPlanSuiteServiceImpl implements TApiPlanSuiteService {

    @Resource
    private TApiPlanSuiteMapper tApiPlanSuiteMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return tApiPlanSuiteMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TApiPlanSuite record) {
        return tApiPlanSuiteMapper.insert(record);
    }

    @Override
    public int insertSelective(TApiPlanSuite record) {
        return tApiPlanSuiteMapper.insertSelective(record);
    }

    @Override
    public TApiPlanSuite selectByPrimaryKey(Long id) {
        return tApiPlanSuiteMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TApiPlanSuite record) {
        return tApiPlanSuiteMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TApiPlanSuite record) {
        return tApiPlanSuiteMapper.updateByPrimaryKey(record);
    }

    @Override
    public int deleteByJobId(Long jobId) {
        return tApiPlanSuiteMapper.deleteByJobId(jobId);
    }

    @Override
    @Transactional
    public void addApiSuiteToPlan(List<TApiPlanSuiteDto> suiteList, Long jobId) {
//        List<TPlanSuiteApiDto> suiteList = jobDto.getApiSuiteList();
        log.info("获取的测试集suiteList：{}", suiteList);
//        tPlanSuiteApiMapper.deleteByJobId(jobId);
        if (suiteList != null && suiteList.size() > 0) {
//            List<TPlanSuiteApi> dataSuiteList = tPlanSuiteApiMapper.findByJobId(jobId);
//            for (TPlanSuiteApi planSuiteApi : dataSuiteList) {
//                boolean flag = false;
//                for (TPlanSuiteApiDto testsuiteUiDto : suiteList) {
//                    if (testsuiteUiDto.getId() != null && planSuiteApi.getId().equals(testsuiteUiDto.getId())) {
//                        //如果存在步骤id不为空且在数据库存在，就不需要删除
//                        flag = true;
//                        break;
//                    }
//                }
//                if (!flag) {
////                    删除
//                    tPlanSuiteApiMapper.deleteByPrimaryKey(planSuiteApi.getId());
//                }
//            }
            int sort = 0;
            for (TApiPlanSuiteDto testsuite : suiteList) {
                testsuite.setSort(sort);
                testsuite.setJobId(jobId);
                testsuite.setSuiteId(testsuite.getId());
                sort = sort + 1;
//                if (testsuite.getId() == null) {
                    tApiPlanSuiteMapper.insertSelective(testsuite);
//                } else {
//                    tPlanSuiteApiMapper.updateByPrimaryKey(testsuite);
//                }
            }
        }
    }

    @Override
    public int delApiSuiteToPlan(Long id) {
        return tApiPlanSuiteMapper.deleteByPrimaryKey(id);
    }
}

