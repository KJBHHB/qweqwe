import requestClient from "@/api/request.ts";
import type {LoginUser} from "@/api/types.ts";
export async function userLoginApi(loginUser: LoginUser):Promise<any> {
  return await requestClient.post(import.meta.env.VITE_LOGIN_URL, loginUser,{
    headers:{
      'Content-Type':'application/x-www-form-urlencoded'
    }
  });
}
export async function userLogoutApi():Promise<void>{
  return await requestClient.get('/userLogout')
}
