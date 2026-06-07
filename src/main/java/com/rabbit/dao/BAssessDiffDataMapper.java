package com.rabbit.dao;

import com.rabbit.dto.asses.BAssessDataSumDto;
import com.rabbit.model.BAssessDataCollectorSum;
import com.rabbit.model.BAssessDiffData;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BAssessDiffDataMapper {

    List<BAssessDataSumDto> selectAssessDiffData(@Param("assessYear")Integer assessYear,
                                                  @Param("assessMonth")Integer assessMonth,
                                                  @Param("businessId")String businessId,
                                                  @Param("userId")Long userId);

    void batchInsert(List<BAssessDiffData> list);

    BAssessDiffData getDiffDataByRepaymentId(@Param("repaymentId")Long id);

    List<BAssessDiffData> getDiffDataByRepaymentIds(@Param("repaymentIds")List<Long> ids);

    List<BAssessDiffData> getDiffDataByDateAndUser(@Param("assessYear")Integer assessYear,
                                                   @Param("assessMonth")Integer assessMonth,
                                                   @Param("businessId")String businessId,
                                                   @Param("userId")Long userId);

    List<BAssessDiffData> getDiffDataByDateAndGroup(@Param("assessYear")Integer assessYear,
                                                    @Param("assessMonth")Integer assessMonth,
                                                    @Param("businessId")String businessId,
                                                    @Param("groupIds") List<String> groupIds);

    void batchUpdate(List<BAssessDiffData> list);
}
