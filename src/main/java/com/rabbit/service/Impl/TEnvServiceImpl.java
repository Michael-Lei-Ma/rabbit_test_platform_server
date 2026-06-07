package com.rabbit.service.Impl;

import com.alibaba.fastjson.JSON;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.dao.TProjectEnvMapper;
import com.rabbit.dto.pub.TEnvSaveForm;
import com.rabbit.model.TEnvDto;
import com.rabbit.model.TProjectEnv;
import com.rabbit.utils.DateUtils;
import com.rabbit.utils.UserUtil;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import com.rabbit.model.TEnv;
import com.rabbit.dao.TEnvMapper;
import com.rabbit.service.TEnvService;

import java.util.List;

@Service
public class TEnvServiceImpl implements TEnvService{

    @Resource
    private TEnvMapper tEnvMapper;

    @Resource
    private TProjectEnvMapper tProjectEnvMapper;

    @Override
    public int deleteByPrimaryKey(Long id) {
        tEnvMapper.deleteByPrimaryKey(id);
        TProjectEnv tProjectEnv = new TProjectEnv();
        tProjectEnv.setEnvId(id);
        return tProjectEnvMapper.deleteByEnvId(id);
    }

    @Override
    public int insert(TEnv record) {
        return tEnvMapper.insert(record);
    }

    @Override
    public int insertSelective(TEnvSaveForm record) {
        tEnvMapper.insertSelective(record);
        TProjectEnv tProjectEnv = new TProjectEnv();
        tProjectEnv.setDomain(JSON.toJSONString(record.getDomain()));
        tProjectEnv.setProjectId(record.getProjectId());
        tProjectEnv.setEnvId(record.getId());
        tProjectEnv.setCreateBy(UserUtil.getLoginUser().getUsername());
        tProjectEnv.setUpdateBy(UserUtil.getLoginUser().getUsername());
        return tProjectEnvMapper.addProjectEnvDomain(tProjectEnv);
    }

    @Override
    public TEnv selectByPrimaryKey(Long id) {
        return tEnvMapper.selectByPrimaryKey(id);
    }

    @Override
    public void updateByPrimaryKeySelective(TEnvSaveForm record) {
        tEnvMapper.updateByPrimaryKeySelective(record);
        TProjectEnv tProjectEnv;
        if (record.getProjectEnvId() == null){
            tProjectEnv = new TProjectEnv();
            tProjectEnv.setCreateBy(UserUtil.getLoginUser().getUsername());
            tProjectEnv.setCreateTime(DateUtils.now());
            tProjectEnv.setDomain(JSON.toJSONString(record.getDomain()));
            tProjectEnv.setProjectId(record.getProjectId());
            tProjectEnv.setEnvId(record.getId());
            tProjectEnvMapper.addProjectEnvDomain(tProjectEnv);
        }else {
            tProjectEnv = tProjectEnvMapper.selectByPrimaryKey(record.getProjectEnvId());
            tProjectEnv.setUpdateBy(UserUtil.getLoginUser().getUsername());
            tProjectEnv.setUpdateTime(DateUtils.now());
            tProjectEnv.setDomain(JSON.toJSONString(record.getDomain()));
            tProjectEnv.setProjectId(record.getProjectId());
            tProjectEnv.setEnvId(record.getId());
            tProjectEnvMapper.updateByPrimaryKeySelective(tProjectEnv);
        }
    }

    @Override
    public void updateByPrimaryKey(TEnvSaveForm record) {
        this.updateByPrimaryKeySelective(record);
    }
    @Override
    public PageInfo<TEnvDto> findByAllwithPage(int page, int pageSize, TEnvDto tEnv) {
        PageHelper.startPage(page, pageSize);
        return new PageInfo<>(tEnvMapper.findByAll(tEnv));
    }

    @Override
    public List<TEnvDto> findAll(Long projectId) {
        TEnvDto env = new TEnvDto();
        env.setProjectId(projectId);
        return tEnvMapper.findByAll(env);
    }

    @Override
    public List<TEnv> findByName(String name) {
        return tEnvMapper.findByName(name);
    }
    @Override
    public List<TEnv> findByNameAndIdNot(String name, Long notId) {
        return tEnvMapper.findByNameAndIdNot(name, notId);
    }

    @Override
    public TEnvDto selectByPrimaryKeyAndProject(TEnvDto tEnv) {
        return tEnvMapper.selectByPrimaryKeyAndProject(tEnv);
    }

    public List<TProjectEnv> selectTProjectEnvListByObj(Long envId,Long projectId){
        TProjectEnv tProjectEnv = new TProjectEnv();
        tProjectEnv.setEnvId(envId);
        tProjectEnv.setProjectId(projectId);
        List<TProjectEnv> tProjectEnvs = tProjectEnvMapper.selectByObj(tProjectEnv);
        return tProjectEnvs;
    }
}
