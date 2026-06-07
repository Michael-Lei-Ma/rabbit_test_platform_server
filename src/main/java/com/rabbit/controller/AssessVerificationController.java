package com.rabbit.controller;

import com.rabbit.dto.RepaymentDateCompareForm;
import com.rabbit.model.ResponseInfo;
import com.rabbit.service.AssessVerificationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Slf4j
@RestController
@RequestMapping("/assess")
@Api(tags = "考核核对相关接口")
public class AssessVerificationController {

    @Resource
    private AssessVerificationService assessVerificationService;

    @PostMapping("/cbcRepaymentDateCompare")
    @ApiOperation(value = "CBC对比考核库和业务库数据")
    public ResponseInfo getCBCRepaymentDateCompareCount(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.getCBCRepaymentDateCompare(form.getYear(),form.getMonth());
    }
    @PostMapping("/cbeRepaymentDateCompare")
    @ApiOperation(value = "CBE对比考核库和业务库数据")
    public ResponseInfo getCBERepaymentDateCompareCount(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.getCBERepaymentDateCompare(form.getYear(),form.getMonth());
    }
    @PostMapping("/antRepaymentDateCompare")
    @ApiOperation(value = "蚂蚁对比考核库和业务库数据")
    public ResponseInfo getANTRepaymentDateCompareCount(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.getANTRepaymentDateCompare(form.getYear(),form.getMonth());
    }
    @PostMapping("/saveRepaymentScore")
    @ApiOperation(value = "存储分值数据")
    public ResponseInfo saveRepaymentScore(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.saveRepaymentScore(form.getYear(),form.getMonth(),form.getBusinessId());
    }
    @PostMapping("/saveRepaymentTotal")
    @ApiOperation(value = "存储还款条目数")
    public ResponseInfo saveRepaymentTotal(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.saveRepaymentTotal(form.getYear(),form.getMonth(),form.getBusinessId());
    }
    @PostMapping("/saveUserCount")
    @ApiOperation(value = "存储花名册数据")
    public ResponseInfo saveUserCount(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.saveUserCount(form.getYear(),form.getMonth(),form.getBusinessId());
    }
    @PostMapping("/repaymentSumScore")
    @ApiOperation(value = "还款分值差异汇总")
    public ResponseInfo repaymentSumScore(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.repaymentSumScore(form.getYear(),form.getMonth(),form.getBusinessId(),form.getOrgRoleId());
    }

    @PostMapping("/repaymentDiffScoreDetail")
    @ApiOperation(value = "还款分值明细弹框")
    public ResponseInfo repaymentDiffScoreDetail(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.repaymentDiffScoreDetail(form.getYear(),form.getMonth(),form.getBusinessId(),
                form.getOrgRoleId(),form.getUserId(),form.getGroupId());
    }

    @PostMapping("/repaymentAdjustDiffScoreDetail")
    @ApiOperation(value = "还款调整分值明细弹框")
    public ResponseInfo repaymentAdjustDiffScoreDetail(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.repaymentAdjustDiffScoreDetail(form.getYear(),form.getMonth(),form.getBusinessId(),
                form.getOrgRoleId(),form.getUserId(),form.getGroupId());
    }

    @PostMapping("/repaymentDiffExport")
    @ApiOperation(value = "还款分值明细弹框")
    public ResponseInfo repaymentDiffExport(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.repaymentDiffExport(form.getYear(),form.getMonth(),form.getBusinessId(),
                form.getOrgRoleId(),form.getUserId(),form.getGroupId());
    }

    @PostMapping("/repaymentAdjustDiffExport")
    @ApiOperation(value = "还款调整明细弹框")
    public ResponseInfo repaymentAdjustDiffExport(@RequestBody RepaymentDateCompareForm form){
        return assessVerificationService.repaymentAdjustDiffExport(form.getYear(),form.getMonth(),form.getBusinessId(),
                form.getOrgRoleId(),form.getUserId(),form.getGroupId());
    }
}
