package com.smart.assistant.interfaces.collector;

import com.smart.assistant.application.collector.CollectTaskAppService;
import com.smart.assistant.application.collector.dto.CollectTaskDTO;
import com.smart.assistant.application.collector.dto.CreateCollectTaskCommand;
import com.smart.assistant.common.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 采集任务接口
 */
@RestController
@RequestMapping("/api/collector/tasks")
@RequiredArgsConstructor
public class CollectTaskController {

    private final CollectTaskAppService collectTaskAppService;

    /**
     * 创建采集任务
     */
    @PostMapping
    public Result<CollectTaskDTO> createTask(@Valid @RequestBody CreateCollectTaskCommand command) {
        return Result.success(collectTaskAppService.createTask(command));
    }

    /**
     * 查询采集任务列表
     */
    @GetMapping
    public Result<List<CollectTaskDTO>> listTasks(
            @RequestParam Long userId,
            @RequestParam(required = false) String status) {
        return Result.success(collectTaskAppService.listTasks(userId, status));
    }

    /**
     * 获取任务详情
     */
    @GetMapping("/{taskId}")
    public Result<CollectTaskDTO> getTask(@PathVariable Long taskId) {
        return Result.success(collectTaskAppService.getTask(taskId));
    }

    /**
     * 完成任务
     */
    @PutMapping("/{taskId}/complete")
    public Result<Void> completeTask(@PathVariable Long taskId) {
        collectTaskAppService.completeTask(taskId);
        return Result.success();
    }

    /**
     * 取消任务
     */
    @PutMapping("/{taskId}/cancel")
    public Result<Void> cancelTask(@PathVariable Long taskId) {
        collectTaskAppService.cancelTask(taskId);
        return Result.success();
    }
}
