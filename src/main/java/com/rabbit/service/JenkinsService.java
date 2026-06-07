package com.rabbit.service;

import com.rabbit.model.Project;

import java.util.List;

public interface JenkinsService {

    String runApiTest(List<Project> projects,Integer env);
}
