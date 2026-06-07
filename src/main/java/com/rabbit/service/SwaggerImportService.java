package com.rabbit.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface SwaggerImportService {
    void swaggerJsonImport(String jsonHtml,Long projectId) throws IOException;

    void swaggerFileImport(MultipartFile file, Long projectId) throws IOException;
}
