package com.rabbit.dto.ui;

import com.rabbit.model.TUiTestcaseStep;
import com.rabbit.model.TUiTestcase;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class UiTestcaseDto extends TUiTestcase {
    private static final long serialVersionUID = 1L;
    //	private String projectName;
    private Long suiteId;
    private Long suiteCaseId;
    private List<TUiTestcaseStep> testSteps;
    private Integer sort;//排序
}
