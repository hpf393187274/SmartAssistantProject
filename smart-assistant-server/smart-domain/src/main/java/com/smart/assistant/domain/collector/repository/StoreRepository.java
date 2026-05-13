package com.smart.assistant.domain.collector.repository;

import com.smart.assistant.domain.collector.entity.Store;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * 门店仓储接口
 */
public interface StoreRepository {

    Store save(Store store);

    Optional<Store> findById(Long id);

    List<Store> findByType(String type);

    List<Store> findNearby(BigDecimal longitude, BigDecimal latitude, Double radiusKm);

    List<Store> findAll();
}
