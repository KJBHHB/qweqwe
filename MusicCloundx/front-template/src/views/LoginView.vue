<script setup lang="ts">
import { ElMessageBox, ElMessage } from "element-plus"
import { markRaw, ref } from 'vue'
import { Warning, User, Lock, Headset } from '@element-plus/icons-vue'
import type { LoginUser } from "@/api/types.ts";
import { userStore } from "@/stores/userStore.ts";

const loginForm = ref()
const store = userStore()
const loading = ref(false)

const model = ref<LoginUser>({
  username: '',
  password: '',
})

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '长度在 3 到 20 个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入用户密码', trigger: 'blur' },
    { min: 5, message: '密码长度不能小于 5 位', trigger: 'blur' }
  ]
}

function onSubmit() {
  loginForm.value.validate((valid: boolean) => {
    if (valid) {
      login()
    }
  })
}

async function login() {
  loading.value = true
  try {
    await store.userLogin(model.value)
    ElMessage.success('登录成功')
  } catch (error: any) {
    await ElMessageBox.alert(error.message || '登录失败，请检查用户名和密码', '提示', {
      confirmButtonText: '确定',
      draggable: true,
      type: 'warning',
      icon: markRaw(Warning),
    })
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="login_container">
    <div class="login_box">
      <div class="login_left">
        <div class="logo_info">
          <div class="logo_icon">
            <el-icon :size="40" color="#fff"><Headset /></el-icon>
          </div>
          <h1>悦享音乐管理系统</h1>
          <p>Enjoy Music Management System</p>
        </div>
      </div>
      <div class="login_right">
        <div class="login_header">
          <h2>欢迎登录</h2>
          <p>请使用您的账号和密码进行登录</p>
        </div>
        <el-form ref="loginForm" :model="model" :rules="rules" label-width="0" size="large">
          <el-form-item prop="username">
            <el-input 
              v-model="model.username" 
              placeholder="用户名" 
              :prefix-icon="User"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input 
              v-model="model.password" 
              show-password 
              type="password" 
              placeholder="密码" 
              :prefix-icon="Lock"
              @keyup.enter="onSubmit"
            />
          </el-form-item>
          <div class="login_options">
            <el-checkbox label="记住我" />
            <el-link type="primary" :underline="false">忘记密码？</el-link>
          </div>
          <el-button 
            type="primary" 
            class="submit_btn" 
            :loading="loading" 
            @click="onSubmit"
          >
            立即登录
          </el-button>
        </el-form>
      </div>
    </div>
    <div class="copyright">
      &copy; 2025 悦享音乐管理系统 版权所有
    </div>
  </div>
</template>

<style scoped>
.login_container {
  width: 100vw;
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  position: relative;
  overflow: hidden;
}

.login_container::before {
  content: "";
  position: absolute;
  top: -10%;
  right: -10%;
  width: 40%;
  height: 60%;
  background: radial-gradient(circle, rgba(64, 158, 255, 0.1) 0%, transparent 70%);
  z-index: 0;
}

.login_container::after {
  content: "";
  position: absolute;
  bottom: -10%;
  left: -10%;
  width: 40%;
  height: 60%;
  background: radial-gradient(circle, rgba(64, 158, 255, 0.1) 0%, transparent 70%);
  z-index: 0;
}

.login_box {
  width: 900px;
  height: 500px;
  display: flex;
  background-color: #fff;
  border-radius: 12px;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  z-index: 1;
}

.login_left {
  flex: 1.2;
  background: linear-gradient(135deg, #409eff 0%, #1e80ff 100%);
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  color: #fff;
  padding: 40px;
  text-align: center;
}

.logo_info h1 {
  font-size: 32px;
  margin: 20px 0 10px;
  font-weight: 600;
  letter-spacing: 2px;
}

.logo_info p {
  font-size: 16px;
  opacity: 0.8;
}

.logo_icon {
  width: 80px;
  height: 80px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  border: 2px solid rgba(255, 255, 255, 0.3);
}

.login_right {
  flex: 1;
  padding: 60px 50px;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.login_header {
  margin-bottom: 40px;
}

.login_header h2 {
  font-size: 26px;
  color: #333;
  margin-bottom: 10px;
  font-weight: 600;
}

.login_header p {
  color: #999;
  font-size: 14px;
}

.login_options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 25px;
}

.submit_btn {
  width: 100%;
  height: 45px;
  font-size: 16px;
  font-weight: 500;
  border-radius: 8px;
  transition: all 0.3s;
}

.submit_btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(64, 158, 255, 0.4);
}

.copyright {
  position: absolute;
  bottom: 30px;
  color: #999;
  font-size: 12px;
}

:deep(.el-input__wrapper) {
  border-radius: 8px;
  box-shadow: 0 0 0 1px #dcdfe6 inset;
}

:deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 1px #409eff inset !important;
}
</style>
