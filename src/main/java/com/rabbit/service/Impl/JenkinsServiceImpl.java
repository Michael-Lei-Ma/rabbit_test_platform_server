package com.rabbit.service.Impl;

import com.rabbit.common.enums.InvokerEnum;
import com.rabbit.model.Job;
import com.rabbit.model.JobParams;
import com.rabbit.model.Project;
import com.rabbit.model.TApiTestPlanResult;
import com.rabbit.service.ExcApiService;
import com.rabbit.service.IJobService;
import com.rabbit.service.JenkinsService;
import com.rabbit.utils.FastJSONHelper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JenkinsServiceImpl implements JenkinsService {


    @Resource
    private IJobService jobService;

    @Resource
    private ExcApiService excApiService;

    @Override
    public String runApiTest(List<Project> projects,Integer env) {
        //没有配置项目和测试任务的场景均默认通过
        if (projects.size() == 0){
            return "没有配置该项目,默认通过";
        }
        List<Job> jobs = jobService.selectJobListByProjects(projects.stream().map(Project::getId).collect(Collectors.toList()),3);
        if (jobs.size() > 0){
            jobs.forEach(o->{
                JobParams jobParams = FastJSONHelper.deserialize(o.getMethodParams(), JobParams.class);
                if (!jobParams.getEnvId().equals(env)){
                    return;
                }
                TApiTestPlanResult result = excApiService.excJob(o, InvokerEnum.JENKINS.getCode());
                if (result.getStatus() != 2){
                    throw new IllegalArgumentException(StringUtils.join("任务执行失败","[",result.getRemark(),"]"));
                }
            });
        }
        return "执行成功";
    }
}
