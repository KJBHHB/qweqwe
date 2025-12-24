<script setup lang="ts">
import type {LoginUser} from "@/api/types.ts";
import {ref} from "vue";
import {userStore} from "@/stores/userStore.ts";

const store = userStore()
const model = ref<LoginUser>({
  username: '',
  password: '',
})

async function onSubmit() {
  await store.userLogin(model.value)
}
</script>

<template>
  <div class="login_container">
    <van-form @submit="onSubmit" required>
      <van-cell-group inset>
        <template #title>
          <span class="login_title">登录</span>
        </template>
        <van-field
          v-model="model.username"
          name="username"
          label="用户名"
          placeholder="用户名"
          :rules="[{ required: true, message: '请填写用户名' }]"
        />
        <van-field
          v-model="model.password"
          type="password"
          name="password"
          label="密码"
          placeholder="密码"
          :rules="[{ required: true, message: '请填写密码' }]"
        />
      </van-cell-group>
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit">
          提交
        </van-button>
      </div>
    </van-form>
  </div>
</template>

<style scoped>
.login_container {
  width: 100vw;
  height: 100vh;
  display: flex;
  flex-direction: row;
  justify-content: center;
  align-items: center;
}
.login_title{
  display: flex;
  flex-direction: row;
  justify-content: center;
  align-items: center;
}
</style>
