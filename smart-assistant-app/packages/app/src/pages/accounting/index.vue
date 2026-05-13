<template>
  <view class="container">
    <view class="header-section">
      <text class="page-title">智慧记账</text>
      <view class="book-selector" @click="navigateTo('/pages/accounting/book-list')">
        <text class="current-book">{{ currentBookName }}</text>
        <text class="arrow">›</text>
      </view>
    </view>

    <!-- 快捷操作 -->
    <view class="actions">
      <view class="action-btn primary" @click="navigateTo('/pages/accounting/add-record')">
        <text class="action-text">记一笔</text>
      </view>
      <view class="action-btn secondary" @click="navigateTo('/pages/ai/chat')">
        <text class="action-text">AI记账</text>
      </view>
    </view>

    <!-- 今日概览 -->
    <view class="overview-card">
      <text class="overview-title">今日概览</text>
      <view class="overview-row">
        <view class="overview-item">
          <text class="overview-label">收入</text>
          <text class="overview-amount income">+0.00</text>
        </view>
        <view class="overview-item">
          <text class="overview-label">支出</text>
          <text class="overview-amount expense">-0.00</text>
        </view>
      </view>
    </view>

    <!-- 最近记录 -->
    <view class="records-section">
      <text class="section-title">最近记录</text>
      <view class="empty-state">
        <text class="empty-text">暂无记录，快去记一笔吧</text>
      </view>
    </view>
  </view>
</template>

<script setup lang="ts">
import { ref } from 'vue'

const currentBookName = ref('默认账本')

const navigateTo = (url: string) => {
  uni.navigateTo({ url })
}
</script>

<style scoped>
.container {
  padding: 32rpx;
}

.header-section {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 32rpx;
}

.page-title {
  font-size: 40rpx;
  font-weight: bold;
  color: #333;
}

.book-selector {
  display: flex;
  align-items: center;
  gap: 8rpx;
  padding: 12rpx 20rpx;
  background: #f0f0f0;
  border-radius: 20rpx;
}

.current-book {
  font-size: 24rpx;
  color: #666;
}

.arrow {
  font-size: 28rpx;
  color: #999;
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

.overview-card {
  background: #fff;
  border-radius: 16rpx;
  padding: 32rpx;
  margin-bottom: 32rpx;
  box-shadow: 0 2rpx 12rpx rgba(0, 0, 0, 0.06);
}

.overview-title {
  font-size: 28rpx;
  color: #999;
  display: block;
  margin-bottom: 24rpx;
}

.overview-row {
  display: flex;
  justify-content: space-around;
}

.overview-item {
  text-align: center;
}

.overview-label {
  font-size: 24rpx;
  color: #999;
  display: block;
}

.overview-amount {
  font-size: 36rpx;
  font-weight: bold;
  margin-top: 8rpx;
  display: block;
}

.overview-amount.income {
  color: #52C41A;
}

.overview-amount.expense {
  color: #FF4D4F;
}

.records-section {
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
