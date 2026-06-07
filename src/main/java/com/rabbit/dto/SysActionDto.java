package com.rabbit.dto;

import com.rabbit.model.SysAction;
import com.rabbit.model.SysActionValue;
import lombok.Data;

import java.util.List;

@Data
public class SysActionDto extends SysAction {
	private static final long serialVersionUID = 1L;
	private List<SysActionValue> sysActionValueList;
}
