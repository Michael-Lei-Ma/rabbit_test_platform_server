package com.rabbit.dto.asses;

import lombok.Data;

import java.io.Serializable;

@Data
public class ValidFieldDto implements Serializable {
    private String props;
    private String label;
    private Integer sort;
}
