package com.rabbit.dto.dataretrieval;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zyy
 * @date 2023/12/22
 */
@Data
public class NodeDateDto {

    @ApiModelProperty(value = "节点开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private String startTime;

    @ApiModelProperty(value = "节点结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private String endTime;

}
