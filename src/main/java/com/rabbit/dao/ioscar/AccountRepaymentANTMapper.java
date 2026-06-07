package com.rabbit.dao.ioscar;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.ioscar.*;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@DS("customer_ant")
public interface AccountRepaymentANTMapper {

    Integer getNormalRepaymentCount(@Param("startTime") String startTime, @Param("endTime") String endTime);

    Integer getAntNormalAdjustCount(@Param("year") Integer year, @Param("month") Integer month);

    BusinessScoreDto getNormalRepayment(@Param("startTime") String startTime, @Param("endTime") String endTime);

    BigDecimal getANTNormalAdjustTotalScore(@Param("year") Integer year, @Param("month") Integer month);

    List<BusinessScoreDto> getNormalRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime, List<Long> userIds);

    List<AccountRepaymentUserScore> getNormalRepaymentDetails(@Param("startTime") String startTime, @Param("endTime") String endTime, List<Long> userIds);

    List<AccountRepaymentUserScore> getNormalRepaymentDetailsByGroupIds(@Param("startTime") String startTime, @Param("endTime")String endTime,
                                                                        @Param("groupIds") List<String> groupIds, @Param("userIds")List<String> supervisorIdsNew);

    BusinessGroupScoreDto getGroupRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                        List<String> groupIds,List<String> userIds);

    List<BusinessGroupScoreDto> getGroupObversionRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                        List<String> groupIds);

    List<BusinessGroupScoreDto> getObversionRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                                 List<String> groupIds);

    List<V3UserManagerAdjustScoreDto> getAntUserManagerAdjustScoreDetail(@Param("year") Integer year, @Param("month") Integer month);

    List<AccountRepaymentAdjustUserScore> getNormalAntRepaymentAdjustDetailsByGroupIds(@Param("year") Integer year, @Param("month") Integer month,
                                                                                       @Param("groupIds") List<String> groupIds, @Param("userIds")List<String> supervisorIdsNew);

    List<AccountRepaymentAdjustUserScore> getNormalAntRepaymentAdjustDetails(@Param("year") Integer year, @Param("month") Integer month,
                                                                             List<Long> userIds);

    List<BusinessScoreDto> getANTNormalAdjustScoreDetail(@Param("year") Integer year, @Param("month") Integer month, List<Long> userIds);

    List<V3UserAdjustScoreDto> getANTUserAdjustScoreDetail(@Param("year") Integer year, @Param("month") Integer month,@Param("groupIds")  List<String> groupIds);
}
