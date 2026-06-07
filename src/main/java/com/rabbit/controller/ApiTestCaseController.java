package com.rabbit.controller;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.ApiTestcaseStepDto;
import com.rabbit.dto.TApiTestcaseResultDto;
import com.rabbit.dto.ApiTestcaseDto;
import com.rabbit.dto.api.ApiCopyStepForm;
import com.rabbit.model.*;
import com.rabbit.service.TApiTestcaseStepService;
import com.rabbit.service.TApiTestcaseService;
import com.rabbit.utils.FastJSONHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collections;
import java.util.List;

@RestController
@Slf4j
@Api(tags = "api用例相关接口")
@RequestMapping("/apiTestCase")
public class ApiTestCaseController {

    @Autowired
    private TApiTestcaseService tApiTestcaseService;
    @Resource
    private TApiTestcaseStepService stepApiService;

    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页带参列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchData",
                                            defaultValue = "{\"name\":\"\",\"remark\":\"\",\"flags\":\"\",\"projectId\":1,\"caseType\":1}") String serchData) {
        TApiTestcase testcaseApi = FastJSONHelper.deserialize(serchData, TApiTestcase.class);
        PageInfo pageInfo = tApiTestcaseService.findByAllwithPage(pageNum, pageSize, testcaseApi);
        return new ResponseInfo(true, pageInfo);
    }

    @Deprecated
    @GetMapping("/allBusiness/{id}")
    @ApiOperation(value = "获取所有业务")
    public ResponseInfo getList1(@PathVariable Long id) {
        return new ResponseInfo(true, tApiTestcaseService.findByCaseTypeAndProjectId(2, id,null));
    }

    @GetMapping("/allBusiness")
    @ApiOperation(value = "获取所有业务")
    public ResponseInfo getList(@RequestParam (value = "projectId") Long projectId) {
        return new ResponseInfo(true, tApiTestcaseService.findByCaseTypeAndProjectId(2, projectId,null));
    }

    @PostMapping("/addApiToCase")
    @ApiOperation(value = "新增api用例步骤")
    public ResponseInfo addApiToCase(@RequestBody List<TApiTestcaseStep> stepApiList) {
        stepApiService.insertApis(stepApiList);
        return new ResponseInfo(true, "新增api到用例成功");
    }

    @PostMapping("/add")
    @ApiOperation(value = "新增用例")
    public ResponseInfo savaProject(@RequestBody @Valid ApiTestcaseDto testcaseApi) {
        tApiTestcaseService.add(testcaseApi);
        return new ResponseInfo(true, testcaseApi);
    }

    @PostMapping("/edit")
    @ApiOperation(value = "编辑用例")
    public ResponseInfo edit(@RequestBody @Valid ApiTestcaseDto testcaseApi) {
        if (testcaseApi.getTestSteps().size() == 0) {
            return new ResponseInfo(false, new ErrorInfo(20, "用例步骤不能为空"));
        }
        tApiTestcaseService.edit(testcaseApi);
        return new ResponseInfo(true, "修改用例成功");
    }

    @PostMapping("/editStep")
    @ApiOperation(value = "编辑用例步骤")
    public ResponseInfo editStep(@RequestBody ApiTestcaseStepDto stepApiDto) {
        stepApiService.saveSingleSteps(stepApiDto);
        return new ResponseInfo(true, "修改用例步骤成功");
    }

    @Deprecated
    @PutMapping("/edit")
    public ResponseInfo editProject(@RequestBody @Valid ApiTestcaseDto testcaseApi) {
        if (testcaseApi.getTestSteps().size() == 0) {
            return new ResponseInfo(false, new ErrorInfo(20, "用例步骤不能为空"));
        }
        tApiTestcaseService.edit(testcaseApi);
        return new ResponseInfo(true, "修改用例成功");
    }

    @Deprecated
    @PostMapping("/remove")
    @ApiOperation(value = "删除用例")
    public ResponseInfo delProject(@RequestBody TApiTestcase testcaseApi) {
        tApiTestcaseService.deleteByPrimaryKey(testcaseApi.getId());
        return new ResponseInfo(true, "删除用例成功");
    }

    @PostMapping("/del")
    @ApiOperation(value = "删除用例")
    public ResponseInfo del(@RequestParam(value = "id") Long id) {
        tApiTestcaseService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除用例成功");
    }

    @PostMapping("/copy")
    @ApiOperation(value = "删除用例")
    public ResponseInfo copy(@RequestParam(value = "id") Long id) {
        tApiTestcaseService.copyByPrimaryKey(id);
        return new ResponseInfo(true, "删除用例成功");
    }

    @Deprecated
    @PostMapping("/removeStep")
    public ResponseInfo delProject(@RequestBody TApiTestcaseStep stepApi) {
        stepApiService.deleteByPrimaryKey(stepApi.getId());
        return new ResponseInfo(true, "删除步骤成功");
    }

    @PostMapping("/delStep")
    @ApiOperation(value = "删除步骤")
    public ResponseInfo delProject(@RequestParam(value = "id") Long id) {
        stepApiService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除步骤成功");
    }

    @GetMapping("/detail")
    @ApiOperation(value = "获取单条用例")
    public ResponseInfo getDetail(@RequestParam(value = "id") String id) {
        return new ResponseInfo(true, tApiTestcaseService.selectDtoByIdAndCaseType(Long.valueOf(id), 1));
    }
    @Deprecated
    @GetMapping("/{id}")
    public ResponseInfo getById(@PathVariable Long id) {
        return new ResponseInfo(true, tApiTestcaseService.selectDtoByIdAndCaseType(id, 1));
    }

    @GetMapping("/steps/{id}")
    @ApiOperation(value = "获取单条用例步骤")
    public ResponseInfo getByCaseId(@PathVariable Long id) {
        return new ResponseInfo(true, stepApiService.findDtoByTestcaseId(id));
    }


    @Deprecated
    @GetMapping("/business/{id}")
    @ApiOperation(value = "获取单条业务用例")
    public ResponseInfo getBusinessById1(@PathVariable Long id) {
        return new ResponseInfo(true, tApiTestcaseService.selectDtoByIdAndCaseType(id, 2));
    }


    @GetMapping("/business")
    @ApiOperation(value = "获取单条业务用例")
    public ResponseInfo getBusinessById(@RequestParam (value = "id") Long id) {
        return new ResponseInfo(true, tApiTestcaseService.selectDtoByIdAndCaseType(id, 2));
    }

    @PostMapping("/copyStep")
    @ApiOperation(value = "复制单条测试步骤")
    public ResponseInfo copyStep(@RequestBody @Valid ApiCopyStepForm stepApi) {
        stepApiService.copyStep(stepApi);
        return new ResponseInfo(true, "复制步骤成功");
    }


    @PostMapping("/debug")
    @ApiOperation(value = "debug用例")
    public ResponseInfo debug(@RequestBody ApiTestcaseDto testcaseApi) {
        try {
            TApiTestcaseResultDto apiCaseResultDto = tApiTestcaseService.excCase(testcaseApi);
            return new ResponseInfo(true, apiCaseResultDto);
        } catch (Exception e) {
            log.error("debug出错：", e);
            return new ResponseInfo(false, new ErrorInfo(12, e.getMessage()));
        }
    }
}
