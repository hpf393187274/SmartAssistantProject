package com.smart.assistant.domain.collector.repository;

import com.smart.assistant.domain.collector.entity.CollectTask;

import java.util.List;
import java.util.Optional;

/**
 * 采集任务仓储接口
 */
public interface CollectTaskRepository {

    CollectTask save(CollectTask task);

    Optional<CollectTask> findById(Long id);

    List<CollectTask> findByUserId(Long userId);

    List<CollectTask> findByUserIdAndStatus(Long userId, String status);

    List<CollectTask> findByChannel(String channel);

    void updateStatus(Long id, String status);
}
