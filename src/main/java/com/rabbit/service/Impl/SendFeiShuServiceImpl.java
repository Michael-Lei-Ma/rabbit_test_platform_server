package com.rabbit.service.Impl;

import com.alibaba.fastjson.JSON;
import com.google.common.collect.Maps;
import com.rabbit.dao.TResultMsgMapper;
import com.rabbit.model.TResultMsg;
import com.rabbit.service.SendFeiShuService;
import com.rabbit.utils.DateUtils;
import com.rabbit.utils.HttpUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

@Slf4j
@Service
public class SendFeiShuServiceImpl implements SendFeiShuService {
    //机器人webhook的地址 部门
    private static final String WEBHOOK_URL = "3f89106f-735d-40d5-a8d1-3004dc208027";
    //机器人webhook的地址 试运行群
    private static  final String WEBHOOK_URL_01 = "9bffcc12-8a88-4ddb-b383-ee1cb1505550";


    @Autowired
    private HttpUtils httpUtils;

    @Resource
    private TResultMsgMapper tResultMsgMapper;

    @SneakyThrows
    @Override
    public void sendReportFeiShu(String jsonStr,Boolean isApi) {
        TResultMsg resultMsg = new TResultMsg();
        resultMsg.setMsg(jsonStr);
        Integer type = isApi ? 1 : 2; //1.API,2.UI
        resultMsg.setMsgType(type);
        resultMsg.setCreateTime(DateUtils.now());
        tResultMsgMapper.insertSelective(resultMsg);
        Map<String,String> map = Maps.newHashMap();
        map.put("webhook_url",WEBHOOK_URL);
        map.put("send_feishu_params",jsonStr);
        String params = JSON.toJSONString(map);

        Map<String,String> map01 = Maps.newHashMap();
        map01.put("webhook_url",WEBHOOK_URL_01);
        map01.put("send_feishu_params",jsonStr);
        String params01 = JSON.toJSONString(map01);
        String result01 = httpUtils.doPost("http://10.255.100.21:5000/apiV1",params01,null);
        String result = httpUtils.doPost("http://10.255.100.21:5000/apiV1",params,null);


    }
}
