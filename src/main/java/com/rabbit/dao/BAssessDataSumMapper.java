package com.rabbit.dao;

import com.rabbit.model.BAssessDataSum;
import org.apache.ibatis.annotations.Param;

public interface BAssessDataSumMapper {
    BAssessDataSum selectBusinessScore(@Param("businessId")String businessId,@Param("year")String year,
                                       @Param("month")String month);
    int insert(BAssessDataSum bAssessDataSum);

    int update(BAssessDataSum bAssessDataSum);
}
