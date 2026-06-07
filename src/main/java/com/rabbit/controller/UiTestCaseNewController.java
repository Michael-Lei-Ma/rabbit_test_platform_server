package com.rabbit.controller;

import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.rabbit.dto.ui.UiTestcaseEditForm;
import com.rabbit.dto.ui.UiTestcaseSaveForm;
import com.rabbit.model.ErrorInfo;
import com.rabbit.model.ResponseInfo;
import com.rabbit.model.TUiTestcase;
import com.rabbit.service.TUiTestcaseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;


/**
 * 用例相关接口
 */
@RestController
@RequestMapping("/uiTestCaseNew")
@Api(tags = "UI-用例管理相关接口")
public class UiTestCaseNewController {

    @Autowired
    private TUiTestcaseService testcaseUiService;

    @GetMapping("/listPage")
    @ApiOperation(value = "获取分页用例列表")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchData", defaultValue = "{\"name\":\"\",\"remark\":\"\"," +
                                            "\"projectId\":1,\"flags\":\"\",\"caseType\":1}") String serchData) {
        JSONObject jsonObject = JSONObject.parseObject(serchData);
        TUiTestcase testcaseUi = JSONObject.toJavaObject(jsonObject, TUiTestcase.class);
        PageInfo pageInfo = testcaseUiService.findByAllwithPage(pageNum, pageSize, testcaseUi);
        return new ResponseInfo(true, pageInfo);
    }

    @Deprecated
    @GetMapping("/allBusiness/{id}")
    @ApiOperation(value = "通过项目id查询用例")
    public ResponseInfo getList1(@PathVariable Long id) {
        return new ResponseInfo(true, testcaseUiService.findByCaseTypeAndProjectId(2L, id,null));
    }

    @GetMapping("/allBusiness")
    @ApiOperation(value = "通过项目id查询用例")
    public ResponseInfo getList(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, testcaseUiService.findByCaseTypeAndProjectId(2L, id,null));
    }

    @PostMapping("/add")
    @ApiOperation(value = "新增用例")
    public ResponseInfo savaProject(@RequestBody @Valid UiTestcaseSaveForm testcaseUi) {
        TUiTestcase add = testcaseUiService.add(testcaseUi);
        return new ResponseInfo(true, add);
    }

    @PostMapping("/edit")
    @ApiOperation(value = "修改用例")
    public ResponseInfo editProject(@RequestBody @Valid UiTestcaseEditForm testcaseUi) {
        if (testcaseUi.getTestSteps().size() == 0) {
            return new ResponseInfo(false, new ErrorInfo(20, "用例步骤不能为空"));
        }
        testcaseUiService.edit(testcaseUi);
        return new ResponseInfo(true, testcaseUi);
    }

    @Deprecated
    @PostMapping("/remove")
    public ResponseInfo delProject(@RequestBody TUiTestcase testcaseUi) {
        testcaseUiService.deleteByPrimaryKey(testcaseUi.getId());
        return new ResponseInfo(true, "删除用例成功");
    }

    @PostMapping("/del")
    @ApiOperation(value = "删除用例")
    public ResponseInfo delProject(@RequestParam (value = "id") Long id) {
        testcaseUiService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除用例成功");
    }

    @Deprecated
    @GetMapping("/{id}")
    @ApiOperation(value = "根据id查询用例")
    public ResponseInfo getById1(@PathVariable Long id) {
        return new ResponseInfo(true, testcaseUiService.selectByDtoByPrimaryKeyAndCaseType(id, 1));
    }

    @GetMapping("/selectOne")
    @ApiOperation(value = "根据id查询用例")
    public ResponseInfo getById(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, testcaseUiService.selectByDtoByPrimaryKeyAndCaseType(id, 1));
    }

    @Deprecated
    @GetMapping("/business/{id}")
    @ApiOperation(value = "根据id查询业务")
    public ResponseInfo getBusinessById(@PathVariable Long id) {
        return new ResponseInfo(true, testcaseUiService.selectByDtoByPrimaryKeyAndCaseType(id, 2));
    }

    @GetMapping("/business")
    @ApiOperation(value = "根据id查询业务")
    public ResponseInfo getBusiness(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, testcaseUiService.selectByDtoByPrimaryKeyAndCaseType(id, 2));
    }

    @Deprecated
    @GetMapping("/copyCaseById/{id}")
    @ApiOperation(value = "通过id复制页面")
    public ResponseInfo copyCaseById1(@PathVariable Long id) {
        testcaseUiService.copyCaseById(id);
        return new ResponseInfo(true, "复制成功");
    }

    @GetMapping("/copyCaseById")
    @ApiOperation(value = "通过id复制页面")
    public ResponseInfo copyCaseById(@RequestParam(value = "id") Long id) {
        testcaseUiService.copyCaseById(id);
        return new ResponseInfo(true, "复制成功");
    }

    @Deprecated
    @GetMapping("/businessToCase/{id}")
    @ApiOperation(value = "业务转用例")
    public ResponseInfo businesstoCase1(@PathVariable Long id) {
        return new ResponseInfo(true, testcaseUiService.businesstoCase(id));
    }

    @GetMapping("/businessToCase")
    @ApiOperation(value = "业务转用例")
    public ResponseInfo businesstoCase(@RequestParam(value = "id") Long id) {
        return new ResponseInfo(true, testcaseUiService.businesstoCase(id));
    }
}
