import { createRouter, createWebHashHistory } from 'vue-router'
import {userStore} from "@/stores/userStore.ts";

const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'login',
      component: () => import('@/views/LoginView.vue'),
    },
    {
      path: '/mainLayout',
      name: 'mainLayout',
      component: () => import('@/views/MainLayout.vue'),
      children: [
        {
          path: 'welcome',
          name: 'welcome',
          component: () => import('@/views/Welcome.vue'),
        },
        {
          path: 'permission-define',
          name: 'permission-define',
          component: () => import('@/views/system/PermissionDefineTable.vue'),
        },
        {
          path: 'user_manage',
          name: 'user_manage',
          component: () => import('@/views/system/UserManagerTable.vue'),
        },
        {
          path: 'role-manage',
          name: 'role-manage',
          component: () => import('@/views/system/RoleManagerTable.vue'),
        }
      ]
    },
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
