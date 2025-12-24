<script setup lang="ts">
import { ref } from 'vue'
import { userStore } from "@/stores/userStore.ts"
import { 
  User, 
  List, 
  TrendCharts,
  ArrowRight,
  Clock,
  Headset,
  VideoPlay,
  Microphone,
  Service
} from '@element-plus/icons-vue'

const store = userStore()
const currentTime = ref(new Date().toLocaleString())

setInterval(() => {
  currentTime.value = new Date().toLocaleString()
}, 1000)

const stats = [
  { title: '累计播放', value: '1,280', unit: '次', icon: Headset, color: '#409eff' },
  { title: '新增歌曲', value: '45', unit: '首', icon: VideoPlay, color: '#67c23a' },
  { title: '热门歌手', value: '12', unit: '位', icon: Microphone, color: '#e6a23c' },
  { title: '播放趋势', value: '+12.5', unit: '%', icon: TrendCharts, color: '#f56c6c' },
]

const activities = [
  { time: '09:30', content: '系统维护通知：本周日凌晨进行服务器例行检查', type: 'primary' },
  { time: '10:15', content: '管理员上传了 3 张新专辑《悦享乐章》', type: 'success' },
  { time: '11:00', content: '新功能上线：支持无损音频在线播放', type: 'warning' },
  { time: '14:20', content: '版权预警：部分海外歌曲由于协议到期已下架', type: 'danger' },
]
</script>

<template>
  <div class="welcome_container">
    <!-- 欢迎头部 -->
    <div class="welcome_header">
      <div class="header_left">
        <el-avatar :size="64" class="welcome_avatar">
          {{ store.currentUser.fullName?.charAt(0) || 'U' }}
        </el-avatar>
        <div class="welcome_text">
          <h3>早安，{{ store.currentUser.fullName }}，祝你开心每一天！</h3>
          <p class="subtitle">
            <el-icon><Clock /></el-icon>
            当前时间：{{ currentTime }}
          </p>
        </div>
      </div>
      <div class="header_right">
        <div class="header_stat">
          <span class="stat_label">当前状态</span>
          <span class="stat_value"><el-tag type="success">在线</el-tag></span>
        </div>
        <div class="header_stat">
          <span class="stat_label">所属部门</span>
          <span class="stat_value">系统管理部</span>
        </div>
      </div>
    </div>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stat_row">
      <el-col v-for="(item, index) in stats" :key="index" :xs="24" :sm="12" :md="6">
        <el-card shadow="hover" class="stat_card">
          <div class="stat_content">
            <div class="stat_icon" :style="{ backgroundColor: item.color + '20' }">
              <el-icon :size="24" :style="{ color: item.color }">
                <component :is="item.icon" />
              </el-icon>
            </div>
            <div class="stat_info">
              <div class="stat_title">{{ item.title }}</div>
              <div class="stat_number">
                {{ item.value }}<span class="stat_unit">{{ item.unit }}</span>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20">
      <!-- 快捷入口 -->
      <el-col :md="16">
        <el-card shadow="hover" class="dashboard_card">
          <template #header>
            <div class="card_header">
              <span>快捷功能</span>
              <el-button type="primary" link>更多 <el-icon><ArrowRight /></el-icon></el-button>
            </div>
          </template>
          <div class="quick_actions">
            <div class="action_item">
              <div class="action_icon blue"><el-icon><VideoPlay /></el-icon></div>
              <span>歌曲入库</span>
            </div>
            <div class="action_item">
              <div class="action_icon green"><el-icon><Microphone /></el-icon></div>
              <span>歌手管理</span>
            </div>
            <div class="action_item">
              <div class="action_icon orange"><el-icon><List /></el-icon></div>
              <span>专辑管理</span>
            </div>
            <div class="action_item">
              <div class="action_icon red"><el-icon><TrendCharts /></el-icon></div>
              <span>播放分析</span>
            </div>
          </div>
        </el-card>

        <el-card shadow="hover" class="dashboard_card mt-20">
          <template #header>
            <div class="card_header">
              <span>系统概览</span>
            </div>
          </template>
          <div class="system_intro">
            <p>欢迎使用悦享音乐管理系统，本系统集成了歌曲库管理、歌手管理、专辑管理、播放统计以及权限控制等核心功能。</p>
            <el-empty description="暂无图表数据" :image-size="100" />
          </div>
        </el-card>
      </el-col>

      <!-- 最新动态 -->
      <el-col :md="8">
        <el-card shadow="hover" class="dashboard_card">
          <template #header>
            <div class="card_header">
              <span>最新动态</span>
            </div>
          </template>
          <el-timeline>
            <el-timeline-item
              v-for="(activity, index) in activities"
              :key="index"
              :type="activity.type"
              :timestamp="activity.time"
            >
              {{ activity.content }}
            </el-timeline-item>
          </el-timeline>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.welcome_container {
  padding-bottom: 20px;
}

.welcome_header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 24px;
  background-color: #fff;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
}

.header_left {
  display: flex;
  align-items: center;
}

.welcome_avatar {
  background-color: #409eff;
  margin-right: 20px;
}

.welcome_text h3 {
  font-size: 20px;
  color: #333;
  margin: 0 0 8px;
  font-weight: 500;
}

.subtitle {
  color: #999;
  font-size: 14px;
  display: flex;
  align-items: center;
  gap: 5px;
}

.header_right {
  display: flex;
  gap: 40px;
}

.header_stat {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
}

.stat_label {
  font-size: 14px;
  color: #999;
  margin-bottom: 4px;
}

.stat_value {
  font-size: 16px;
  color: #333;
  font-weight: 500;
}

.stat_row {
  margin-bottom: 20px;
}

.stat_card {
  border: none;
  border-radius: 8px;
}

.stat_content {
  display: flex;
  align-items: center;
}

.stat_icon {
  width: 56px;
  height: 56px;
  border-radius: 12px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-right: 16px;
}

.stat_title {
  font-size: 14px;
  color: #999;
  margin-bottom: 4px;
}

.stat_number {
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.stat_unit {
  font-size: 14px;
  font-weight: normal;
  margin-left: 4px;
}

.dashboard_card {
  border-radius: 8px;
  border: none;
}

.card_header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}

.quick_actions {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(100px, 1fr));
  gap: 20px;
}

.action_item {
  display: flex;
  flex-direction: column;
  align-items: center;
  cursor: pointer;
  transition: transform 0.3s;
}

.action_item:hover {
  transform: translateY(-5px);
}

.action_icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 8px;
  font-size: 20px;
  color: #fff;
}

.action_icon.blue { background-color: #409eff; }
.action_icon.green { background-color: #67c23a; }
.action_icon.orange { background-color: #e6a23c; }
.action_icon.purple { background-color: #909399; }
.action_icon.cyan { background-color: #00bcd4; }

.mt-20 {
  margin-top: 20px;
}

.system_intro {
  color: #666;
  line-height: 1.6;
}
</style>
