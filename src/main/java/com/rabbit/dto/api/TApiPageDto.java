package com.rabbit.dto.api;

import com.rabbit.model.TApi;
import lombok.Data;

@Data
public class TApiPageDto extends TApi {
    private String apiSuiteName;
}
