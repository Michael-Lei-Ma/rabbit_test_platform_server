package com.rabbit.utils.xxlJob;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.rabbit.utils.HttpUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


/**
 * @author ge.gao
 * @version 1.0
 * @date 2022/4/26 16:30
 */
@Component
public class XxlJobUtil {

    private static final String ADD_URL = "/jobinfo/addJob";
    private static final String UPDATE_URL = "/jobinfo/updateJob";
    private static final String REMOVE_URL = "/jobinfo/removeJob";
    private static final String PAUSE_URL = "/jobinfo/pauseJob";
    private static final String START_URL = "/jobinfo/startJob";
    private static final String ADD_START_URL = "/jobinfo/addAndStart";
    private static final String GET_GROUP_ID = "/jobgroup/getGroupId";
    private static final String TRIGGER_URL = "/jobinfo/triggersJob";

    @Value("${xxl.job.admin.addresses}")
    private String adminAddresses;

    @Value("${xxl.job.executor.appname}")
    private String appname;

    @Autowired
    private HttpUtils httpUtils;

    public String addXxlJobInfo(XxlJobInfo jobInfo,String token){
        // TODO: 2022/4/26 优化代码
        // 查询对应groupId:
        Map<String,Object> param = new HashMap<>();
        param.put("appname", appname);
        String json = JSON.toJSONString(param);
        String result = httpUtils.doPost(adminAddresses + GET_GROUP_ID, json,token);

        JSONObject jsonObject = JSON.parseObject(result);
        String groupId = jsonObject.getString("content");
        jobInfo.setJobGroup(Integer.parseInt(groupId));
        String json2 = JSON.toJSONString(jobInfo);
        return httpUtils.doPost(adminAddresses + ADD_URL, json2,token);
    }

    public String updateXxlJobInfo(XxlJobInfo jobInfo,String token){
        Map<String,Object> param = new HashMap<>();
        param.put("appname", appname);
        String json = JSON.toJSONString(param);
        String result = httpUtils.doPost(adminAddresses + GET_GROUP_ID, json,token);
        JSONObject jsonObject = JSON.parseObject(result);
        String groupId = jsonObject.getString("content");
        jobInfo.setJobGroup(Integer.parseInt(groupId));
        String json2 = JSON.toJSONString(jobInfo);
        String s = httpUtils.doPost(adminAddresses + UPDATE_URL, json2, token);
        return s;
    }

    public String removeXxlJobInfo(int id,String token){
        Map<String,Object> param = new HashMap<>();
        param.put("id", id);
        String json = JSON.toJSONString(param);
        return httpUtils.doPost(adminAddresses + REMOVE_URL, json,token);
    }

    public String pauseXxlJobInfo(int id,String token){
        Map<String,Object> param = new HashMap<>();
        param.put("id", id);
        String json = JSON.toJSONString(param);
        return httpUtils.doPost(adminAddresses + PAUSE_URL, json,token);
    }

    public String startXxlJobInfo(int id,String token){
        Map<String,Object> param = new HashMap<>();
        param.put("id", id);
        String json = JSON.toJSONString(param);
        return httpUtils.doPost(adminAddresses + START_URL, json,token);
    }

    public String addAndStartXxlJobInfo(XxlJobInfo jobInfo,String token){
        Map<String,Object> param = new HashMap<>();
        param.put("appname", appname);
        String json = JSON.toJSONString(param);
        String result = httpUtils.doPost(adminAddresses + GET_GROUP_ID, json,token);
        JSONObject jsonObject = JSON.parseObject(result);
        String groupId = jsonObject.getString("content");
        jobInfo.setJobGroup(Integer.parseInt(groupId));
        String json2 = JSON.toJSONString(jobInfo);
        return httpUtils.doPost(adminAddresses + ADD_START_URL, json2,token);
    }
    public String triggersJob(Integer id, String executorParam, String addressList, String token){
        System.out.println(id);
        Map<String,Object> param = new HashMap<>();
        param.put("id",String.valueOf(id));
        param.put("executorParam",executorParam);
        String json = JSON.toJSONString(param);
        return httpUtils.doPost(adminAddresses + TRIGGER_URL, json,token);
    }
}
