import axios from "axios";
import {userStore} from "@/stores/userStore.ts";
const requestClient = axios.create({
  baseURL:import.meta.env.VITE_SERVER_URL
})
requestClient.interceptors.request.use(
  function (config){
    const store=userStore()
    if (config.url != import.meta.env.VITE_LOGIN_URL && store.isLogin){
      config.headers['Authorization'] = `Bearer ${store.currentUser.accessToken}`
      config.headers['Authorization-UserName'] = `${store.currentUser.username}`
    }
    return config;
  },
  function (error) {
    return Promise.reject(error);
  }
)
requestClient.interceptors.response.use(
  function (response) {
    //2xx正常返回
    let success=response.data.success;
    if (success){
      return response.data.data
    }else{
      return Promise.reject(response.data.error);
    }
  },
  async function (error) {
    //非2xx异常返回
    let errorMsg;
    if (error.status === 401) {
      if (error.config.url != import.meta.env.VITE_LOGIN_URL&&error.config.url != '/userLogout'){
        const store=userStore()
        await store.logout()
      }
      errorMsg=error.response.data.error
    }else{
      if (error.response&&error.response.data.error) {
        errorMsg=error.response.data.error;
      }else{
        errorMsg=error.message
      }
    }
    return Promise.reject(errorMsg);
  }
);
export default requestClient;
