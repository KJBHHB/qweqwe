import { createApp } from 'vue'
import { createPinia } from 'pinia'
import piniaPersistence from 'pinia-plugin-persistedstate'
import Vant from 'vant'
import 'vant/lib/index.css';
import {showNotify} from 'vant';

import App from './App.vue'
import router from './router'
import { useEventListener,useTitle,useFavicon } from '@vueuse/core'
//Promise错误处理
useEventListener(window, 'unhandledrejection', (event) => {
  showNotify({
    type: 'danger',
    message: event.reason,
    duration: 5000
  });
  event.preventDefault()
})
useTitle(import.meta.env.VITE_APP_TITLE)
useFavicon("favicon.ico")
const app = createApp(App)
const pinia=createPinia()
pinia.use(piniaPersistence)
app.use(pinia)
app.use(router)

app.use(Vant)
app.config.errorHandler = (err, instance, info) => {
  if (err) {
    showNotify({
      type: 'danger',
      message: err.toString(),
      duration: 5000
    });
  } else {
    showNotify({
      type: 'danger',
      message: info,
      duration: 5000
    });
  }
}

app.mount('#app')
