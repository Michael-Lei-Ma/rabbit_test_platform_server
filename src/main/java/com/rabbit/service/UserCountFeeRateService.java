package com.rabbit.service;

import com.rabbit.dto.asses.UserCountFeeRateDto;
import com.rabbit.dto.ioscar.BusinessGroupScoreDto;
import com.rabbit.dto.ioscar.V3UserManagerAdjustScoreDto;
import com.rabbit.dto.perf.PerfRepaymentDto;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author zyy
 * @date 2023/7/11
 */
public interface UserCountFeeRateService {

    List<UserCountFeeRateDto> getAssessUserCountFeeRates();

    List<UserCountFeeRateDto> getBusUserCountFeeRates();

    BigDecimal getObversionRate(BusinessGroupScoreDto businessGroupScoreDto, V3UserManagerAdjustScoreDto adjustScoreDto, List<UserCountFeeRateDto> userCountFeeRates);

    BigDecimal getAssObversionRate(PerfRepaymentDto perfRepaymentDto, V3UserManagerAdjustScoreDto adjustScoreDto, List<UserCountFeeRateDto> userCountFeeRates);

}
