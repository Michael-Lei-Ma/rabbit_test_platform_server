package com.rabbit.controller;

import com.github.pagehelper.PageInfo;
import com.rabbit.dao.TFileInfoMapper;
import com.rabbit.dto.sys.FileQueryForm;
import com.rabbit.model.ErrorInfo;
import com.rabbit.model.ResponseInfo;
import com.rabbit.model.TFileInfo;
import com.rabbit.service.TFileInfoService;
import com.rabbit.utils.FastJSONHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;

/**
 * 上传相关接口
 */
@Slf4j
@RestController
@RequestMapping("/file")
@Api(tags = "文件管理相关接口")
public class FileController {

    @Autowired
    private TFileInfoService fileInfoService;
    @Autowired
    private TFileInfoMapper fileInfoMapper;

    @PostMapping(value = "/upload", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    @ApiOperation(value = "上传文件")
    public ResponseInfo uploadQusImages(@RequestParam("files") MultipartFile[] files,
                                        @RequestParam(value = "fileInfo",
                                                defaultValue = "{\"name\":\"22222\",\"sourceType\":2,\"sourceId\":75,\"projectId\":1}") String fileInfo) throws Exception {
        TFileInfo deserialize = FastJSONHelper.deserialize(fileInfo, TFileInfo.class);
        List<TFileInfo> bySourceTypeAndSourceIdAndName = fileInfoMapper.findBySourceTypeAndSourceIdAndName(deserialize.getSourceType(), deserialize.getSourceId(), deserialize.getName());
        if (bySourceTypeAndSourceIdAndName.size() > 0) {
            return new ResponseInfo(false,  new ErrorInfo(650, "上传的文件名已存在"));
        }
        fileInfoService.saveFile(files,deserialize);
        return new ResponseInfo(true,"上传成功");
    }

    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum, @RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "serchData") String serchData) {
        TFileInfo fileInfo = FastJSONHelper.deserialize(serchData, TFileInfo.class);
        PageInfo pageInfo = fileInfoService.findByAllwithPage(pageNum, pageSize, fileInfo);
        return new ResponseInfo(true, pageInfo);
    }

    @PostMapping("/list")
    @ApiOperation(value = "获取列表")
    public ResponseInfo getList(@RequestBody @Valid FileQueryForm fileInfo) {
        return new ResponseInfo(true, fileInfoService.findByAll(fileInfo));
    }

    @Deprecated
    @DeleteMapping("/{id}")
    @ApiOperation(value = "删除文件")
    public ResponseInfo listByProjectId(@PathVariable long id) {
        return new ResponseInfo(true, fileInfoService.deleteByPrimaryKey(id));
    }

    @PostMapping("/remove")
    @ApiOperation(value = "删除文件")
    public ResponseInfo listByProjectId(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, fileInfoService.deleteByPrimaryKey(id));
    }

    @PostMapping("/download")
    @ApiOperation("下载文件")
    public ResponseInfo downLoadFile(@RequestParam(value = "id") Long id){
        fileInfoService.downLoadFileById(id);
        return new ResponseInfo(true, "下载成功");
    }
}
