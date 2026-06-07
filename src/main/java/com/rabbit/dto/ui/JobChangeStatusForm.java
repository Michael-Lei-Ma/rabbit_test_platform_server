package com.rabbit.dto.ui;

import com.rabbit.model.Job;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class JobChangeStatusForm extends Job {

    @ApiModelProperty(value = "任务id，修改时必填",required = true)
    @NotNull
    private Long jobId;

    @ApiModelProperty(value = "任务状态（0正常 1暂停）",required = true)
    @NotBlank
    private String status;//任务状态（0正常 1暂停）


}
