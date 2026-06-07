package com.rabbit.dto;

import com.rabbit.model.TUiTestcaseResult;
import com.rabbit.model.TUiTestcaseStepResult;
import lombok.Data;

import java.util.List;

@Data
public class TestcaseUiTestcaseResultDto extends TUiTestcaseResult {
    private List<TUiTestcaseStepResult> testStepLogs;
}
