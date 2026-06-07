package com.rabbit.dao.ioscar;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.asses.UserCountFeeRateDto;

import java.util.List;

@DS("customer_cbc")
public interface CBCUserCountFeeRateMapper {
    List<UserCountFeeRateDto> selectList();
}
