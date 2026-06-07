package com.rabbit.service;

import com.github.pagehelper.PageInfo;
import com.rabbit.model.TFileInfo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface TFileInfoService {


    int deleteByPrimaryKey(Long id);

    int deleteBySourceTypeAndSourceId(Integer sourceType, Long sourceId);

    TFileInfo selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TFileInfo record);

    int updateByPrimaryKey(TFileInfo record);

    int insert(TFileInfo record);

    int insertSelective(TFileInfo record);

    PageInfo<TFileInfo> findByAllwithPage(int page, int pageSize, TFileInfo tFileInfo);

    List<TFileInfo> findByAll(TFileInfo tFileInfo);

    String getAbsolutePath(int sourceType, Long sourceId, String fileName);

    void saveFile(MultipartFile[] file,TFileInfo tFileInfo) throws Exception;

    void downLoadFileById(Long id);
}





