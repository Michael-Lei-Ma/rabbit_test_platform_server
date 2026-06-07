package com.rabbit.dao.asses;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.perf.PerfRepaymentDto;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@DS("assess")
public interface PerfRepaymentMapper {

    Integer getNormalRepaymentCount(@Param("year") Integer year, @Param("month") Integer month);

    PerfRepaymentDto getNormalRepayment(@Param("year") Integer year, @Param("month") Integer month);

    BigDecimal getVisitScore(@Param("year") Integer year, @Param("month") Integer month);

    List<PerfRepaymentDto> getNormalRepayments(@Param("year") Integer year, @Param("month") Integer month, List<Long> userIds);

    List<PerfRepaymentDto> getNormalRepaymentsByGroupIds(@Param("year") Integer year, @Param("month") Integer month,
                                                         @Param("groupIds") List<String> groupIds, @Param("userIds") List<String> userIds);

    List<PerfRepaymentDto> selectRepaymentScore(Integer year, Integer month, List<Long> userIds);
}




