package com.rabbit.dto.sys;

import com.rabbit.model.TFileInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class FileQueryForm extends TFileInfo {

    @ApiModelProperty(value = "源id,如接口id", required = true)
    @NotNull
    private Long sourceId;

    @ApiModelProperty(value = "1、ui  2、接口 3、接口用例 4、接口用例步骤", required = true)
    @NotNull
    private Integer sourceType;
}
