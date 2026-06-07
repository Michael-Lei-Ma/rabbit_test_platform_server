package com.rabbit.service.Impl;

import com.rabbit.dto.TUiPageDto;
import com.rabbit.dto.board.*;
import com.rabbit.model.*;
import com.rabbit.service.*;
import com.rabbit.utils.DateUtils;
import com.rabbit.utils.FormulaUtils;
import com.rabbit.utils.UserUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class BoardServiceImpl implements BoardService {

    @Resource
    private TUiPageService TUiPageService;

    @Resource
    private TUiTestcaseService tUiTestcaseService;

    @Resource
    private TUiTestsuiteService tUiTestsuiteService;

    @Resource
    private TApiService tApiService;

    @Resource
    private TApiTestcaseService tApiTestcaseService;

    @Resource
    private TApiTestsuiteService tApiTestsuiteService;

    @Resource
    private TUiTestcaseStepService tUiTestcaseStepService;

    @Resource
    private TApiTestcaseStepService tApiTestcaseStepService;

    @Resource
    private TUiTestPlanResultService tUiTestPlanResultService;

    @Resource
    private TApiTestPlanResultService tApiTestPlanResultService;

    @Override
    public PersonalBoardDto personal(Long projectId) {
        //UI:1.新增页面数(t_project_page) 2.新增用例数(t_testcase_ui_new)  3.新增场景数(t_testsuite_ui)
        //API:1.新增接口数(t_api) 2.新增用例数(t_api_testcase)  3.新增场景数(t_testsuite_api)

        //API:用例覆盖率(1.已编写用例的API(t_step_api) 2.未编写用例的API) 场景覆盖率(1.已写入场景的用例(t_testsuite_api、t_suite_case_api) 2.未写入场景的用例)

        //UI:用例覆盖率(1.已编写用例的页面(t_step_ui_new) 2.未编写用例的页面) 场景覆盖率(1.已写入场景的用例(t_testsuite_ui、t_suite_case_ui) 2.未写入场景的用例)
        Date startDay = DateUtils.getStartOfDay(DateUtils.addDays(DateUtils.now(),-7));
        //个人增长数据
        String userName = UserUtil.getLoginUser().getUsername();
        ProjectIncreaseDto projectIncreaseDto = buildIncreaseData(startDay,projectId,userName);
        buildSumData(projectId, userName, projectIncreaseDto);
        ProjectIncreaseRateDto projectIncreaseRateDto = buildIncraseRateData(projectId,userName);
        TaskRunExplainDto taskRunExplainDto = buildRunExplainData(startDay,projectId,userName);
        PersonalBoardDto dto = new PersonalBoardDto();
        dto.setProjectIncreaseDto(projectIncreaseDto);
        dto.setProjectIncreaseRateDto(projectIncreaseRateDto);
        dto.setTaskRunExplainDto(taskRunExplainDto);
        return dto;
    }

    /**
     * 获取个人阶段执行数据
     * @param startDay
     * @param projectId
     * @return
     */
    private TaskRunExplainDto buildRunExplainData(Date startDay, Long projectId, String userName) {
        List<SuiteRunExplainDto> suiteApiRunExplainDtos = tApiTestsuiteService.selectBetweenTimeResult(startDay,projectId);
        List<SuiteRunExplainDto> suiteUIRunExplainDtos = tUiTestsuiteService.selectBetweenTimeResult(startDay,projectId);
        TaskRunExplainDto taskRunExplainDto = new TaskRunExplainDto();
        taskRunExplainDto.setSuiteApiRunExplainDtos(suiteApiRunExplainDtos);
        taskRunExplainDto.setSuiteUIRunExplainDtos(suiteUIRunExplainDtos);
        return taskRunExplainDto;
    }

    /**
     * 增长比例
     * @param projectId
     * @return
     */
    private ProjectIncreaseRateDto buildIncraseRateData(Long projectId, String userName) {
        //UI用例覆盖率
        List<TUiPageDto> pageDtos = TUiPageService.findDtoByProjectId(projectId,userName);
        List<Long> pageIds = pageDtos.stream().map(TUiPageDto::getId).collect(Collectors.toList());
        List<TUiTestcaseStep> stepUiNews = tUiTestcaseStepService.findStepByGroupPageIds(pageIds,userName);
//        已编写用例的页面数
        int inTestCaseUICount = pageDtos.size() == 0 ? 0 : stepUiNews.size();
//        未编写用例的页面数
        int notInTestCaseUICount = FormulaUtils.calcSubtract(BigDecimal.valueOf(pageDtos.size()),BigDecimal.valueOf(inTestCaseUICount)).intValue();
//        用例覆盖率
        String uiTestCaseCaverRageRate = FormulaUtils.calcRatePercent(BigDecimal.valueOf(inTestCaseUICount),BigDecimal.valueOf(pageDtos.size()));
        List<TUiTestcase> testcaseUiNews = tUiTestcaseService.findByCaseTypeAndProjectId(1L,projectId,userName);
        int UiCaseCount = testcaseUiNews.size();
        List<Long> testcaseUIIds = testcaseUiNews.stream().map(TUiTestcase::getId).collect(Collectors.toList());
        List<TUiTestsuite> tUiTestsuiteList = tUiTestsuiteService.findByProjectId(projectId,userName);
        List<Long> testSuitUIIds = tUiTestsuiteList.stream().map(TUiTestsuite::getId).collect(Collectors.toList());
        List<TUiTestsuite> testsuiteUis = tUiTestsuiteService.selectSuitUiBySuitGroupCaseId(testSuitUIIds,testcaseUIIds);
        //已写入场景的UI用例数量
        int inSuitTestcaseUICount =testSuitUIIds.size() == 0 || testcaseUIIds.size() == 0 ? 0 : testsuiteUis.size();
        //未写入场景的UI用例数量
        int notInSuitTestcaseUICount = FormulaUtils.calcSubtract(BigDecimal.valueOf(testcaseUiNews.size()),BigDecimal.valueOf(inSuitTestcaseUICount)).intValue();
        // 场景覆盖率
        String uiSuiteCaverRageRate = FormulaUtils.calcRatePercent(new BigDecimal(inSuitTestcaseUICount),new BigDecimal(UiCaseCount));
        //API
        List<TApi> allTapis = tApiService.findByProjectId(projectId,userName);
        //已完成接口
        List<TApi> complateTapis = allTapis.stream().filter(o->o.getStatus().equals(1)).collect(Collectors.toList());
        List<Long> tapiIds = allTapis.stream().map(TApi::getId).collect(Collectors.toList());
        List<TApiTestcase> testcaseApis = tApiTestcaseService.findByCaseTypeAndProjectId(1,projectId,userName);
        List<Long> apiCaseIds = testcaseApis.stream().map(TApiTestcase::getId).collect(Collectors.toList());
        List<TApiTestcaseStep> stepApis = tApiTestcaseStepService.selectStepGroupTapiId(tapiIds,apiCaseIds,userName);
        //已写入用例的接口
        int inStepApiCount = tapiIds.size() == 0 || apiCaseIds.size() == 0 ? 0: stepApis.size();
        //未写入用例的接口
        int notInStepApiCount = FormulaUtils.calcSubtract(BigDecimal.valueOf(allTapis.size()),BigDecimal.valueOf(inStepApiCount)).intValue();
        //用例覆盖率
        String apiTestCaseCaverRageRate = FormulaUtils.calcRatePercent(BigDecimal.valueOf(inStepApiCount),BigDecimal.valueOf(allTapis.size()));
        //所有场景
        List<TApiTestsuite> tApiTestsuiteList = tApiTestsuiteService.findByProjectId(projectId,userName);
        List<Long> apiSuitIds = tApiTestsuiteList.stream().map(TApiTestsuite::getId).collect(Collectors.toList());

        List<TApiTestsuite> testsuiteApis = tApiTestcaseService.selectSuitApiBySuitGroupCaseId(apiSuitIds,apiCaseIds);
        //已写入场景的API用例数量
        int inSuitApiCaseCount = apiSuitIds.size() == 0 || apiCaseIds.size() == 0 ? 0 : testsuiteApis.size();
        //未写入场景的API用例数量
        int notInSuitApiCaseCount = FormulaUtils.calcSubtract(BigDecimal.valueOf(testcaseApis.size()),BigDecimal.valueOf(inSuitApiCaseCount)).intValue();
        //场景覆盖率
        String apiSuiteCaverRageRate = FormulaUtils.calcRatePercent(BigDecimal.valueOf(inSuitApiCaseCount),BigDecimal.valueOf(testcaseApis.size()));

        String apiComplateRate = FormulaUtils.calcRatePercent(BigDecimal.valueOf(complateTapis.size()),BigDecimal.valueOf(allTapis.size()));

        ProjectIncreaseRateDto projectIncreaseRateDto = new ProjectIncreaseRateDto();
        projectIncreaseRateDto.setInTestCaseUICount(inTestCaseUICount);
        projectIncreaseRateDto.setNotInTestCaseUICount(notInTestCaseUICount);
        projectIncreaseRateDto.setUiTestCaseCaverRageRate(uiTestCaseCaverRageRate);
        projectIncreaseRateDto.setInSuitTestcaseUICount(inSuitTestcaseUICount);
        projectIncreaseRateDto.setNotInSuitTestcaseUICount(notInSuitTestcaseUICount);
        projectIncreaseRateDto.setUiSuiteCaverRageRate(uiSuiteCaverRageRate);
        projectIncreaseRateDto.setInStepApiCount(inStepApiCount);
        projectIncreaseRateDto.setNotInStepApiCount(notInStepApiCount);
        projectIncreaseRateDto.setApiTestCaseCaverRageRate(apiTestCaseCaverRageRate);
        projectIncreaseRateDto.setInSuitApiCaseCount(inSuitApiCaseCount);
        projectIncreaseRateDto.setNotInSuitApiCaseCount(notInSuitApiCaseCount);
        projectIncreaseRateDto.setApiSuiteCaverRageRate(apiSuiteCaverRageRate);
        projectIncreaseRateDto.setApiComplateRate(apiComplateRate);
        return projectIncreaseRateDto;
    }
    /**
     * 总数据
     * @param projectId
     * @return
     */
    private ProjectIncreaseDto buildSumData(Long projectId, String userName,ProjectIncreaseDto projectIncreaseDto) {

        List<TUiPage> TUiPages = TUiPageService.selectBetweenTimePages(null,projectId,userName);
//       总页面数量
        int pageCount = TUiPages.size();
        List<TUiTestcase> tUiTestcases = tUiTestcaseService.selectBetweenTimeCases(null,projectId,userName);
//       总用例数
        int testCaseUICount = tUiTestcases.size();
        List<TUiTestsuite> tUiTestsuites = tUiTestsuiteService.selectBetweenTimeSuites(null,projectId,userName);
//        总场景数量
        int suiteCount = tUiTestsuites.size();
        List<TApi> tapis = tApiService.selectBetweenTimeApis(null,projectId,userName);
//        总接口数
        int tapiCount = tapis.size();
        List<TApiTestcase> tApiTestcases = tApiTestcaseService.selectBetweenTimeApiCases(null,projectId,userName);
//        总用例数
        int testCaseApiCount = tApiTestcases.size();
        List<TApiTestsuite> tApiTestsuites = tApiTestsuiteService.selectBetweenTimeApiSuites(null,projectId,userName);
//        总场景数
        int apiSuiteCount = tApiTestsuites.size();
        if (projectIncreaseDto == null){
            projectIncreaseDto = new ProjectIncreaseDto();
        }
        projectIncreaseDto.setPageCount(pageCount);
        projectIncreaseDto.setTestCaseUICount(testCaseUICount);
        projectIncreaseDto.setSuiteCount(suiteCount);
        projectIncreaseDto.setTapiCount(tapiCount);
        projectIncreaseDto.setTestCaseApiCount(testCaseApiCount);
        projectIncreaseDto.setApiSuiteCount(apiSuiteCount);
        return projectIncreaseDto;
    }
    /**
     * 增长数据
     * @param startDay
     * @param projectId
     * @return
     */
    private ProjectIncreaseDto buildIncreaseData(Date startDay, Long projectId, String userName) {

        List<TUiPage> TUiPages = TUiPageService.selectBetweenTimePages(startDay,projectId,userName);
//        新增页面数量
        int pageCount = TUiPages.size();
        List<TUiTestcase> tUiTestcases = tUiTestcaseService.selectBetweenTimeCases(startDay,projectId,userName);
//       新增用例数
        int testCaseUICount = tUiTestcases.size();
        List<TUiTestsuite> tUiTestsuites = tUiTestsuiteService.selectBetweenTimeSuites(startDay,projectId,userName);
//        新增场景数量
        int suiteCount = tUiTestsuites.size();
        List<TApi> tapis = tApiService.selectBetweenTimeApis(startDay,projectId,userName);
//        新增接口数
        int tapiCount = tapis.size();
        List<TApiTestcase> tApiTestcases = tApiTestcaseService.selectBetweenTimeApiCases(startDay,projectId,userName);
//        新增用例数
        int testCaseApiCount = tApiTestcases.size();
        List<TApiTestsuite> tApiTestsuites = tApiTestsuiteService.selectBetweenTimeApiSuites(startDay,projectId,userName);
//        新增场景数
        int apiSuiteCount = tApiTestsuites.size();
        ProjectIncreaseDto projectIncreaseDto = new ProjectIncreaseDto();
        projectIncreaseDto.setPageIncreaseCount(pageCount);
        projectIncreaseDto.setTestCaseIncreaseCount(testCaseUICount);
        projectIncreaseDto.setSuiteIncreaseCount(suiteCount);
        projectIncreaseDto.setTapiIncreaseCount(tapiCount);
        projectIncreaseDto.setTestCaseApiIncreaseCount(testCaseApiCount);
        projectIncreaseDto.setApiSuiteIncreaseCount(apiSuiteCount);
        return projectIncreaseDto;
    }

    @Override
    public GroupBoardDto group(Long projectId) {
        //  API总数 API用例总数 API场景数 UI页面数 UI用例数 UI场景数量
        // 项目增长情况 API增长情况 1.最近7天接口总增长数 2.最近7天接口用例增长情况 3.最近7天接口场景用例增长情况
        // 项目增长情况 UI增长情况  1.最近7天页面总增长数 2.最近7天UI用例增长情况 3.最近7天UI场景用例增长情况
        //个人贡献数据 API增长情况 1.最近7天接口总增长数 2.最近7天接口用例增长情况 3.最近7天接口场景用例增长情况
        //个人贡献数据 UI增长情况  1.最近7天页面总增长数 2.最近7天UI用例增长情况 3.最近7天UI场景用例增长情况
        //任务执行情况 个人看板的拿出来用
        Date startDay = DateUtils.getStartOfDay(DateUtils.addDays(DateUtils.now(),-7));

        //项目整体情况
        ProjectIncreaseDto projectIncreaseDto = buildIncreaseData(null,projectId,null);
        //项目个人阶段增长数据
        ProjectIncreaseDto personalIncreaseDto = buildIncreaseData(startDay,projectId,UserUtil.getLoginUser().getUsername());
        personalIncreaseDto = buildSumData(projectId,UserUtil.getLoginUser().getUsername(),personalIncreaseDto);
        //项目整体阶段增长数据
        ProjectIncreaseDto projectStageIncreaseDto = buildIncreaseData(startDay,projectId,null);
        projectStageIncreaseDto = buildSumData(projectId,null,projectStageIncreaseDto);
        //任务执行情况
        TaskRunExplainDto taskRunExplainDto = buildRunExplainData(startDay,projectId,null);
        GroupBoardDto groupBoardDto = new GroupBoardDto();
        groupBoardDto.setProjectSumDto(projectIncreaseDto);
        groupBoardDto.setProjectStageIncreaseSumDto(projectStageIncreaseDto);
        groupBoardDto.setProjectPersonalIncreaseSumDto(personalIncreaseDto);
        groupBoardDto.setTaskRunExplainDto(taskRunExplainDto);
        return groupBoardDto;
    }

    @Override
    public IndexBoardDto index(Long projectId) {
        //项目整体情况 总数
        ProjectIncreaseDto projectIncreaseDto = buildSumData(projectId,null,null);
        //单位时间内新增情况
        Date startDay = DateUtils.getStartOfDay(DateUtils.addDays(DateUtils.now(),-7));
        ProjectIncreaseDto projectStageIncreaseDto = buildIncreaseData(startDay,projectId,null);
        //单位时间新增比例
        ProjectIncreaseRateDto projectIncreaseRateDto = buildIncraseRateData(projectId,null);

        IndexObjDto uiDto = buildIndexUIDto(projectIncreaseDto,projectStageIncreaseDto,projectIncreaseRateDto);
        IndexObjDto apiDto = buildIndexApiDto(projectIncreaseDto,projectStageIncreaseDto,projectIncreaseRateDto);
        IndexObjDto appDto = buildIndexAppDto(projectIncreaseDto,projectStageIncreaseDto,projectIncreaseRateDto);

        //任务执行情况
        TaskRunExplainDto taskRunExplainDto = buildRunExplainData(startDay,projectId,null);
        IndexBoardDto indexBoardDto = new IndexBoardDto();
        indexBoardDto.setUiIndexDto(uiDto);
        indexBoardDto.setApiIndexDto(apiDto);
        indexBoardDto.setAppIndexDto(appDto);
        indexBoardDto.setTaskRunExplainDto(taskRunExplainDto);
        return indexBoardDto;

    }
    /**
     * 构建首页API自动化统计
     * @param projectIncreaseDto
     * @param projectIncreaseRateDto
     * @return
     */
    private IndexObjDto buildIndexApiDto(ProjectIncreaseDto projectIncreaseDto,ProjectIncreaseDto projectStageIncreaseDto,
                                         ProjectIncreaseRateDto projectIncreaseRateDto) {

        IndexObjDto apiDto = new IndexObjDto();
        apiDto.setCount(projectIncreaseDto.getTapiCount());
        apiDto.setTestCaseCount(projectIncreaseDto.getTestCaseApiCount());
        apiDto.setSuiteCount(projectIncreaseDto.getApiSuiteCount());
        apiDto.setIncreaseObjCount(projectStageIncreaseDto.getTapiIncreaseCount());
        apiDto.setIncreaseTestCaseCount(projectStageIncreaseDto.getTestCaseApiIncreaseCount());
        apiDto.setIncreaseSuiteCount(projectStageIncreaseDto.getApiSuiteIncreaseCount());
        apiDto.setTestCaseCaverRageRate(projectIncreaseRateDto.getApiTestCaseCaverRageRate());
        apiDto.setSuiteCaverRageRate(projectIncreaseRateDto.getApiSuiteCaverRageRate());
        apiDto.setApiComplateRate(projectIncreaseRateDto.getApiComplateRate());
        return apiDto;
    }

    /**
     * 构建首页UI自动化统计
     * @param projectIncreaseDto
     * @param projectStageIncreaseDto
     * @param projectIncreaseRateDto
     * @return
     */
    private IndexObjDto buildIndexUIDto(ProjectIncreaseDto projectIncreaseDto,ProjectIncreaseDto projectStageIncreaseDto,
                                        ProjectIncreaseRateDto projectIncreaseRateDto) {
        IndexObjDto uiDto = new IndexObjDto();
        uiDto.setCount(projectIncreaseDto.getPageCount());
        uiDto.setSuiteCount(projectIncreaseDto.getSuiteCount());
        uiDto.setTestCaseCount(projectIncreaseDto.getTestCaseUICount());
        uiDto.setIncreaseObjCount(projectStageIncreaseDto.getPageIncreaseCount());
        uiDto.setIncreaseTestCaseCount(projectStageIncreaseDto.getTestCaseIncreaseCount());
        uiDto.setIncreaseSuiteCount(projectStageIncreaseDto.getSuiteIncreaseCount());
        uiDto.setTestCaseCaverRageRate(projectIncreaseRateDto.getUiTestCaseCaverRageRate());
        uiDto.setSuiteCaverRageRate(projectIncreaseRateDto.getUiSuiteCaverRageRate());
        return uiDto;
    }

    /**
     * 构建首页UI自动化统计
     * @param projectIncreaseDto
     * @param projectStageIncreaseDto
     * @param projectIncreaseRateDto
     * @return
     */
    private IndexObjDto buildIndexAppDto(ProjectIncreaseDto projectIncreaseDto,ProjectIncreaseDto projectStageIncreaseDto,
                                        ProjectIncreaseRateDto projectIncreaseRateDto) {
        IndexObjDto appDto = new IndexObjDto();
        appDto.setCount(0);
        appDto.setSuiteCount(0);
        appDto.setTestCaseCount(0);
        appDto.setIncreaseObjCount(0);
        appDto.setIncreaseTestCaseCount(0);
        appDto.setIncreaseSuiteCount(0);
        appDto.setTestCaseCaverRageRate(StringUtils.join(0,"%"));
        appDto.setSuiteCaverRageRate(StringUtils.join(0,"%"));
        return appDto;
    }



}
