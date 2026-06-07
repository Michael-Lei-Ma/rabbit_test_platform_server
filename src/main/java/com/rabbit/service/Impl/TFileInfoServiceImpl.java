package com.rabbit.service.Impl;

import cn.com.icbf.framework.fastdfs.core.FastDfsTemplate;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.rabbit.config.RabbitConfig;
import com.rabbit.utils.UserUtil;
import com.rabbit.utils.file.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import com.rabbit.dao.TFileInfoMapper;
import com.rabbit.model.TFileInfo;
import com.rabbit.service.TFileInfoService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.List;

@Slf4j
@Service
public class TFileInfoServiceImpl implements TFileInfoService {

    @Resource
    private TFileInfoMapper tFileInfoMapper;

    @Resource
    private FastDfsTemplate fastDSFTemplate;

    @Value("${fdfs.domain:}")
    private String domain;

    @Override
    @Transactional
    public int deleteByPrimaryKey(Long id) {
        TFileInfo tFileInfo = selectByPrimaryKey(id);
        if (tFileInfo != null && StringUtils.isNotEmpty(tFileInfo.getPath())) {
            fastDSFTemplate.delete(tFileInfo.getPath());
        }
        return tFileInfoMapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional
    public int deleteBySourceTypeAndSourceId(Integer sourceType, Long sourceId) {
        FileUtils.delFile(new File(RabbitConfig.systemfile + sourceType + "/" + sourceId));
        return tFileInfoMapper.deleteBySourceTypeAndSourceId(sourceType, sourceId);
    }

    @Override
    public TFileInfo selectByPrimaryKey(Long id) {
        return tFileInfoMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(TFileInfo record) {
        return tFileInfoMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TFileInfo record) {
        return tFileInfoMapper.updateByPrimaryKey(record);
    }


    @Override
    public int insert(TFileInfo record) {
        return tFileInfoMapper.insert(record);
    }

    @Override
    public int insertSelective(TFileInfo record) {
        return tFileInfoMapper.insertSelective(record);
    }

    @Override
    public PageInfo<TFileInfo> findByAllwithPage(int page, int pageSize, TFileInfo tFileInfo) {
        PageHelper.startPage(page, pageSize);

        return new PageInfo<>(this.findByAll(tFileInfo));
    }

    @Override
    public List<TFileInfo> findByAll(TFileInfo tFileInfo) {
        List<TFileInfo> list = tFileInfoMapper.findByAll(tFileInfo);
        list.forEach(o->{
            o.setPath(o.getPath());
        });
        return list;
    }


    @Override
    public String getAbsolutePath(int sourceType, Long sourceId, String fileName) {
        TFileInfo tFileInfo = new TFileInfo();
        tFileInfo.setSourceType(sourceType);
        tFileInfo.setSourceId(sourceId);
        tFileInfo.setName(fileName);
        List<TFileInfo> byAll = findByAll(tFileInfo);
        if (byAll.size() > 0) {
            TFileInfo fileInfo = byAll.get(0);
            return domain +"/"+ fileInfo.getPath();
        } else {
            return null;
        }
    }

    @Override
    public void saveFile(MultipartFile[] file,TFileInfo fileInfo) throws Exception {
        for (MultipartFile multipartFile : file) {
            String path = fastDSFTemplate.upload(multipartFile);
            long size = multipartFile.getSize();
            String contentType = multipartFile.getContentType();
            String md5 = FileUtils.fileMd5(multipartFile.getInputStream());
            fileInfo.setMd5(md5);
            fileInfo.setContentType(contentType);
            fileInfo.setSize(size);
            fileInfo.setPath(path);
            fileInfo.setType(contentType.startsWith("image/") ? 1 : 0);
            fileInfo.setUpdateBy(UserUtil.getLoginUser().getUsername());
            fileInfo.setCreateBy(UserUtil.getLoginUser().getUsername());
            tFileInfoMapper.insert(fileInfo);
        }
    }

    @Override
    public void downLoadFileById(Long id) {
        TFileInfo tFileInfo = selectByPrimaryKey(id);
        if (tFileInfo == null || StringUtils.isEmpty(tFileInfo.getPath())) {
            throw new IllegalArgumentException("文件【" + tFileInfo.getName() + "】不存在");
        }
        fastDSFTemplate.download(tFileInfo.getPath());
    }


}





