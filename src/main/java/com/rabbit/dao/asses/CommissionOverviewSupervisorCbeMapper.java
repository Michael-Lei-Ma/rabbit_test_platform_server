package com.rabbit.dao.asses;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.asses.CommissionOverviewCollectorDto;
import com.rabbit.dto.asses.CommissionOverviewSupervisorDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DS("assess")
public interface CommissionOverviewSupervisorCbeMapper {
    /**
     * CBE考核侧信控主管个人电催分值，个人调整分值，团队电催分值，团队调整分值
     * @param assessYear
     * @param assessMonth
     * @param userIds
     * @return
     */
    List<CommissionOverviewSupervisorDto> selectUserScoreByAssesDate(@Param("assessYear") Integer assessYear,
                                                                     @Param("assessMonth") Integer assessMonth, List<Long> userIds);
}
