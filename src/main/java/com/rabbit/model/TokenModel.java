package com.rabbit.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rabbit.model.base.BaseEntity;
import lombok.Data;

import java.util.Date;

@Data
public class TokenModel extends BaseEntity<String> {

    private static final long serialVersionUID = 4566334160572911795L;

    /**
     * 过期时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date expireTime;
    /**
     * LoginUser的json串
     */
    private String val;

}
