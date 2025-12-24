import { createRouter, createWebHashHistory } from 'vue-router'
import {userStore} from "@/stores/userStore.ts";
const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'login',
      component: () => import('../views/LoginView.vue'),
    },{
      path: '/mainLayout',
      name: 'mainLayout',
      component: () => import('@/views/MainLayoutView.vue'),
      children: [
        {
          path: 'welcome',
          name: 'welcome',
          component: () => import('@/views/Recommend.vue'),
        },
        {
          path: 'favorite',
          name: 'favorite',
          component: () => import('@/views/Favorite.vue'),
        },
        {
          path: 'music',
          name: 'music',
          component: () => import('@/views/MusicList.vue'),
        },
        {
          path: 'setting',
          name: 'setting',
          component: () => import('@/views/Setting.vue'),
        }
      ]
    }
  ],
})

router.beforeEach((to, from) => {
  if (to.name==='login'){
    return true
  }else{
    const store=userStore()
    if (store.isLogin){
      return true
    }else{
      return {
        name:'login',
      }
    }
  }
})
export default router
