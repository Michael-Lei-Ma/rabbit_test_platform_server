package com.rabbit.dto.board;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class IndexBoardDto {
    @ApiModelProperty(value = "UI自动化统计")
    private IndexObjDto uiIndexDto;

    @ApiModelProperty(value = "Api自动化统计")
    private IndexObjDto apiIndexDto;

    @ApiModelProperty(value = "App自动化统计")
    private IndexObjDto appIndexDto;

    @ApiModelProperty(value = "执行状态")
    private TaskRunExplainDto taskRunExplainDto;
}
