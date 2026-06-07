package com.rabbit.dto;

import com.rabbit.model.TUiPageElement;
import com.rabbit.model.TUiPage;
import lombok.Data;

import java.util.List;


@Data
public class TUiPageDto extends TUiPage {
    private String projectName;
    private List<TUiPageElement> pageElementList;
}
