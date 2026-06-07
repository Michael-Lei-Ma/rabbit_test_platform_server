package com.rabbit.hessian.exporter;

import com.rabbit.service.ClientService;
import com.rabbit.service.GlobalParamService;
import com.rabbit.service.SysActionValueService;
import com.rabbit.service.TTestDatabeseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.remoting.caucho.HessianServiceExporter;

import javax.annotation.Resource;

@Configuration
public class commonExporter {
    @Autowired
    private ClientService clientService;

    @Autowired
    private TTestDatabeseService testDatabeseService;

    @Autowired
    private SysActionValueService sysActionValueService;

    @Resource
    private GlobalParamService globalParamService;

    @Bean(name = "/hessian/globalParamService")
    public HessianServiceExporter globalParamService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(globalParamService);
        exporter.setServiceInterface(GlobalParamService.class);
        return exporter;
    }

    @Bean(name = "/hessian/sysActionValueService")
    public HessianServiceExporter sysActionValueService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(sysActionValueService);
        exporter.setServiceInterface(SysActionValueService.class);
        return exporter;
    }

    @Bean(name = "/hessian/clientService")
    public HessianServiceExporter accountService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(clientService);
        exporter.setServiceInterface(ClientService.class);
        return exporter;
    }

    @Bean(name = "/hessian/testDatabeseService")
    public HessianServiceExporter testDatabeseService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(testDatabeseService);
        exporter.setServiceInterface(TTestDatabeseService.class);
        return exporter;
    }
}
