package com.rabbit.service.Impl;

import cn.hutool.core.date.DateUtil;
import com.rabbit.common.constant.SystemConstants;
import com.rabbit.dao.asses.AssessUserCountFeeRateMapper;
import com.rabbit.dao.ioscar.CBCUserCountFeeRateMapper;
import com.rabbit.dto.asses.UserCountFeeRateDto;
import com.rabbit.dto.ioscar.BusinessGroupScoreDto;
import com.rabbit.dto.ioscar.V3UserManagerAdjustScoreDto;
import com.rabbit.dto.perf.PerfRepaymentDto;
import com.rabbit.service.UserCountFeeRateService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * @author zyy
 * @date 2023/7/11
 */
@Service
public class UserCountFeeRateServiceImpl implements UserCountFeeRateService {

    @Resource
    private AssessUserCountFeeRateMapper assessUserCountFeeRateMapper;

    @Resource
    private CBCUserCountFeeRateMapper cbcUserCountFeeRateMapper;

    /**
     * 查询折算比例表
     */
    public List<UserCountFeeRateDto> getAssessUserCountFeeRates() {
        return assessUserCountFeeRateMapper.selectList();
    }

    @Override
    public List<UserCountFeeRateDto> getBusUserCountFeeRates() {
        return cbcUserCountFeeRateMapper.selectList();
    }

    /**
     * 匹配折算比例
     */
    @Override
    public BigDecimal getObversionRate(BusinessGroupScoreDto businessGroupScoreDto, V3UserManagerAdjustScoreDto adjustScoreDto, List<UserCountFeeRateDto> userCountFeeRates) {
        // 折算比例 匹配不到默认1
        BigDecimal obversionRate = new BigDecimal("1");
        if (CollectionUtils.isEmpty(userCountFeeRates)) {
            return obversionRate;
        }
        String customerName;
        String provinceName;
        String accountAge;
        String internalAssessType;
        String serviceType;
        String productType;
        Date entrustDate;
        String branchBank;
        if (businessGroupScoreDto != null){
            customerName = businessGroupScoreDto.getCustomerName();//客户名称
            provinceName = businessGroupScoreDto.getProvinceName();//省份名称
            accountAge = businessGroupScoreDto.getAccountAge();//账龄段
            internalAssessType = businessGroupScoreDto.getInternalAssessType();//内部考核类型
            serviceType = businessGroupScoreDto.getServiceName();//服务类型
            productType = businessGroupScoreDto.getProductType();//产品类型名称
            entrustDate = businessGroupScoreDto.getEntrustDate();//委托日期
            branchBank = businessGroupScoreDto.getBranchBank();//分行
        }else {
            customerName = adjustScoreDto.getCustomerName();//客户名称
            provinceName = adjustScoreDto.getProvinceName();//省份名称
            accountAge = adjustScoreDto.getAccountAge();//账龄段
            internalAssessType = adjustScoreDto.getInternalAssessType();//内部考核类型
            serviceType = adjustScoreDto.getServiceName();//服务类型
            productType = adjustScoreDto.getProductType();//产品类型名称
            entrustDate = adjustScoreDto.getEntrustDate();//委托日期
            branchBank = adjustScoreDto.getBranchBank();//分行
        }

        if ("光大".equals(customerName) && "信用卡".equals(serviceType)
                && "山西省".equals(provinceName)
                && entrustDate != null && entrustDate.compareTo(DateUtil.parseDate("2022-06-01")) >= 0) {
            return obversionRate;
        }
        List<UserCountFeeRateDto> userCountFeeRateFilters = new ArrayList<>();
        for (UserCountFeeRateDto data : userCountFeeRates) {
            if ((!StringUtils.hasLength(data.getCustomerName()) || data.getCustomerName().equals(customerName))
                    && (!StringUtils.hasLength(data.getProvinceName()) || data.getProvinceName().equals(provinceName))
                    && (!StringUtils.hasLength(data.getHandName()) || data.getHandName().equals(accountAge))
                    && (!StringUtils.hasLength(data.getTaskTypeName()) || data.getTaskTypeName().equals(internalAssessType))
                    && (!StringUtils.hasLength(data.getServiceName()) || data.getServiceName().equals(serviceType))
                    && (!StringUtils.hasLength(data.getProTypeName()) || data.getProTypeName().equals(productType))
                    && checkEntrustDate(entrustDate, data)) {
                userCountFeeRateFilters.add(data);
            }
        }
        Optional<UserCountFeeRateDto> optional = userCountFeeRateFilters.stream()
                .filter(data -> StringUtils.hasLength(data.getBranchBank()) && data.getBranchBank().equals(branchBank))
                .findFirst();
        if (!optional.isPresent()) {
            optional = userCountFeeRateFilters.stream()
                    .filter(data -> !StringUtils.hasLength(data.getBranchBank()))
                    .findFirst();
        }
        return optional.map(UserCountFeeRateDto::getFeeRate).orElse(obversionRate);
    }

