package com.rabbit.dao;

import com.rabbit.dto.asses.BAssessDataSumDto;
import com.rabbit.model.BAssessDataCollectorSum;
import com.rabbit.model.BAssessDataManagerSum;
import com.rabbit.model.BAssessDataSupervisorSum;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BAssessDataManagerSumMapper {
    void batchInsert(List<BAssessDataManagerSum> bAssessDataManagerSumList);

    List<BAssessDataManagerSum> selectByAssessDateAndBusinessId(@Param("assessYear")Integer assessYear,
                                                                   @Param("assessMonth")Integer assessMonth,
                                                                   @Param("businessId")String businessId);
    List<BAssessDataSumDto> getBAssessDataSumDtos(@Param("assessYear")Integer assessYear,
                                                  @Param("assessMonth")Integer assessMonth,
                                                  @Param("businessId")String businessId);
    void batchUpdate(List<BAssessDataManagerSum> bAssessDataManagerSumList);

    BAssessDataManagerSum selectByAssessDateAndBusinessIdAndUserId(@Param("assessYear")Integer assessYear,
                                                                   @Param("assessMonth")Integer assessMonth,
                                                                   @Param("businessId")String businessId,
                                                                   @Param("userId")Long userId);
}
