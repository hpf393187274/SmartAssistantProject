package com.smart.assistant.domain.accounting.repository;

import com.smart.assistant.domain.accounting.entity.Transaction;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 交易记录仓储接口
 */
public interface TransactionRepository {

    Transaction save(Transaction transaction);

    Optional<Transaction> findById(Long id);

    List<Transaction> findByBookId(Long bookId);

    List<Transaction> findByBookIdAndTimeBetween(Long bookId, LocalDateTime start, LocalDateTime end);

    void deleteById(Long id);
}
