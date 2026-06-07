package com.rabbit.dto.board;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class GroupBoardDto {
    @ApiModelProperty(value = "顶部")
    private ProjectIncreaseDto projectSumDto;

    @ApiModelProperty(value = "左侧：项目阶段增长数据")
    private ProjectIncreaseDto projectStageIncreaseSumDto;

    @ApiModelProperty(value = "左侧：个人阶段增长数据")
    private ProjectIncreaseDto projectPersonalIncreaseSumDto;

    @ApiModelProperty(value = "底部：项目UI,API整体执行情况")
    private TaskRunExplainDto taskRunExplainDto;
}
