package com.rabbit.dto.asses;


import lombok.Data;

import java.io.Serializable;

@Data
public class AssessEmployeeThisGroupDto implements Serializable {
    private Long groupId;
    private String groupName;
    private String chargeUserId;
    private String chargeUserName;
    private String chargePositionName;
    private String manageUserId;
    private String manageUserName;
    private String managePositionName;
}
