package com.rabbit.utils.xxlJob;

import com.rabbit.common.constant.MessageConstants;
import lombok.Data;

import java.util.Date;

/**
 * @author gaoge
 * @date 2022/05/06
 */
@Data
public class XxlJobInfo {
    /**
     * 主键ID
     */
    private Integer id;
    /**
     * 执行器主键ID
     */
    private int jobGroup;
    /**
     * 任务描述
     */
    private String jobDesc;
    /**
     * 添加时间
     */
    private Date addTime;
    /**
     * 更新时间
     */
    private Date updateTime;
    /**
     * 负责人
     */
    private String author;
    /**
     * 报警邮件
     */
    private String alarmEmail;
    /**
     * 调度类型
     */
    private String scheduleType = MessageConstants.SCHEDULE_TYPE;
    /**
     * 调度配置，值含义取决于调度类型
     */
    private String scheduleConf;
    /**
     * 调度过期策略
     */
    private String misfireStrategy =MessageConstants.MISFIRE_STRATEGY;
    /**
     * 执行器路由策略
     */
    private String executorRouteStrategy =MessageConstants.EXECUTOR_ROUTE_STRATEGY;
    /**
     * 执行器，任务Handler名称
     */
    private String executorHandler;
    /**
     * 执行器，任务参数
     */
    private String executorParam;
    /**
     * 阻塞处理策略
     */
    private String executorBlockStrategy =MessageConstants.EXECUTOR_BLOCK_STRATEGY;
    /**
     * 任务执行超时时间，单位秒
     */
    private int executorTimeout;
    /**
     * 失败重试次数
     */
    private int executorFailRetryCount;
    /**
     * GLUE类型	#com.xxl.job.core.glue.GlueTypeEnum
     */
    private String glueType =MessageConstants.GLUE_TYPE;
    /**
     * GLUE源代码
     */
    private String glueSource;
    /**
     * GLUE备注
     */
    private String glueRemark;
    /**
     * GLUE更新时间
     */
    private Date glueUpdatetime;
    /**
     * 子任务ID，多个逗号分隔
     */
    private String childJobId;
    /**
     * 调度状态：0-停止，1-运行
     */
    private int triggerStatus;
    /**
     * 上次调度时间
     */
    private long triggerLastTime;
    /**
     * 下次调度时间
     */
    private long triggerNextTime;


}
