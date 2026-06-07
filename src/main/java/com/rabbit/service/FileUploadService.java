package com.rabbit.service;

import com.rabbit.dto.ScreenshotToServerDto;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.InputStream;
import java.util.List;

public interface FileUploadService {
     ScreenshotToServerDto upload(String fileName, InputStream data);

     String uploadFile(MultipartFile file, HttpServletRequest request,String pathName);

     String saveExcel(String fileName, List<String> columnNames, List<String> columnCodes, List reDataList, Long userId);
}
