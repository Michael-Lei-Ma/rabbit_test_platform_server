package com.rabbit.dao;

import com.rabbit.model.TResultMsg;

public interface TResultMsgMapper {
    TResultMsg selectByPrimaryKey(Long id);

    int insertSelective(TResultMsg resultMsg);
}
