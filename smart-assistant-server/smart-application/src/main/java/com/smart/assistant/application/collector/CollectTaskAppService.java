package com.smart.assistant.application.collector;

import com.smart.assistant.application.collector.dto.CollectTaskDTO;
import com.smart.assistant.application.collector.dto.CreateCollectTaskCommand;

import java.util.List;

/**
 * 采集任务应用服务
 */
public interface CollectTaskAppService {

    /**
     * 创建采集任务
     */
    CollectTaskDTO createTask(CreateCollectTaskCommand command);

    /**
     * 查询用户的采集任务列表
     */
    List<CollectTaskDTO> listTasks(Long userId, String status);

    /**
     * 获取任务详情
     */
    CollectTaskDTO getTask(Long taskId);

    /**
     * 完成任务
     */
    void completeTask(Long taskId);

    /**
     * 取消任务
     */
    void cancelTask(Long taskId);
}
