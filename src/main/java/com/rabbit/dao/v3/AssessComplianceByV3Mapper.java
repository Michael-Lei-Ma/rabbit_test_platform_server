package com.rabbit.dao.v3;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lijinzhu
 * @version 1.0.0
 * @Description 从v3同步合规扣罚
 * @createTime 2023年11月07日 10:23:00
 */
@DS("v3")
public interface AssessComplianceByV3Mapper {
    /**
     * 从V3获取合规扣罚数据
     * @param assessYear 考核年
     * @param assessMonth   考核月
     * @return List<AssessComplianceByV3Dto>
     * @author lijinzhu
     * @date 2023/11/7 10:46
     */
//     List<AssessComplianceByV3Dto> getAssessComplianceByV3(@Param("assessYear") Integer assessYear, @Param("assessMonth") Integer assessMonth);
}
