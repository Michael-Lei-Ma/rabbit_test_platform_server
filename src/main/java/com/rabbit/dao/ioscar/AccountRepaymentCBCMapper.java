package com.rabbit.dao.ioscar;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.ioscar.AccountRepaymentUserScore;
import com.rabbit.dto.ioscar.BusinessGroupScoreDto;
import com.rabbit.dto.ioscar.BusinessScoreDto;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author zyy
 * @date 2023/11/3
 */
@DS("customer_cbc")
public interface AccountRepaymentCBCMapper {

    Integer getNormalRepaymentCount(@Param("startTime") String startTime, @Param("endTime") String endTime);

    BusinessScoreDto getNormalRepayment(@Param("startTime") String startTime, @Param("endTime") String endTime);

    BigDecimal getVisitScore(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<BusinessScoreDto> getNormalRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime, List<Long> userIds);

    List<AccountRepaymentUserScore> getNormalRepaymentDetails(@Param("startTime") String startTime, @Param("endTime") String endTime, List<Long> userIds);

    List<AccountRepaymentUserScore> getNormalRepaymentDetailsByGroupIds(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                                        @Param("groupIds") List<String> groupIds, @Param("userIds") List<String> supervisorIdsNew);

    List<BusinessScoreDto> getVisitScoreDetail(@Param("startTime") String startTime, @Param("endTime") String endTime, List<Long> userIds);

    List<BusinessGroupScoreDto> getGroupRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                        List<String> groupIds, List<String> managerIdsNew);

    List<BusinessGroupScoreDto> getGroupObversionRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                                 List<String> groupIds);

    List<BusinessGroupScoreDto> getObversionRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                                 List<String> groupIds);


}
