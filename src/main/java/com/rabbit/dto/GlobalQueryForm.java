package com.rabbit.dto;

import com.rabbit.model.GlobalParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class GlobalQueryForm extends GlobalParam {
    @NotNull
    private Long projectId;
    @NotNull
    private Long envId;

    private Integer type;
}
