package com.rabbit.dao.asses;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.asses.CommissionManageSummaryDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DS("assess")
public interface CommissionManageSummaryAntMapper {

    List<CommissionManageSummaryDto> selectUserScoreByAssesDate(@Param("assessYear") Integer assessYear,
                                                                @Param("assessMonth") Integer assessMonth, List<Long> userIds);

}