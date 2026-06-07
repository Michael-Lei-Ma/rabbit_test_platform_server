package com.rabbit.service;

import com.rabbit.dto.UiTemplateParams;
import com.rabbit.model.Job;
import com.rabbit.model.TApiTestPlanResult;

import java.util.Date;

public interface ExcApiService {

    TApiTestPlanResult excJob(Job job, Integer invoker);

    String buildMessageBody(UiTemplateParams uiTemplateParams, Boolean isApi);
}


















