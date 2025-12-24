<script setup lang="ts">
import {userStore} from "@/stores/userStore.ts";
import {ref} from "vue";

const store = userStore()
const title=ref(`${import.meta.env.VITE_APP_TITLE}`)
async function onClickRight(){
  await store.logout()
}
</script>

<template>
  <van-nav-bar :title="title" right-text="退出" @click-right="onClickRight"/>
  <router-view/>
  <van-tabbar route>
    <van-tabbar-item replace to="/mainLayout/welcome" icon="home-o">推荐</van-tabbar-item>
    <van-tabbar-item replace to="/mainLayout/favorite" icon="search">收藏</van-tabbar-item>
    <van-tabbar-item replace to="/mainLayout/music" icon="friends-o">歌单</van-tabbar-item>
    <van-tabbar-item replace to="/mainLayout/setting" icon="setting-o">我</van-tabbar-item>
  </van-tabbar>
</template>
