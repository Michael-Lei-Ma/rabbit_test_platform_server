package com.rabbit.service.Impl;

import cn.hutool.core.collection.CollectionUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Maps;
import com.rabbit.dao.TUiTestcaseStepMapper;
import com.rabbit.dao.TUiSuiteCaseMapper;
import com.rabbit.dao.TUiTestcaseDtoMapper;
import com.rabbit.dto.ui.*;
import com.rabbit.model.*;
import com.rabbit.service.TFileInfoService;
import com.rabbit.service.TUiTestcaseStepService;
import com.rabbit.utils.BeanUtils;
import com.rabbit.utils.UUIDUtil;
import com.rabbit.utils.UserUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TUiTestcaseMapper;
import com.rabbit.service.TUiTestcaseService;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class TUiTestcaseServiceImpl implements TUiTestcaseService {

    @Resource
    private TUiTestcaseMapper tUiTestcaseMapper;

    @Autowired
    private TUiTestcaseDtoMapper testcaseUiNewDtoMapper;
    @Autowired
    private TUiTestcaseStepService tUiTestcaseStepService;

    @Autowired
    private TUiTestcaseStepMapper stepUiNewMapper;
    @Autowired
    private TUiTestcaseDtoMapper tUiTestcaseDtoMapper;
    @Autowired
    private TUiSuiteCaseMapper tUiSuiteCaseMapper;

    @Autowired
    private TFileInfoService fileInfoService;

    @Override
    @Transactional
    public int deleteByPrimaryKey(Long id) {
        fileInfoService.deleteBySourceTypeAndSourceId(1, id);
        stepUiNewMapper.deleteByTestcaseId(id);
        tUiSuiteCaseMapper.deleteByCaseId(id);
        return tUiTestcaseMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TUiTestcase record) {
        return tUiTestcaseMapper.insert(record);
    }

    @Override
    public int insertSelective(TUiTestcase record) {
        return tUiTestcaseMapper.insertSelective(record);
    }

    @Override
    public TUiTestcase selectByPrimaryKey(Long id) {
        return tUiTestcaseMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiTestcase record) {
        return tUiTestcaseMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiTestcase record) {
        return tUiTestcaseMapper.updateByPrimaryKey(record);
    }

    @Override
    public PageInfo<TUiTestcase> findByAllwithPage(int page, int pageSize, TUiTestcase tUiTestcase) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tUiTestcaseMapper.findByAll(tUiTestcase));
    }

    @Override
    public List<TUiTestcase> findByNameAndProjectId(String name, Long projectId) {
        return tUiTestcaseMapper.findByNameAndProjectId(name, projectId);
    }

    @Override
    public List<TUiTestcase> findByNameAndProjectIdAndIdNot(String name, Long projectId, Long notId) {
        return tUiTestcaseMapper.findByNameAndProjectIdAndIdNot(name, projectId, notId);
    }

    @Override
    public UiTestcaseDto selectDtoByPrimaryKey(Long id) {
        return testcaseUiNewDtoMapper.selectDtoByPrimaryKey(id);
    }

    @Override
    @Transactional
    public TUiTestcase add(UiTestcaseSaveForm testcaseUiNewDto) {
        List<TUiTestcase> byNameAndProjectId = tUiTestcaseMapper.findByNameAndProjectId(testcaseUiNewDto.getName(), testcaseUiNewDto.getProjectId());
        if (byNameAndProjectId.size() > 0) {
            throw new IllegalArgumentException("用例【" + testcaseUiNewDto.getName() + "】已存在");
        }
        testcaseUiNewDto.setUpdateBy(UserUtil.getLoginUser().getUsername());
        testcaseUiNewDto.setCreateBy(UserUtil.getLoginUser().getUsername());
        tUiTestcaseMapper.insertSelective(testcaseUiNewDto);
        List<TUiTestcaseStepSaveForm> testSteps = testcaseUiNewDto.getTestSteps();
        List<TUiTestcaseStep> list = new ArrayList<>();
        testSteps.forEach(o->{
            TUiTestcaseStep tUiTestcaseStep = new TUiTestcaseStep();
            BeanUtils.copyBeanProp(tUiTestcaseStep,o);
            tUiTestcaseStep.setId(null);
            tUiTestcaseStep.setTestcaseId(testcaseUiNewDto.getId());
            list.add(tUiTestcaseStep);
        });
        String s = tUiTestcaseStepService.savaStep(list);
        return testcaseUiNewDto;
    }


    @Override
    @Transactional
    public TUiTestcase edit(UiTestcaseEditForm testcaseUiNewDto) {
        TUiTestcase tUiTestcase = tUiTestcaseMapper.selectByPrimaryKey(testcaseUiNewDto.getId());
        List<TUiTestcase> byNameAndProjectIdAndIdNot = tUiTestcaseMapper.findByNameAndProjectIdAndIdNot(testcaseUiNewDto.getName(), testcaseUiNewDto.getProjectId(), testcaseUiNewDto.getId());
        if (byNameAndProjectIdAndIdNot.size() > 0) {
            throw new IllegalArgumentException("用例【" + testcaseUiNewDto.getName() + "】已存在");
        }
        if (tUiTestcase == null) {
            throw new IllegalArgumentException("用例【" + testcaseUiNewDto.getName() + "】已经不存在");
        } else {
            if (tUiTestcase.getCaseType() == 1 && testcaseUiNewDto.getCaseType() == 2) {
                List<TUiSuiteCase> byCaseId = tUiSuiteCaseMapper.findByCaseId(tUiTestcase.getId());
                if (byCaseId != null && byCaseId.size() > 0) {
                    throw new IllegalArgumentException("用例【" + testcaseUiNewDto.getName() + "】已经被用例集引用，不能转业务");
                }
            }
        }
        List<TUiTestcaseStepEditForm> testSteps = testcaseUiNewDto.getTestSteps();
        if (testcaseUiNewDto.getCaseType() == 2) {
            TUiTestcaseStep uiAction12 = testSteps.stream().filter(item -> item.getActionType().equals("uiAction12")).findFirst().orElse(null);
            if (uiAction12 != null) {
                throw new IllegalArgumentException("业务步骤中不能使用业务关键字，请检查");
            }
        }
        testcaseUiNewDto.setUpdateBy(UserUtil.getLoginUser().getUsername());
        tUiTestcaseMapper.updateByPrimaryKey(testcaseUiNewDto);
        List<TUiTestcaseStep> list = new ArrayList<>();
        testSteps.forEach(o->{
            TUiTestcaseStep tUiTestcaseStep = new TUiTestcaseStep();
            BeanUtils.copyBeanProp(tUiTestcaseStep,o);
            tUiTestcaseStep.setTestcaseId(testcaseUiNewDto.getId());
            list.add(tUiTestcaseStep);
        });
        tUiTestcaseStepService.savaStep(list);
        return testcaseUiNewDto;
    }

    @Override
    public List<UiTestcaseDto> selectDtoBySuiteId(Long id) {
        return tUiTestcaseDtoMapper.selectDtoBySuiteId(id);
    }

    @Override
    public Long countBySuiteId(Long suiteId) {
        return tUiSuiteCaseMapper.countBySuiteId(suiteId);
    }

    @Override
    public UiTestcaseDto selectByDtoByPrimaryKeyAndCaseType(Long id, Integer caseType) {
        return tUiTestcaseDtoMapper.selectByDtoByPrimaryKeyAndCaseType(id, caseType);
    }

    @Override
    public List<TUiTestcase> findByCaseTypeAndProjectId(Long caseType, Long projectId, String username) {
        return tUiTestcaseMapper.findByCaseTypeAndProjectId(caseType, projectId,username);
    }

    @Override
    public TUiTestcase businesstoCase(Long id) {
        TUiTestcase tUiTestcase = tUiTestcaseMapper.selectByPrimaryKey(id);
        if (tUiTestcase == null) {
            throw new IllegalArgumentException("该用例已删除");
        }
        List<TUiTestcaseStep> uiAction12 = stepUiNewMapper.findByActionTypeAndElementId("uiAction12", id);
        if (CollectionUtils.isEmpty(uiAction12)) {
            //没有被引用直接转
            tUiTestcase.setCaseType(1L);
            tUiTestcaseMapper.updateByPrimaryKey(tUiTestcase);
            return tUiTestcase;
        } else {
            //如果被引用复制
            TUiTestcase tUiTestcase1 = copyCaseById(id, 1L);
            tUiTestcase.setRemark("xxxx");
            return tUiTestcase1;
        }
    }

    @Override
    public List<TUiTestcase> selectBetweenTimeCases(Date startOfDay, Long projectId, String username) {
        Map<String,Object> map = Maps.newHashMap();
        map.put("startOfDay",startOfDay);
        map.put("projectId",projectId);
        map.put("createBy",username);
        return tUiTestcaseMapper.selectBetweenTimeCases(map);
    }


    @Override
    @Transactional
    public TUiTestcase copyCaseById(Long id) {
        return copyCaseById(id, 1L);
    }

    private TUiTestcase copyCaseById(Long id, Long type) {
        TUiTestcase tUiTestcase = tUiTestcaseMapper.selectByPrimaryKey(id);
        if (tUiTestcase == null) {
            throw new IllegalArgumentException("该用例已删除");
        }
        String newName = generateNewCaseName(tUiTestcase.getProjectId(), tUiTestcase.getCaseType(), tUiTestcase.getName());
        tUiTestcase.setName(newName);
        tUiTestcase.setCreateBy(UserUtil.getLoginUser().getUsername());
        tUiTestcase.setCaseType(type);
        tUiTestcaseMapper.insertSelective(tUiTestcase);
        List<TUiTestcaseStep> stepUiNews = stepUiNewMapper.findByTestcaseId(id);
        if (CollectionUtil.isNotEmpty(stepUiNews)) {
            for (TUiTestcaseStep stepUiNew : stepUiNews) {
                stepUiNew.setId(null);
                stepUiNew.setTestcaseId(tUiTestcase.getId());
            }
            stepUiNewMapper.insertList(stepUiNews);
        }
        return tUiTestcase;
    }

    private String generateNewCaseName(Long projectId, Long type, String name) {
        int i = 1;
        while (true) {
            name = name + "_temp";
            List<TUiTestcase> byProjectIdAndPageName = tUiTestcaseMapper.findByProjectIdAndCaseTypeAndName(projectId, type, name);
            if (CollectionUtil.isEmpty(byProjectIdAndPageName)) {
                return name;
            }
            i++;
            if (i >= 10) {
                return name + UUIDUtil.getUUID();
            }
        }
    }
}








