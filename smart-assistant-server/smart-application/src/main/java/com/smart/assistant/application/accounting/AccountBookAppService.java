package com.smart.assistant.application.accounting;

import com.smart.assistant.application.accounting.dto.AccountBookDTO;
import com.smart.assistant.application.accounting.dto.CreateAccountBookCommand;

import java.util.List;

/**
 * 账本应用服务
 */
public interface AccountBookAppService {

    /**
     * 创建账本
     */
    AccountBookDTO createBook(CreateAccountBookCommand command);

    /**
     * 查询用户的所有账本
     */
    List<AccountBookDTO> listBooks(Long userId);

    /**
     * 获取账本详情
     */
    AccountBookDTO getBook(Long bookId);

    /**
     * 删除账本
     */
    void deleteBook(Long bookId);
}
