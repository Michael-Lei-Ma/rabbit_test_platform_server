package com.rabbit.controller;

import com.rabbit.model.ResponseInfo;
import com.rabbit.service.SwaggerImportService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;
import java.io.IOException;

@Slf4j
@RestController
@RequestMapping("/swagger")
@Api(tags = "swagger导入相关接口")
public class SwaggerImportController {

    @Resource
    private SwaggerImportService swaggerImportService;

    @PostMapping("/importHtml")
    @ApiOperation(value = "导入swagger")
    public ResponseInfo importHtml(@RequestParam(value = "url") String jsonUrl,
                                   @RequestParam(value = "projectId") @NotNull Long projectId) throws IOException {
        swaggerImportService.swaggerJsonImport(jsonUrl,projectId);
        return new ResponseInfo(true, "导入接口成功");
    }

    @PostMapping("/importFile")
    @ApiOperation(value = "导入swagger文件")
    public ResponseInfo importFile(@RequestParam(value = "file") MultipartFile file,
                                   @RequestParam(value = "projectId") @NotNull Long projectId) throws IOException {
        swaggerImportService.swaggerFileImport(file,projectId);
        return new ResponseInfo(true, "导入接口成功");
    }

}
