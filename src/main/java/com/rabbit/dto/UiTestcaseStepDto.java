package com.rabbit.dto;

import com.rabbit.model.TUiTestcaseStep;
import lombok.Data;

@Data
public class UiTestcaseStepDto extends TUiTestcaseStep {
	private String byType;
	private String byValue;//排序
}
