package com.smart.assistant.interfaces.accounting;

import com.smart.assistant.application.accounting.AccountBookAppService;
import com.smart.assistant.application.accounting.dto.AccountBookDTO;
import com.smart.assistant.application.accounting.dto.CreateAccountBookCommand;
import com.smart.assistant.common.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 账本管理接口
 */
@RestController
@RequestMapping("/api/accounting/books")
@RequiredArgsConstructor
public class AccountBookController {

    private final AccountBookAppService accountBookAppService;

    /**
     * 创建账本
     */
    @PostMapping
    public Result<AccountBookDTO> createBook(@Valid @RequestBody CreateAccountBookCommand command) {
        return Result.success(accountBookAppService.createBook(command));
    }

    /**
     * 查询用户的所有账本
     */
    @GetMapping
    public Result<List<AccountBookDTO>> listBooks(@RequestParam Long userId) {
        return Result.success(accountBookAppService.listBooks(userId));
    }

    /**
     * 获取账本详情
     */
    @GetMapping("/{bookId}")
    public Result<AccountBookDTO> getBook(@PathVariable Long bookId) {
        return Result.success(accountBookAppService.getBook(bookId));
    }

    /**
     * 删除账本
     */
    @DeleteMapping("/{bookId}")
    public Result<Void> deleteBook(@PathVariable Long bookId) {
        accountBookAppService.deleteBook(bookId);
        return Result.success();
    }
}
