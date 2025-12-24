<script setup lang="ts">
import { ref, computed } from 'vue'
import { RouterView, useRoute, useRouter } from 'vue-router'
import { userStore } from "@/stores/userStore.ts";
import { 
  Menu as IconMenu, 
  ArrowDown, 
  Fold, 
  Expand, 
  HomeFilled, 
  Setting, 
  UserFilled,
  Monitor,
  Lock,
  Avatar,
  Headset
} from '@element-plus/icons-vue'

const store = userStore()
const route = useRoute()
const router = useRouter()
const isCollapse = ref(false)

const activeMenu = computed(() => route.path)

async function onCommand(command: string) {
  switch (command) {
    case 'logout':
      await store.logout()
      router.push('/login')
      break;
    case 'personInfo':
      // 可以跳转到个人中心页面
      break;
  }
}

const toggleSidebar = () => {
  isCollapse.value = !isCollapse.value
}
</script>

<template>
  <el-container class="layout_container">
    <el-aside :width="isCollapse ? '64px' : '240px'" class="sidebar">
      <div class="logo_container">
        <el-icon :size="24" color="#409eff"><Headset /></el-icon>
        <span v-show="!isCollapse" class="logo_text">悦享音乐</span>
      </div>
      <el-menu
        :default-active="activeMenu"
        class="el-menu-vertical"
        :collapse="isCollapse"
        router
        background-color="#001529"
        text-color="rgba(255, 255, 255, 0.65)"
        active-text-color="#fff"
      >
        <el-menu-item index="/mainLayout/welcome">
          <el-icon><HomeFilled /></el-icon>
          <template #title>工作台</template>
        </el-menu-item>
        
        <el-sub-menu index="system" v-if="store.hasAuthority('permission-define') || store.hasAuthority('role-manage') || store.hasAuthority('user-manage')">
          <template #title>
            <el-icon><Setting /></el-icon>
            <span>系统管理</span>
          </template>
          <el-menu-item index="/mainLayout/permission-define" v-if="store.hasAuthority('permission-define')">
            <el-icon><Lock /></el-icon>
            <template #title>权限定义</template>
          </el-menu-item>
          <el-menu-item index="/mainLayout/role-manage" v-if="store.hasAuthority('role-manage')">
            <el-icon><Avatar /></el-icon>
            <template #title>角色管理</template>
          </el-menu-item>
          <el-menu-item index="/mainLayout/user_manage" v-if="store.hasAuthority('user-manage')">
            <el-icon><UserFilled /></el-icon>
            <template #title>用户管理</template>
          </el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-aside>
    
    <el-container class="main_container">
      <el-header class="header">
        <div class="header_left">
          <el-icon class="toggle_icon" @click="toggleSidebar">
            <component :is="isCollapse ? Expand : Fold" />
          </el-icon>
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/mainLayout/welcome' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item v-if="route.meta.title">{{ route.meta.title }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        
        <div class="header_right">
          <el-dropdown trigger="click" @command="onCommand">
            <div class="user_info">
              <el-avatar :size="32" class="user_avatar">
                {{ store.currentUser.fullName?.charAt(0) || 'U' }}
              </el-avatar>
              <span class="user_name">{{ store.currentUser.fullName }}</span>
              <el-icon><ArrowDown /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="personInfo" :icon="UserFilled">个人中心</el-dropdown-item>
                <el-dropdown-item divided command="logout" :icon="Monitor">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      
      <el-main class="main_content">
        <div class="content_wrapper">
          <router-view v-slot="{ Component }">
            <transition name="fade-transform" mode="out-in">
              <component :is="Component" />
            </transition>
          </router-view>
        </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<style scoped>
.layout_container {
  height: 100vh;
  width: 100vw;
  overflow: hidden;
}

.sidebar {
  background-color: #001529;
  transition: width 0.3s;
  box-shadow: 2px 0 8px 0 rgba(29, 35, 41, 0.05);
  display: flex;
  flex-direction: column;
}

.logo_container {
  height: 60px;
  display: flex;
  align-items: center;
  padding: 0 16px;
  background-color: #002140;
  color: #fff;
  overflow: hidden;
  white-space: nowrap;
}

.logo_text {
  margin-left: 12px;
  font-size: 18px;
  font-weight: 600;
  letter-spacing: 1px;
}

.el-menu-vertical {
  border-right: none;
  flex: 1;
}

.el-menu-vertical:not(.el-menu--collapse) {
  width: 240px;
}

.main_container {
  background-color: #f0f2f5;
  display: flex;
  flex-direction: column;
}

.header {
  height: 60px;
  background-color: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  z-index: 10;
}

.header_left {
  display: flex;
  align-items: center;
}

.toggle_icon {
  font-size: 20px;
  cursor: pointer;
  margin-right: 20px;
  color: #666;
  transition: color 0.3s;
}

.toggle_icon:hover {
  color: #409eff;
}

.header_right {
  display: flex;
  align-items: center;
}

.user_info {
  display: flex;
  align-items: center;
  cursor: pointer;
  padding: 0 8px;
  height: 48px;
  transition: background-color 0.3s;
  border-radius: 4px;
}

.user_info:hover {
  background-color: rgba(0, 0, 0, 0.025);
}

.user_avatar {
  background-color: #409eff;
  margin-right: 8px;
}

.user_name {
  font-size: 14px;
  color: #666;
  margin-right: 4px;
}

.main_content {
  padding: 20px;
  overflow-y: auto;
}

.content_wrapper {
  background-color: transparent;
  min-height: 100%;
}

/* 动画效果 */
.fade-transform-enter-active,
.fade-transform-leave-active {
  transition: all 0.3s;
}

.fade-transform-enter-from {
  opacity: 0;
  transform: translateX(-30px);
}

.fade-transform-leave-to {
  opacity: 0;
  transform: translateX(30px);
}

:deep(.el-menu-item.is-active) {
  background-color: #1890ff !important;
}

:deep(.el-sub-menu__title:hover) {
  background-color: #000c17 !important;
}

:deep(.el-menu-item:hover) {
  color: #fff !important;
  background-color: transparent !important;
}
</style>
