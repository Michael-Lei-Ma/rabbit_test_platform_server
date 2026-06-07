package com.rabbit.dao.asses;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.asses.UserCountFeeRateDto;

import java.util.List;

@DS("assess")
public interface AssessUserCountFeeRateMapper{
    List<UserCountFeeRateDto> selectList();
}
