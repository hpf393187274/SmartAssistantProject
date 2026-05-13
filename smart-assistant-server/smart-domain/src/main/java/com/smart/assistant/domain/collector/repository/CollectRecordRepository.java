package com.smart.assistant.domain.collector.repository;

import com.smart.assistant.domain.collector.entity.CollectRecord;

import java.util.List;
import java.util.Optional;

/**
 * 采集记录仓储接口
 */
public interface CollectRecordRepository {

    CollectRecord save(CollectRecord record);

    Optional<CollectRecord> findById(Long id);

    List<CollectRecord> findByTaskId(Long taskId);

    List<CollectRecord> findByUserId(Long userId);

    List<CollectRecord> findByStoreId(Long storeId);

    List<CollectRecord> findByChannel(String channel);
}
