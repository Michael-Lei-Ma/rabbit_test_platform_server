package com.rabbit.controller;

import com.rabbit.model.Project;
import com.rabbit.model.ResponseInfo;
import com.rabbit.service.JenkinsService;
import com.rabbit.service.ProjectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/jenkins")
@Api(tags = "jenkins调用类")
public class JenkinsController {

    @Resource
    private JenkinsService jenkinsService;

    @Resource
    private ProjectService projectService;


    @PostMapping("/runApiTest")
    @ApiOperation(value = "启动测试接口")
    public ResponseInfo runApiTest(@RequestParam(value = "projectName") String projectName,@RequestParam(value = "env") Integer env) {
        List<Project> projects = projectService.findByProjectName(projectName);
        return new ResponseInfo(true, jenkinsService.runApiTest(projects,env));
    }
}
