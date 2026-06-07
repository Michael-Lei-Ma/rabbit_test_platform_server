package com.rabbit.dao;

import com.rabbit.dto.asses.BAssessDataSumDto;
import com.rabbit.model.BAssessDataSupervisorSum;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BAssessDataSupervisorSumMapper {
    void batchInsert(List<BAssessDataSupervisorSum> bAssessDataSupervisorSumList);

    List<BAssessDataSupervisorSum> selectByAssessDateAndBusinessId(@Param("assessYear")Integer assessYear,
                                                            @Param("assessMonth")Integer assessMonth,
                                                            @Param("businessId")String businessId);
    List<BAssessDataSumDto> getBAssessDataSumDtos(@Param("assessYear")Integer assessYear,
                                                  @Param("assessMonth")Integer assessMonth,
                                                  @Param("businessId")String businessId);
    void batchUpdate(List<BAssessDataSupervisorSum> bAssessDataSupervisorSumList);

    BAssessDataSupervisorSum selectByAssessDateAndBusinessIdAndUserId(@Param("assessYear")Integer assessYear,
                                                                      @Param("assessMonth")Integer assessMonth,
                                                                      @Param("businessId")String businessId, @Param("userId")Long userId);
}
