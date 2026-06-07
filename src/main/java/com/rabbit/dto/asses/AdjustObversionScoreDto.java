package com.rabbit.dto.asses;

import com.rabbit.dto.ioscar.V3UserManagerAdjustScoreDto;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
public class AdjustObversionScoreDto implements Serializable {
    private BigDecimal adjustObversionScore;
    private List<V3UserManagerAdjustScoreDto> newAdjustScoreList;

}
