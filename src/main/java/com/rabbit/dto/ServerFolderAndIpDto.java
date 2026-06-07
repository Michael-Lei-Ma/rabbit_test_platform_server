package com.rabbit.dto;

import com.alibaba.fastjson.JSONArray;
import lombok.Data;

import java.util.List;

@Data
public class ServerFolderAndIpDto {
    private List<String> serverDirectories;
    private List<String> serverDirectoriesNew;
    private JSONArray nacosResp;
}
