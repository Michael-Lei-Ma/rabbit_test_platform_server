package com.rabbit.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.pub.TEnvSaveForm;
import com.rabbit.model.*;
import com.rabbit.service.TEnvService;
import com.rabbit.utils.UserUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/env")
@Api(tags = "公共配置-环境相关接口")
public class EnvController {

    @Autowired
    private TEnvService envService;

    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchData",
                                            defaultValue = "{\"name\":\"\"}") String serchData) {
        JSONObject jsonObject = JSONObject.parseObject(serchData);
        TEnvDto tEnv = JSONObject.toJavaObject(jsonObject, TEnvDto.class);
        PageInfo pageInfo = envService.findByAllwithPage(pageNum, pageSize, tEnv);
        return new ResponseInfo(true, pageInfo);
    }

    @GetMapping("/listByProjectId")
    @ApiOperation(value = "获取环境列表-不分页")
    public ResponseInfo listByProjectId(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, envService.findAll(id));
    }


    @PostMapping("/add")
    @ApiOperation(value = "新增")
    public ResponseInfo savaTEnv(@RequestBody @Valid TEnvSaveForm tEnv) {
        List<TEnv> tEnvs = envService.findByName(tEnv.getName());
        if (tEnvs.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "环境【" + tEnv.getName() + "】已存在"));
        }
        tEnv.setCreateBy(UserUtil.getLoginUser().getUsername());
        envService.insertSelective(tEnv);
        return new ResponseInfo(true, "保存环境成功");
    }

    @Deprecated
    @PutMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editTEnv1(@RequestBody TEnvSaveForm tEnv) {
        List<TEnv> tEnvs = envService.findByNameAndIdNot(tEnv.getName(), tEnv.getId());
        if (tEnvs.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "环境【" + tEnv.getName() + "】已存在"));
        }
        envService.updateByPrimaryKey(tEnv);
        return new ResponseInfo(true, "修改环境成功");
    }

    @PostMapping("/edit")
    @ApiOperation(value = "编辑")
    public ResponseInfo editTEnv(@RequestBody @Valid TEnvSaveForm tEnv) {
        List<TEnv> tEnvs = envService.findByNameAndIdNot(tEnv.getName(), tEnv.getId());
        if (tEnvs.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, "环境【" + tEnv.getName() + "】已存在"));
        }
        envService.updateByPrimaryKeySelective(tEnv);
        return new ResponseInfo(true, "修改环境成功");
    }

    @PostMapping("/remove")
    @ApiOperation(value = "删除")
    public ResponseInfo delTEnv(@RequestParam(value = "id") Long id) {
        envService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除环境成功");
    }
}
