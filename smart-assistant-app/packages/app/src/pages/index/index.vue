<template>
  <view class="container">
    <view class="header">
      <text class="title">智慧助手</text>
      <text class="subtitle">智慧记账 & 智慧采集</text>
    </view>

    <view class="modules">
      <view class="module-card" @click="navigateTo('/pages/accounting/index')">
        <text class="module-icon">📊</text>
        <text class="module-title">智慧记账</text>
        <text class="module-desc">多账本管理，AI智能记账</text>
      </view>

      <view class="module-card" @click="navigateTo('/pages/collector/index')">
        <text class="module-icon">📋</text>
        <text class="module-title">智慧采集</text>
        <text class="module-desc">线上线下数据采集</text>
      </view>

      <view class="module-card" @click="navigateTo('/pages/ai/chat')">
        <text class="module-icon">🤖</text>
        <text class="module-title">AI助手</text>
        <text class="module-desc">多轮对话，智能辅助</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
const navigateTo = (url: string) => {
  uni.navigateTo({ url })
}
</script>

<style scoped>
.container {
  padding: 32rpx;
}

.header {
  text-align: center;
  padding: 60rpx 0;
}

.title {
  font-size: 48rpx;
  font-weight: bold;
  color: #333;
  display: block;
}

.subtitle {
  font-size: 28rpx;
  color: #999;
  margin-top: 12rpx;
  display: block;
}

.modules {
  display: flex;
  flex-direction: column;
  gap: 24rpx;
}

.module-card {
  background: #ffffff;
  border-radius: 16rpx;
  padding: 40rpx 32rpx;
  box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.08);
}

.module-icon {
  font-size: 48rpx;
  display: block;
}

.module-title {
  font-size: 34rpx;
  font-weight: 600;
  color: #333;
  margin-top: 16rpx;
  display: block;
}

.module-desc {
  font-size: 26rpx;
  color: #999;
  margin-top: 8rpx;
  display: block;
}
</style>
