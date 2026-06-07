package com.rabbit.service.Impl;

import cn.com.icbf.framework.fastdfs.core.FastDfsTemplate;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.converters.longconverter.LongStringConverter;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.alibaba.excel.write.style.row.SimpleRowHeightStyleStrategy;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbit.config.RabbitConfig;
import com.rabbit.dto.ScreenshotToServerDto;
import com.rabbit.service.FileUploadService;
import com.rabbit.utils.DateUtils;
import com.rabbit.utils.UUIDUtil;
import com.rabbit.utils.excel.CellStyleStrategy;
import com.rabbit.utils.file.FileUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class FileUploadServiceImpl implements FileUploadService {

    @Autowired
    private FastDfsTemplate fastDfsTemplate;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Async
    @Override
    public ScreenshotToServerDto upload(String fileName,InputStream data) {

        String fullPath = RabbitConfig.profile + fileName;
        FileUtils.writeInputStream(fullPath, data);
        File uploadPath = new File(fullPath);
        ScreenshotToServerDto dto = new ScreenshotToServerDto();
        try {
            String filePath = fastDfsTemplate.upload(uploadPath);
            log.info("-----------上传成功-----------");
            log.info("文件地址================================================"+filePath);
            dto.setImagePath(filePath);
            FileUtils.deleteFile(fullPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return dto;
    }

    @Override
    public String uploadFile(MultipartFile file, HttpServletRequest request,String pathName) {
        if (file == null) {
            throw new IllegalArgumentException("文件不能为空");
        }

        String newFileName = UUIDUtil.getUUID() + "." + StringUtils.unqualify(file.getOriginalFilename());
        try {
//            file.transferTo(new File(new File(uploadImgPath).getAbsolutePath() + File.separator + newFileName));
            file.transferTo(new File(new File(pathName).getAbsolutePath() + File.separator + newFileName));
        } catch (IOException e) {
            log.error("transfer err", e);
            throw new IllegalArgumentException(e.getMessage());
        }

        String downloadURL = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/" + newFileName;
        return downloadURL;
    }


    /**
     * 到处excel
     * @param fileName
     * @param columnNames
     * @param columnCodes
     * @param reDataList
     * @param userId
     * @return
     */
    public String saveExcel(String fileName, List<String> columnNames, List<String> columnCodes, List reDataList, Long userId) {
        String tmpPath = System.getProperty("java.io.tmpdir") + File.separator;
        StringBuilder detailPathSb = new StringBuilder();
        detailPathSb.append(tmpPath).append(userId).append("-").append(System.currentTimeMillis()).append(ExcelTypeEnum.XLSX);
        File excelFile;
        ExcelWriter excelWriter = EasyExcel.write().excelType(ExcelTypeEnum.XLSX).file(detailPathSb.toString())
                .registerConverter(new LongStringConverter())
                .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                .registerWriteHandler(new CellStyleStrategy())
                .useDefaultStyle(false)
                .registerWriteHandler(new SimpleRowHeightStyleStrategy((short) 22, (short) 16)).build();
        String fileUrl;
        try {
            WriteSheet writeSheet = EasyExcel.writerSheet(0).sheetName("sheet1").head(head(columnNames)).build();
            List<List<Object>> dataList = dataList(columnCodes, objectMapper.convertValue(reDataList, JSONArray.class));
            excelWriter.write(dataList, writeSheet);
            excelWriter.finish();
            excelFile = new File(detailPathSb.toString());
            StringBuilder fileNameSb = new StringBuilder();
            fileNameSb.append(fileName).append(".xlsx");
            try (FileInputStream inputStream = new FileInputStream(excelFile)) {
                fileUrl = fastDfsTemplate.upload(inputStream, fileNameSb.toString());
            }
//            fileUrl = ConvertFastDfsDomain(fileUrl);
            fileUrl = fileUrl + "?filename=" + fileNameSb.toString();
//            LogUtil.logApplicationInfo("生成Excel文件-%s", fileUrl);
            excelFile.delete();
        } catch (Exception e) {
//            LogUtil.logApplicationError("生成Excel文件失败", e);
            throw new RuntimeException("生成Excel文件失败");
        }
        return fileUrl;
    }

    private List<List<String>> head(List<String> columnNames) {
        List<List<String>> list = new ArrayList<>();
        for (String head : columnNames) {
            List<String> headList = new ArrayList<>();
            headList.add(head);
            list.add(headList);
        }
        return list;
    }

    private List<List<Object>> dataList(List<String> columnCodes, JSONArray jsonArray) {
        List<List<Object>> dataList = new ArrayList<>();
        List<Object> list;
        for (Object object : jsonArray) {
            JSONObject map = (JSONObject) JSON.toJSON(object);
            list = new ArrayList<>();
            for (String columnCode : columnCodes) {
                Object o = map.get(columnCode);
                if (o != null) {
                    try {
                        String string = o.toString();
                        if (StringUtils.hasLength(string)) {
                            if (columnCode.equals("updatedTime") || columnCode.equals("createdTime")) {
                                Long a = (Long) o;
                                o = DateUtils.timestampToStr(a);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                list.add(o);
            }
            dataList.add(list);
        }
        return dataList;
    }
}
