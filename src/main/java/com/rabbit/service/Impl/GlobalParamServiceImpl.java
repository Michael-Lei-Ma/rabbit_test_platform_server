package com.rabbit.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.GlobalQueryForm;
import com.rabbit.model.TEnvDto;
import com.rabbit.model.po.GlobalVar;
import com.rabbit.service.TEnvService;
import com.rabbit.utils.Convert;
import com.rabbit.utils.MyStringUtils;
import com.rabbit.utils.UserUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.GlobalParamMapper;
import com.rabbit.model.GlobalParam;
import com.rabbit.service.GlobalParamService;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class GlobalParamServiceImpl implements GlobalParamService {

    @Resource
    private GlobalParamMapper globalParamMapper;

    @Resource
    private TEnvService tEnvService;

    @Override
    public int deleteByPrimaryKey(Long id) {
        return globalParamMapper.deleteByPrimaryKey(id);
    }

    @Override
    public int insertSelective(GlobalParam record) {
        record.setCreateBy(UserUtil.getLoginUser().getUsername());
        buildAddOrEditDto(record);
        return globalParamMapper.insertSelective(record);
    }

    /**
     * 处理新增和修改实体
     * @param record
     * @return
     */
    private GlobalParam buildAddOrEditDto(GlobalParam record){
        if (record.getEnvVars().size() > 0){
            List<GlobalVar> list = record.getEnvVars().stream().filter(o->o.getEnvId()!=-1L).collect(Collectors.toList());
            List<GlobalVar> defaultParam = record.getEnvVars().stream().filter(o->o.getEnvId()==-1L).collect(Collectors.toList());
            record.setEnvVars(list);
            record.setParamValue(defaultParam.get(0).getValue());
        }
        return record;
    }
    @Override
    public GlobalParam selectByPrimaryKey(Long id) {
        return globalParamMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(GlobalParam record) {
        record.setUpdateBy(UserUtil.getLoginUser().getUsername());
        buildAddOrEditDto(record);
        return globalParamMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(GlobalParam record) {
        return globalParamMapper.updateByPrimaryKey(record);
    }

    @Override
    public PageInfo<GlobalParam> findByAllwithPage(int page, int pageSize, GlobalParam globalParam) {
        PageHelper.startPage(page, pageSize);
        List<GlobalParam> list = buildGlobalParamList(globalParam);
        return new PageInfo<>(list);
    }

    private List<GlobalParam> buildGlobalParamList(GlobalParam globalParam){
        List<GlobalParam> list = globalParamMapper.findByAll(globalParam);
        list.forEach(o->{
            GlobalVar var = new GlobalVar();
            var.setEnvId(-1L);
            var.setName("默认环境(本机)");
            var.setKey(o.getParamName());
            var.setValue(o.getParamValue());
            o.getEnvVars().stream().forEach(globalVar -> {
                TEnvDto tEnv = new TEnvDto();
                tEnv.setProjectId(globalParam.getProjectId());
                tEnv.setId(globalVar.getEnvId());
                TEnvDto tEnvDto = tEnvService.selectByPrimaryKeyAndProject(tEnv);
//                String envDomain = globalVar.getName();
//                if (tEnvDto.getDomain() != null){
//                    envDomain =  StringUtils.join(tEnvDto.getName(),"(", JSON.toJSONString(tEnvDto.getDomain()),")");
//                }
                globalVar.setName(globalVar.getName());
            });
            LinkedList<GlobalVar> linkedList = new LinkedList<>(o.getEnvVars());
            linkedList.add(0,var);
            o.setEnvVars(linkedList);
        });
        return list;
    }
    @Override
    public List<GlobalParam> findByParamNameAndProjectIdAndType(String paramName, Long projectId, Integer type) {
        return globalParamMapper.findByParamNameAndProjectIdAndType(paramName, projectId, type);
    }

    @Override
    public List<GlobalParam> findByParamNameAndProjectIdAndTypeAndIdNot(String paramName, Long projectId, Integer type, Long notId) {
        return globalParamMapper.findByParamNameAndProjectIdAndTypeAndIdNot(paramName, projectId, type, notId);
    }

    @Override
    public int insert(GlobalParam record) {
        return globalParamMapper.insert(record);
    }

    @Override
    public Map<String, Object> findByProjectIdAndTypeAndEnvId(Long projectId, Integer type, Long envId) {
        Map<String, Object> vars = new ConcurrentHashMap<String, Object>();
        List<GlobalParam> globalParams = globalParamMapper.findByProjectIdAndType(projectId, type);
        for (GlobalParam globalParam : globalParams) {
            List<GlobalVar> envVars = globalParam.getEnvVars();
            if (envVars != null) {
                GlobalVar globalVar = envVars.stream().filter(ev -> ev.getEnvId() == envId).findFirst().orElse(null);
                if (globalVar != null) {
                    globalParam.setParamValue(globalVar.getValue());
                }
            }
            if (globalParam.getParamType().equals(2)) {
                try {
                    vars.put(globalParam.getParamName(), Convert.toDouble(globalParam.getParamValue(), 0D));
                } catch (Exception e) {
                    vars.put(globalParam.getParamName(), null);
                }
            } else if (globalParam.getParamType().equals(3)) {
                try {
                    if (globalParam.getParamValue().toLowerCase().equals("true")) {
                        vars.put(globalParam.getParamName(), true);
                    } else {
                        vars.put(globalParam.getParamName(), false);
                    }
                } catch (Exception e) {
                    vars.put(globalParam.getParamName(), null);
                }
            } else {
                vars.put(globalParam.getParamName(), globalParam.getParamValue());
            }
        }
        return vars;
    }

    /**
     * 验证参数合规性
     * @param param
     * @param value
     * @return
     */
    public Boolean validParamAndValue(int param,String value){
        switch (param){
            case 1:
                return true;
            case 2:
                return MyStringUtils.isNum(value);
            case 3:
                return MyStringUtils.isBoolean(value);
        }
        return false;
    }

    @Override
    public List<GlobalParam> listByProjectAndEnvId(GlobalQueryForm form) {

        //所有环境列表
        List<GlobalParam> list = buildGlobalParamList(form);
        list.forEach(o->{
            //过滤选中的环境
            o.setEnvVars(o.getEnvVars().stream().filter(envParam->envParam.getEnvId().equals(form.getEnvId())).collect(Collectors.toList()));
        });
        return list;
    }
}






