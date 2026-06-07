package com.rabbit.service.Impl;

import com.rabbit.dto.UiTestcaseStepDto;
import com.rabbit.service.TUiTestcaseStepService;
import com.rabbit.utils.UserUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TUiTestcaseStepMapper;
import com.rabbit.model.TUiTestcaseStep;

import java.util.List;

@Slf4j
@Service
public class TUiTestcaseTestcaseStepServiceImpl implements TUiTestcaseStepService {

    @Resource
    private TUiTestcaseStepMapper tUiTestcaseStepMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return tUiTestcaseStepMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insert(TUiTestcaseStep record) {
        return tUiTestcaseStepMapper.insert(record);
    }

    @Override
    public int insertSelective(TUiTestcaseStep record) {
        return tUiTestcaseStepMapper.insertSelective(record);
    }

    @Override
    public TUiTestcaseStep selectByPrimaryKey(Long id) {
        return tUiTestcaseStepMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TUiTestcaseStep record) {
        return tUiTestcaseStepMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TUiTestcaseStep record) {
        return tUiTestcaseStepMapper.updateByPrimaryKey(record);
    }

    @Override
    public String savaStep(List<TUiTestcaseStep> uiTestStepList) {
        if (uiTestStepList.size() > 0) {
            List<TUiTestcaseStep> byTestcaseId = tUiTestcaseStepMapper.findByTestcaseId(uiTestStepList.get(0).getTestcaseId());
            for (TUiTestcaseStep stepUi : byTestcaseId) {
                boolean flag = false;
                for (TUiTestcaseStep uiTestStep : uiTestStepList) {
                    if (uiTestStep.getId() != null && stepUi.getId().equals(uiTestStep.getId())) {
                        //如果存在步骤id不为空且在数据库存在，就不需要删除
                        flag = true;
                        break;
                    }
                }
                if (!flag) {
                    tUiTestcaseStepMapper.deleteByPrimaryKey(stepUi.getId());
                }
            }
            Long sort = 0L;
            for (TUiTestcaseStep uiTestStep : uiTestStepList) {
                uiTestStep.setSort(sort);
                sort = sort + 1;
                if (uiTestStep.getId() == null) {
                    uiTestStep.setUpdateBy(UserUtil.getLoginUser().getUsername());
                    uiTestStep.setCreateBy(UserUtil.getLoginUser().getUsername());
                    tUiTestcaseStepMapper.insertSelective(uiTestStep);
                } else {
                    uiTestStep.setUpdateBy(UserUtil.getLoginUser().getUsername());
                    tUiTestcaseStepMapper.updateByPrimaryKey(uiTestStep);
                }
            }
        }
        return "保存用例步骤成功";
    }

    @Override
    public List<UiTestcaseStepDto> findDtoByTestcaseId(Long testcaseId) {
        return tUiTestcaseStepMapper.findDtoByTestcaseId(testcaseId);
    }

    @Override
    public List<TUiTestcaseStep> findStepByGroupPageIds(List<Long> pageIds, String username) {
        return tUiTestcaseStepMapper.findStepByGroupPageIds(pageIds,username);
    }
}

