package com.rabbit.dto.asses;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class BaseRepaymentByGroupBo {
    private Integer assessYear;

    private Integer assessMonth;

    private List<Long> unitIdList;

    private List<Long> groupIdList;

    private List<Long> userIdList;

    private Date startTime;

    private Date endTime;

    private Integer businessType;

}
