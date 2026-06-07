package com.rabbit.service;

import com.rabbit.model.TResultMsg;

public interface SendFeiShuService {

    void sendReportFeiShu(String jsonStr,Boolean isApi);
}
