package com.rabbit.dto;

import com.rabbit.model.TApi;
import com.rabbit.model.TApiTestcaseStep;
import lombok.Data;

@Data
public class ApiTestcaseStepDto extends TApiTestcaseStep {
    private static final long serialVersionUID = 1L;
    private TApi api;
}
