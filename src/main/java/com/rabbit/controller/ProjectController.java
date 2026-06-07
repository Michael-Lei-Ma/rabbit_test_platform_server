package com.rabbit.controller;

import com.github.pagehelper.PageInfo;
import com.rabbit.dto.sys.ProjectSaveForm;
import com.rabbit.model.ErrorInfo;
import com.rabbit.model.Project;
import com.rabbit.model.ResponseInfo;
import com.rabbit.service.ProjectService;
import com.rabbit.utils.FastJSONHelper;
import com.rabbit.utils.UserUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 项目相关接口
 */
@Slf4j
@RestController
@RequestMapping("/projects")
@Api(tags = "系统管理-项目相关接口")
public class ProjectController {

    @Autowired
    private ProjectService projectService;


    //	查询所有项目
    @GetMapping("/all")
    @ApiOperation("项目列表-不分页")
    public ResponseInfo getAll() {
        return new ResponseInfo(true, projectService.findAll());
    }

    @GetMapping("/listPage")
    @ApiOperation("项目列表-分页")
    public ResponseInfo getPageList(@RequestParam(value = "pageNum") int pageNum,
                                    @RequestParam(value = "pageSize") int pageSize,
                                    @RequestParam(value = "serchData",
                                            defaultValue = "{\"projectName\":\"\",\"description\":\"\"}") String serchData) {
        Project project = FastJSONHelper.deserialize(serchData,Project.class);
        PageInfo pageInfo = projectService.findByAllwithPage(pageNum, pageSize, project);
        return new ResponseInfo(true, pageInfo);
    }

    @PostMapping("/add")
    @ApiModelProperty(value = "添加项目")
    public ResponseInfo savaProject(@RequestBody @Valid ProjectSaveForm project) {

        List<Project> projects = projectService.findByProjectName(project.getProjectName());
        if (projects.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, project.getProjectName() + "已存在"));
        }
        project.setCreateBy(UserUtil.getLoginUser().getUsername());
        project.setUpdateBy(UserUtil.getLoginUser().getUsername());
        projectService.insertSelective(project);
        return new ResponseInfo(true, "保存项目成功");
    }

    @Deprecated
    @PutMapping("/edit")
    public ResponseInfo editProject1(@RequestBody Project project) {
        List<Project> projects = projectService.findByProjectNameAndIdNot(project.getProjectName(), project.getId());
        if (projects.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, project.getProjectName() + "已存在"));
        }
        project.setUpdateBy(UserUtil.getLoginUser().getUsername());
        projectService.updateByPrimaryKey(project);
        return new ResponseInfo(true, "修改项目成功");
    }


    @PostMapping("/edit")
    @ApiModelProperty(value = "修改项目")
    public ResponseInfo editProject(@RequestBody @Valid ProjectSaveForm project) {
        List<Project> projects = projectService.findByProjectNameAndIdNot(project.getProjectName(), project.getId());
        if (projects.size() > 0) {
            return new ResponseInfo(false, new ErrorInfo(520, project.getProjectName() + "已存在"));
        }
        project.setUpdateBy(UserUtil.getLoginUser().getUsername());
        projectService.updateByPrimaryKeySelective(project);
        return new ResponseInfo(true, "修改项目成功");
    }


    @Deprecated
    @PostMapping("/remove")
    public ResponseInfo delProject1(@RequestBody Project project) {
        projectService.deleteByPrimaryKey(project.getId());
        return new ResponseInfo(true, "删除项目成功");
    }

    @PostMapping("/del")
    @ApiModelProperty(value = "删除项目")
    public ResponseInfo delProject(@RequestParam (value = "id") Long id) {
        projectService.deleteByPrimaryKey(id);
        return new ResponseInfo(true, "删除项目成功");
    }

}
