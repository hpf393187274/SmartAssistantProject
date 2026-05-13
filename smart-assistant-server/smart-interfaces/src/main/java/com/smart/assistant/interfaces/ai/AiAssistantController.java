package com.smart.assistant.interfaces.ai;

import com.smart.assistant.application.ai.AiAssistantAppService;
import com.smart.assistant.application.ai.dto.*;
import com.smart.assistant.common.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * AI助手接口 - 统一多轮对话入口（支持AI记账和AI采集）
 */
@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiAssistantController {

    private final AiAssistantAppService aiAssistantAppService;

    /**
     * 创建AI会话
     */
    @PostMapping("/conversations")
    public Result<AiConversationDTO> createConversation(@Valid @RequestBody CreateConversationCommand command) {
        return Result.success(aiAssistantAppService.createConversation(command));
    }

    /**
     * 发送消息（多轮对话）
     */
    @PostMapping("/chat")
    public Result<AiChatResponse> chat(@Valid @RequestBody AiChatRequest request) {
        return Result.success(aiAssistantAppService.chat(request));
    }

    /**
     * 获取会话详情（含消息历史）
     */
    @GetMapping("/conversations/{conversationId}")
    public Result<AiConversationDTO> getConversation(@PathVariable Long conversationId) {
        return Result.success(aiAssistantAppService.getConversation(conversationId));
    }

    /**
     * 获取用户的会话列表
     */
    @GetMapping("/conversations")
    public Result<List<AiConversationDTO>> listConversations(
            @RequestParam Long userId,
            @RequestParam(required = false) String scene) {
        return Result.success(aiAssistantAppService.listConversations(userId, scene));
    }

    /**
     * 结束会话
     */
    @PutMapping("/conversations/{conversationId}/complete")
    public Result<Void> completeConversation(@PathVariable Long conversationId) {
        aiAssistantAppService.completeConversation(conversationId);
        return Result.success();
    }
}
