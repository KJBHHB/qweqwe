import { createApp } from 'vue'
import { createPinia } from 'pinia'
import piniaPersistence from 'pinia-plugin-persistedstate'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import zhCn from 'element-plus/es/locale/lang/zh-cn'
import './assets/global.css'


import App from './App.vue'
import router from './router'
import { useEventListener,useTitle,useFavicon } from '@vueuse/core'
//Promise错误处理
useEventListener(window, 'unhandledrejection', (event) => {
  app.config.globalProperties.$message(event.reason.toString())
  event.preventDefault()
})
useTitle(import.meta.env.VITE_APP_TITLE)
useFavicon("favicon.ico")
const app = createApp(App)
const pinia=createPinia()
pinia.use(piniaPersistence)
app.use(pinia)
app.use(router)

app.use(ElementPlus,{
    size:'default',
    zIndex:2000,
    locale:zhCn
})
app.config.errorHandler = (err, instance, info) => {
    if (err)
    {
        app.config.globalProperties.$message(err.toString())
    }else{
        app.config.globalProperties.$message(info)
    }
}

app.mount('#app')
