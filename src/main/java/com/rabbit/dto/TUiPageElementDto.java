package com.rabbit.dto;

import com.rabbit.model.TUiPageElement;
import lombok.Data;

@Data
public class TUiPageElementDto extends TUiPageElement {
    private static final long serialVersionUID = 1L;
    private Long projectId;
    /**
     * 页面名称
     */
    private String pageName;
}
