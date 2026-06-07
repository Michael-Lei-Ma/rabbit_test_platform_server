package com.rabbit.dto;

import com.rabbit.model.TApiTestcaseResult;
import com.rabbit.model.TApiTestsuiteResult;
import lombok.Data;

import java.util.List;

@Data
public class TApiTestsuiteResultDto extends TApiTestsuiteResult {
    private static final long serialVersionUID = 1L;
    private String caseName;
    private List<TApiTestcaseResult> caseResults;
}
