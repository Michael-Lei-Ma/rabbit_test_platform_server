package com.rabbit.dao.asses;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.asses.CommissionOverviewCollectorDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DS("assess")
public interface CommissionOverviewCollectorAntMapper {
    /**
     * CBE考核侧信控员电催分值，调整分值
     * @param assessYear
     * @param assessMonth
     * @param userIds
     * @return
     */
    List<CommissionOverviewCollectorDto> selectUserScoreByAssesDate(@Param("assessYear") Integer assessYear,
                                                                    @Param("assessMonth") Integer assessMonth, List<Long> userIds);
}
