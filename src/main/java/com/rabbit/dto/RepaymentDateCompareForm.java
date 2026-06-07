package com.rabbit.dto;

import lombok.Data;

@Data
public class RepaymentDateCompareForm {
    private String year;
    private String month;
    private String businessId;
    private Integer orgRoleId;
    private Long userId;
    private Long groupId;
}
