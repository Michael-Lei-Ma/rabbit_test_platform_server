package com.rabbit.utils;

import com.rabbit.model.ResponseInfo;
import org.springframework.http.HttpStatus;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExecCommandUtil {

    public static int execCommand(String command){
        int exitCode = -1;
        try {
            // 执行命令
            Process process = Runtime.getRuntime().exec(command);
            // 获取命令输出流
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            StringBuilder result = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }
            reader.close();
            // 获取命令返回值
            exitCode = process.waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        return exitCode;
    }
}
