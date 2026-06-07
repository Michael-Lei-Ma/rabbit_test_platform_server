package com.rabbit.hessian.exporter;

import com.rabbit.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.remoting.caucho.HessianServiceExporter;

@Configuration
public class serviceNewExporter {
    @Autowired
    private TUiTestsuiteService tUiTestsuiteService;

    @Autowired
    private TUiTestcaseService tUiTestcaseService;

    @Autowired
    private TUiTestcaseStepService tUiTestcaseStepService;

    @Autowired
    private TUiTestPlanResultService tUiTestPlanResultService;

    @Autowired
    private TUiTestsuiteResultService tUiTestsuiteResultService;

    @Autowired
    private TUiTestcaseResultService tUiTestcaseResultService;

    @Autowired
    private TUiTestcaseStepResultService tUiTestcaseStepResultService;

    @Bean(name = "/hessian/tUiTestcaseStepResultService")
    public HessianServiceExporter tUiTestcaseStepResultService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(tUiTestcaseStepResultService);
        exporter.setServiceInterface(TUiTestcaseStepResultService.class);
        return exporter;
    }
    @Bean(name = "/hessian/tUiTestcaseResultService")
    public HessianServiceExporter tUiTestcaseResultService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(tUiTestcaseResultService);
        exporter.setServiceInterface(TUiTestcaseResultService.class);
        return exporter;
    }
    @Bean(name = "/hessian/tUiTestsuiteResultService")
    public HessianServiceExporter tUiTestsuiteResultService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(tUiTestsuiteResultService);
        exporter.setServiceInterface(TUiTestsuiteResultService.class);
        return exporter;
    }
    @Bean(name = "/hessian/testPlanUiNewLogService")
    public HessianServiceExporter tUiTestPlanResultService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(tUiTestPlanResultService);
        exporter.setServiceInterface(TUiTestPlanResultService.class);
        return exporter;
    }

    @Bean(name = "/hessian/tUiTestsuiteService")
    public HessianServiceExporter tUiTestsuiteService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(tUiTestsuiteService);
        exporter.setServiceInterface(TUiTestsuiteService.class);
        return exporter;
    }

    @Bean(name = "/hessian/tUiTestcaseService")
    public HessianServiceExporter tUiTestcaseService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(tUiTestcaseService);
        exporter.setServiceInterface(TUiTestcaseService.class);
        return exporter;
    }

    @Bean(name = "/hessian/tUiTestcaseStepService")
    public HessianServiceExporter tUiTestcaseStepService() {
        HessianServiceExporter exporter = new HessianServiceExporter();
        exporter.setService(tUiTestcaseStepService);
        exporter.setServiceInterface(TUiTestcaseStepService.class);
        return exporter;
    }

}
