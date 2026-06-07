package com.rabbit.dao.asses;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.rabbit.dto.asses.VisitPerformanceReportQueryBo;
import org.apache.ibatis.annotations.Param;

@DS("assess")
public interface PerfVisitUserWorkCapacityMapper {

    Long totalCount(@Param("bo") VisitPerformanceReportQueryBo bo);

}




