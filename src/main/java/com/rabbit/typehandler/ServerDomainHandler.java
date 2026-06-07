package com.rabbit.typehandler;

import com.rabbit.dto.pub.ServerDomainForm;

public class ServerDomainHandler extends ListTypeHandler {
    @Override
    public Class getTypeClass() {
        return ServerDomainForm.class;
    }
}
