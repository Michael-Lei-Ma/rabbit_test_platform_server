package com.rabbit.dto.asses;

import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

@Data
public class AssesRepaymentDiffScoreDto implements Serializable {
    private Set<ValidFieldDto> validField;
    private List<AssesRepaymentScoreDetailDto> repaymentScoreDetails;
}
