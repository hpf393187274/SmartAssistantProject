<template>
  <view class="container">
    <view class="header-section">
      <text class="page-title">智慧采集</text>
    </view>

    <!-- 渠道切换 -->
    <view class="channel-tabs">
      <view
        :class="['tab-item', currentChannel === 'ALL' ? 'active' : '']"
        @click="switchChannel('ALL')"
      >
        <text class="tab-text">全部</text>
      </view>
      <view
        :class="['tab-item', currentChannel === 'ONLINE' ? 'active' : '']"
        @click="switchChannel('ONLINE')"
      >
        <text class="tab-text">线上</text>
      </view>
      <view
        :class="['tab-item', currentChannel === 'OFFLINE' ? 'active' : '']"
        @click="switchChannel('OFFLINE')"
      >
        <text class="tab-text">线下(门店)</text>
      </view>
    </view>

    <!-- 快捷操作 -->
    <view class="actions">
      <view class="action-btn primary" @click="createTask">
        <text class="action-text">创建任务</text>
      </view>
      <view class="action-btn secondary" @click="navigateTo('/pages/ai/chat')">
        <text class="action-text">AI采集</text>
      </view>
    </view>

    <!-- 任务列表 -->
    <view class="task-section">
      <text class="section-title">采集任务</text>
      <view class="empty-state">
        <text class="empty-text">暂无采集任务</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'

const currentChannel = ref('ALL')

const switchChannel = (channel: string) => {
  currentChannel.value = channel
}

const navigateTo = (url: string) => {
  uni.navigateTo({ url })
}

const createTask = () => {
  // TODO: 弹出创建任务表单
}
</script>

<style scoped>
.container {
  padding: 32rpx;
}

.header-section {
  margin-bottom: 32rpx;
}

.page-title {
  font-size: 40rpx;
  font-weight: bold;
  color: #333;
}

.channel-tabs {
  display: flex;
  gap: 16rpx;
  margin-bottom: 32rpx;
}

.tab-item {
  padding: 16rpx 32rpx;
  border-radius: 24rpx;
  background: #f0f0f0;
}

.tab-item.active {
  background: #4A90D9;
}

.tab-item.active .tab-text {
  color: #fff;
}

.tab-text {
  font-size: 26rpx;
  color: #666;
}

.actions {
  display: flex;
  gap: 24rpx;
  margin-bottom: 32rpx;
}

.action-btn {
  flex: 1;
  height: 88rpx;
  border-radius: 12rpx;
  display: flex;
  align-items: center;
  justify-content: center;
}

.action-btn.primary {
  background: #4A90D9;
}

.action-btn.secondary {
  background: #52C41A;
}

.action-text {
  color: #fff;
  font-size: 30rpx;
  font-weight: 500;
}

.task-section {
  background: #fff;
  border-radius: 16rpx;
  padding: 32rpx;
}

.section-title {
  font-size: 30rpx;
  font-weight: 600;
  color: #333;
  display: block;
  margin-bottom: 24rpx;
}

.empty-state {
  padding: 60rpx 0;
  text-align: center;
}

.empty-text {
  font-size: 26rpx;
  color: #ccc;
}
</style>
