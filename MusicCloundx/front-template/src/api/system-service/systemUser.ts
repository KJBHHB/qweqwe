import type {DataPage} from "@/api/types.ts";
import requestClient from "@/api/request.ts";
import type {QuerySystemUser, SystemRole, SystemUser} from "@/api/system-service/types.ts";
/**
 * 查询用户
 */
export function findSystemUserApi(systemUser:QuerySystemUser,pageNumber:number,pageSize:number):Promise<DataPage<SystemUser>>{
  return requestClient.post(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/findSystemUser`,systemUser,{
    params:{
      pageNumber,
      pageSize
    }
  })
}
/**
 * 删除用户
 */
export function deleteSystemUserApi(userNames:string[]):Promise<void>{
  return requestClient.delete(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/deleteSystemUser`,{
    params:{
      userNames
    }
  })
}

/**
 * 检查用户名
 */
export function isUserNameExistApi(userName:string):Promise<boolean>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/isUserNameExist`,{
    params:{
      userName
    }
  })
}
/**
 * 新增/修改用户
 */
export function addOrUpdateSystemUserApi(systemUser:SystemUser):Promise<void>{
  return requestClient.post(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/addOrUpdateSystemUser`,systemUser)
}
/**
 * 获取用户信息
 */
export function getSystemUserApi(userName:string):Promise<SystemUser>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/getSystemUser`,{
    params:{
      userName
    }
  })
}

/**
 * 查询角色列表
 */
export function findSystemRoleApi():Promise<SystemRole[]>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/findAllSystemRole`)
}

/**
 * 查询用户绑定的角色
 */
export function findSystemUserRoleApi(userName:string):Promise<SystemRole[]>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/findSystemUserRole`,{
    params:{
      userName
    }
  })
}

/**
 * 重新分配用户角色
 */
export function reAssignSystemRoleApi(userName:string,roleCodes:string[]):Promise<void>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/reAssignSystemRole`,{
    params:{
      userName,
      roleCodes
    }
  })
}

/**
 * 激活/停用用户
 */
export function activatedSystemUserApi(userName:string,activated:boolean):Promise<void>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/activatedSystemUser`,{
    params:{
      userName,
      activated
    }
  })
}
/**
 * 新增/修改用户
 */
export function updateSystemUserPasswordApi(userName:string,password:string):Promise<void>{
  return requestClient.post(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/updateSystemUserPassword`,{
    userName,
    password
  })
}
