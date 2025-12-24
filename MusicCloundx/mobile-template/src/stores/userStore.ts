import {defineStore} from 'pinia'
import type {Authority, CurrentUser, LoginUser} from "@/api/types.ts";
import {ref} from "vue";
import { useArrayFind } from '@vueuse/core'
import {userLoginApi, userLogoutApi} from "@/api/loginOut.ts";
import router from '@/router'
export const userStore=defineStore("userStore",()=>{
  const currentUser = ref<CurrentUser>({
    fullName: '',
    username: '',
    accessToken: '',
    authorities: []
  })
  const isLogin= ref(false);

  async function userLogin(loginUser: LoginUser){
    let auth=await userLoginApi(loginUser)
    const username = auth.principal
    const accessToken = auth.details.accessToken
    const authorities =auth.authorities;
    const fullName =auth.details.user.fullName;
    currentUser.value={
      username,
      fullName,
      accessToken,
      authorities
    }
    isLogin.value=true;
    await router.push({
      name: 'welcome'
    })
  }

  async function logout(){
    try{
      await userLogoutApi()
    }catch (e){
      console.log(e)
    }
    finally {
      currentUser.value={
        fullName: '',
        username: '',
        accessToken: '',
        authorities: []
      }
      isLogin.value=false;
      await router.push({name: 'login'})
    }
  }
  function hasAuthority(authority:string){
    const hasAuthority=useArrayFind(currentUser.value.authorities,(val:Authority)=>{
      return val.authority===authority;
    })
    if (hasAuthority.value){
      return true;
    }else{
      return false;
    }
  }
  return {currentUser,userLogin,isLogin,logout,hasAuthority};
},{
  persist: {
    storage: sessionStorage
  }
})
