package com.rabbit.dao.ioscar.user;


import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;

@DS("cbf_user")
public interface CbfUserMapper {

    Integer getJobUserQuantity(@Param("companyId") Integer companyId);

    Integer getQuitUserQuantity(@Param("quitStartDate") String quitStartDate, @Param("quitEndDate") String quitEndDate,@Param("companyId") Integer companyId);
}




