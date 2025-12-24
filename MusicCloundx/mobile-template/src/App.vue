<script setup lang="ts">
import { RouterView } from 'vue-router'
import { useEventListener } from '@vueuse/core'
import { showToast } from 'vant';
import {onMounted, ref} from "vue";
import {userStore} from "@/stores/userStore.ts";
import lodash from 'lodash'
const store = userStore()
const exitAppTicker=ref(0)
onMounted(() => {
  useEventListener(document, 'deviceready', (evt) => {
    document.addEventListener('backbutton',async ()=>{
      if (exitAppTicker.value===0){
        exitAppTicker.value++
        showToast('再按一次退出')
        lodash.delay(()=>{
          exitAppTicker.value=0
        },2000)
      }else if (exitAppTicker.value===1){
        await store.logout()
        // @ts-ignore
        navigator.app.exitApp()
      }
    },false);
  })
})
</script>

<template>
  <RouterView />
</template>

<style scoped>

</style>
