package com.rabbit.dao;

import com.rabbit.dto.asses.BAssessDataSumDto;
import com.rabbit.model.BAssessAdjustDiffData;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BAssessAdjustDiffDataMapper {

    List<BAssessDataSumDto> selectAssessDiffData(@Param("assessYear")Integer assessYear,
                                                  @Param("assessMonth")Integer assessMonth,
                                                  @Param("businessId")String businessId,
                                                  @Param("userId")Long userId);

    void batchInsert(List<BAssessAdjustDiffData> list);

    BAssessAdjustDiffData getDiffDataByAdjustId(@Param("adjustId")Long id);

    List<BAssessAdjustDiffData> getDiffDataByAdjustIds(@Param("adjustIds")List<Long> ids);

    List<BAssessAdjustDiffData> getDiffDataByDateAndUser(@Param("assessYear")Integer assessYear,
                                                   @Param("assessMonth")Integer assessMonth,
                                                   @Param("businessId")String businessId,
                                                   @Param("userId")Long userId);

    List<BAssessAdjustDiffData> getDiffDataByDateAndGroup(@Param("assessYear")Integer assessYear,
                                                          @Param("assessMonth")Integer assessMonth,
                                                          @Param("businessId")String businessId,
                                                          @Param("groupIds")List<String> groupId);

    void batchUpdate(List<BAssessAdjustDiffData> bAssessDiffData);


}
