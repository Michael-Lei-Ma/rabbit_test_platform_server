package com.rabbit.dto.board;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
public class PersonalBoardDto {

    @ApiModelProperty(value = "顶部")
    private ProjectIncreaseDto projectIncreaseDto;

    @ApiModelProperty(value = "中间")
    private ProjectIncreaseRateDto projectIncreaseRateDto;

    @ApiModelProperty(value = "底部")
    private TaskRunExplainDto taskRunExplainDto;


}
