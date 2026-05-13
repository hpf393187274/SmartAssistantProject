package com.smart.assistant.domain.accounting.repository;

import com.smart.assistant.domain.accounting.entity.AccountBook;

import java.util.List;
import java.util.Optional;

/**
 * 账本仓储接口
 */
public interface AccountBookRepository {

    AccountBook save(AccountBook accountBook);

    Optional<AccountBook> findById(Long id);

    List<AccountBook> findByUserId(Long userId);

    Optional<AccountBook> findDefaultByUserId(Long userId);

    void deleteById(Long id);
}
