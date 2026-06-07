package com.rabbit.dao;

import com.rabbit.dto.asses.BAssessDataSumDto;
import com.rabbit.model.BAssessDataCollectorSum;
import com.rabbit.model.BAssessDataSum;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BAssessDataCollectorSumMapper {
    void batchInsert(List<BAssessDataCollectorSum> bAssessDataCollectorSumList);

    List<BAssessDataCollectorSum> selectByAssessDateAndBusinessId(@Param("assessYear")Integer assessYear,
                                                                  @Param("assessMonth")Integer assessMonth,
                                                                  @Param("businessId")String businessId);

    List<BAssessDataSumDto> getBAssessDataSumDtos(@Param("assessYear")Integer assessYear,
                                                            @Param("assessMonth")Integer assessMonth,
                                                            @Param("businessId")String businessId);

    BAssessDataCollectorSum selectByAssessDateAndBusinessIdAndUserId(@Param("assessYear")Integer assessYear,
                                                                  @Param("assessMonth")Integer assessMonth,
                                                                  @Param("businessId")String businessId,
                                                                  @Param("userId")Long userId);



    void batchUpdate(List<BAssessDataCollectorSum> bAssessDataCollectorSumList);

}