    /**
     * 匹配折算比例
     */
    @Override
    public BigDecimal getAssObversionRate(PerfRepaymentDto perfRepaymentDto, V3UserManagerAdjustScoreDto adjustScoreDto, List<UserCountFeeRateDto> userCountFeeRates) {
        // 折算比例 匹配不到默认1
        BigDecimal obversionRate = new BigDecimal("1");
        if (CollectionUtils.isEmpty(userCountFeeRates)) {
            return obversionRate;
        }
        String customerName;
        String provinceName;
        String accountAge;
        String internalAssessType;
        String serviceType;
        String productType;
        Date entrustDate;
        String branchBank;
        if (perfRepaymentDto != null){
            customerName = perfRepaymentDto.getCustomerName();//客户名称
            provinceName = perfRepaymentDto.getProvinceName();//省份名称
            accountAge = perfRepaymentDto.getAccountAge();//账龄段
            internalAssessType = perfRepaymentDto.getInternalAssessType();//内部考核类型
            serviceType = perfRepaymentDto.getServiceName();//服务类型
            productType = perfRepaymentDto.getProductType();//产品类型名称
            entrustDate = perfRepaymentDto.getEntrustDate();//委托日期
            branchBank = perfRepaymentDto.getBranchBank();//分行
        }else {
            customerName = adjustScoreDto.getCustomerName();//客户名称
            provinceName = adjustScoreDto.getProvinceName();//省份名称
            accountAge = adjustScoreDto.getAccountAge();//账龄段
            internalAssessType = adjustScoreDto.getInternalAssessType();//内部考核类型
            serviceType = adjustScoreDto.getServiceName();//服务类型
            productType = adjustScoreDto.getProductType();//产品类型名称
            entrustDate = adjustScoreDto.getEntrustDate();//委托日期
            branchBank = adjustScoreDto.getBranchBank();//分行
        }

        if ("光大".equals(customerName) && "信用卡".equals(serviceType)
                && "山西省".equals(provinceName)
                && entrustDate != null && entrustDate.compareTo(DateUtil.parseDate("2022-06-01")) >= 0) {
            return obversionRate;
        }
        List<UserCountFeeRateDto> userCountFeeRateFilters = new ArrayList<>();
        for (UserCountFeeRateDto data : userCountFeeRates) {
            if ((!StringUtils.hasLength(data.getCustomerName()) || data.getCustomerName().equals(customerName))
                    && (!StringUtils.hasLength(data.getProvinceName()) || data.getProvinceName().equals(provinceName))
                    && (!StringUtils.hasLength(data.getHandName()) || data.getHandName().equals(accountAge))
                    && (!StringUtils.hasLength(data.getTaskTypeName()) || data.getTaskTypeName().equals(internalAssessType))
                    && (!StringUtils.hasLength(data.getServiceName()) || data.getServiceName().equals(serviceType))
                    && (!StringUtils.hasLength(data.getProTypeName()) || data.getProTypeName().equals(productType))
                    && checkEntrustDate(entrustDate, data)) {
                    userCountFeeRateFilters.add(data);
            }
        }
        Optional<UserCountFeeRateDto> optional = userCountFeeRateFilters.stream()
                .filter(data -> StringUtils.hasLength(data.getBranchBank()) && data.getBranchBank().equals(branchBank))
                .findFirst();
        if (!optional.isPresent()) {
            optional = userCountFeeRateFilters.stream()
                    .filter(data -> !StringUtils.hasLength(data.getBranchBank()))
                    .findFirst();
        }
        return optional.map(UserCountFeeRateDto::getFeeRate).orElse(obversionRate);
    }

    private boolean checkEntrustDate(Date entrustDate, UserCountFeeRateDto data) {
        if (entrustDate == null) {
            return false;
        }
        String entrustDateStr = DateUtil.formatDate(entrustDate);
        entrustDate = DateUtil.parseDate(entrustDateStr);
        boolean entrustDateBeginBl;
        if (SystemConstants.IS_YES.YES.getCode().equals(data.getIfContainBegin())) {
            entrustDateBeginBl = entrustDate.compareTo(data.getBeginOutDate()) >= 0;
        } else {
            entrustDateBeginBl = entrustDate.compareTo(data.getBeginOutDate()) > 0;
        }
        boolean entrustDateEndBl;
        if (SystemConstants.IS_YES.YES.getCode().equals(data.getIfContainEnd())) {
            entrustDateEndBl = entrustDate.compareTo(data.getEndOutDate()) <= 0;
        } else {
            entrustDateEndBl = entrustDate.compareTo(data.getEndOutDate()) < 0;
        }
        return entrustDateBeginBl && entrustDateEndBl;
    }

}
