package com.rabbit.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class ScreenshotToServerDto implements Serializable {

    private String imagePath;
}
