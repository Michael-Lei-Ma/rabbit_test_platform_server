package com.rabbit.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.rabbit.config.RabbitConfig;
import com.rabbit.dto.ScreenshotToServerDto;
import com.rabbit.utils.file.FileUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;

public class ExportCsvUtil {
    public static <T> String exportCsv(List<Object> list) throws IOException, IllegalArgumentException, IllegalAccessException {
        String fileName = DateUtils.dateTimeNow()+".json";
        JSONArray jsonArray = JSONArray.parseArray(JSON.toJSONString(list));
        File file = new File(fileName);
        //构建输出流，同时指定编码
        OutputStreamWriter ow = new OutputStreamWriter(new FileOutputStream(file), "gbk");

        for (int i = 0; i < jsonArray.size(); i++) {
            String s = jsonArray.get(i).toString();
            ow.write(jsonArray.get(i).toString());
            //写完一行换行
            ow.write("\r\n");
        }
        ow.flush();
        ow.close();
        return fileName;
    }

}
