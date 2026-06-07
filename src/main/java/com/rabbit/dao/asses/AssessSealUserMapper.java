package com.rabbit.dao.asses;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.asses.AssessSealUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DS("assess")
public interface AssessSealUserMapper{

    Integer getJobUserQuantity(@Param("assessYear") Integer assessYear, @Param("assessMonth") Integer assessMonth, @Param("plate") Integer plate);

    Integer getQuitUserQuantity(@Param("assessYear") Integer assessYear, @Param("assessMonth") Integer assessMonth,
                                @Param("plate") Integer plate,@Param("quitStartDate") String quitStartDate, @Param("quitEndDate") String quitEndDate);

    List<AssessSealUser> getAssessUserList(@Param("assessYear") Integer assessYear, @Param("assessMonth") Integer assessMonth,
                                         @Param("plate") Integer plate, @Param("quitStartDate") String quitStartDate,
                                           @Param("quitEndDate") String quitEndDate,@Param("roleId") Integer roleId);
}




