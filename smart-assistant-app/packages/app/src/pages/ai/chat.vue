<template>
  <view class="chat-container">
    <!-- 场景选择 -->
    <view v-if="!currentScene" class="scene-selector">
      <text class="scene-title">选择AI助手场景</text>
      <view class="scene-list">
        <view class="scene-item" @click="selectScene('ACCOUNTING')">
          <text class="scene-icon">💰</text>
          <text class="scene-name">AI记账</text>
          <text class="scene-desc">通过对话完成记账</text>
        </view>
        <view class="scene-item" @click="selectScene('COLLECTOR')">
          <text class="scene-icon">📋</text>
          <text class="scene-name">AI采集</text>
          <text class="scene-desc">智能创建采集任务</text>
        </view>
      </view>
    </view>

    <!-- 聊天界面 -->
    <view v-else class="chat-main">
      <!-- 消息列表 -->
      <scroll-view class="message-list" scroll-y :scroll-top="scrollTop">
        <view
          v-for="msg in messages"
          :key="msg.id"
          :class="['message-item', msg.role === 'USER' ? 'user' : 'assistant']"
        >
          <view class="message-bubble">
            <text class="message-text">{{ msg.content }}</text>
          </view>
        </view>
      </scroll-view>

      <!-- 输入区域 -->
      <view class="input-area">
        <input
          v-model="inputText"
          class="chat-input"
          placeholder="输入消息..."
          @confirm="sendMessage"
        />
        <view class="send-btn" @click="sendMessage">
          <text class="send-text">发送</text>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'

interface ChatMessage {
  id: number
  role: 'USER' | 'ASSISTANT'
  content: string
}

const currentScene = ref<string>('')
const messages = reactive<ChatMessage[]>([])
const inputText = ref('')
const scrollTop = ref(0)
const conversationId = ref<number | null>(null)

const selectScene = (scene: string) => {
  currentScene.value = scene
  // TODO: 调用API创建会话
  messages.push({
    id: Date.now(),
    role: 'ASSISTANT',
    content: scene === 'ACCOUNTING'
      ? '你好！我是AI记账助手，告诉我你的消费或收入，我帮你记录。例如："今天午饭花了35元"'
      : '你好！我是AI采集助手，告诉我你需要采集什么数据，我帮你创建任务。'
  })
}

const sendMessage = () => {
  if (!inputText.value.trim()) return

  messages.push({
    id: Date.now(),
    role: 'USER',
    content: inputText.value
  })

  // TODO: 调用后端AI对话接口
  const userMsg = inputText.value
  inputText.value = ''

  // 模拟AI回复
  setTimeout(() => {
    messages.push({
      id: Date.now(),
      role: 'ASSISTANT',
      content: `收到：${userMsg}。正在处理中...`
    })
    scrollTop.value += 200
  }, 500)
}
</script>

<style scoped>
.chat-container {
  height: 100vh;
  display: flex;
  flex-direction: column;
}

.scene-selector {
  padding: 60rpx 32rpx;
}

.scene-title {
  font-size: 36rpx;
  font-weight: bold;
  text-align: center;
  display: block;
  margin-bottom: 48rpx;
}

.scene-list {
  display: flex;
  flex-direction: column;
  gap: 24rpx;
}

.scene-item {
  background: #fff;
  border-radius: 16rpx;
  padding: 40rpx 32rpx;
  box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.06);
}

.scene-icon {
  font-size: 48rpx;
  display: block;
}

.scene-name {
  font-size: 32rpx;
  font-weight: 600;
  margin-top: 12rpx;
  display: block;
}

.scene-desc {
  font-size: 24rpx;
  color: #999;
  margin-top: 8rpx;
  display: block;
}

.chat-main {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.message-list {
  flex: 1;
  padding: 24rpx;
}

.message-item {
  margin-bottom: 24rpx;
  display: flex;
}

.message-item.user {
  justify-content: flex-end;
}

.message-item.assistant {
  justify-content: flex-start;
}

.message-bubble {
  max-width: 70%;
  padding: 20rpx 28rpx;
  border-radius: 16rpx;
}

.message-item.user .message-bubble {
  background: #4A90D9;
  color: #fff;
}

.message-item.assistant .message-bubble {
  background: #fff;
  color: #333;
}

.message-text {
  font-size: 28rpx;
  line-height: 1.5;
}

.input-area {
  display: flex;
  align-items: center;
  padding: 16rpx 24rpx;
  background: #fff;
  border-top: 1rpx solid #eee;
  gap: 16rpx;
}

.chat-input {
  flex: 1;
  height: 72rpx;
  padding: 0 24rpx;
  background: #f5f5f5;
  border-radius: 36rpx;
  font-size: 28rpx;
}

.send-btn {
  width: 120rpx;
  height: 72rpx;
  background: #4A90D9;
  border-radius: 36rpx;
  display: flex;
  align-items: center;
  justify-content: center;
}

.send-text {
  color: #fff;
  font-size: 28rpx;
}
</style>
