package com.rabbit.dto.ioscar;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class V3UserAdjustScoreDto implements Serializable {

    private Long userId;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private Date addTime;
    private String yearMonth;
    private Long groupId;
    private BigDecimal totalScore;

}
