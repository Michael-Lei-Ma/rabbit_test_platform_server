package com.rabbit.dao.v3;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.ioscar.AccountRepaymentUserScore;
import com.rabbit.dto.ioscar.BusinessGroupScoreDto;
import com.rabbit.dto.ioscar.BusinessScoreDto;
import com.rabbit.dto.v3.AccountRepaymentV3Dto;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author zyy
 * @date 2023/11/3
 */
@DS("v3")
public interface AccountRepaymentV3Mapper {

    Integer getRepaymentANTCount(@Param("startTime") String startTime, @Param("endTime") String endTime);

    AccountRepaymentV3Dto getRepaymentANT(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<BusinessScoreDto> getNormalRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime, List<Long> userIds);

    BusinessGroupScoreDto getGroupRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                        @Param("groupIds") List<String> groupIds, @Param("userIds") List<String> supervisorIdsNew);

    List<BusinessGroupScoreDto> getGroupObversionRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                                 List<String> groupIds);

    List<BusinessGroupScoreDto> getObversionRepaymentDetail(@Param("startTime") String startTime, @Param("endTime") String endTime,
                                                                 List<String> groupIds);

    List<AccountRepaymentUserScore> getNormalRepaymentDetails(@Param("startTime") String startTime, @Param("endTime")String endTime, List<Long> userIds);

    List<AccountRepaymentUserScore> getNormalRepaymentDetailsByGroupIds(@Param("startTime") String startTime, @Param("endTime")String endTime,
                                                                        @Param("groupIds") List<String> groupIds, @Param("userIds") List<String> supervisorIdsNew);

}
