import type {DataPage} from "@/api/types.ts";
import type {PermissionDefine} from "@/api/system-service/types.ts";
import requestClient from "@/api/request.ts";

/**
 * 查询权限定义
 */
export function findPermissionDefineApi(pageNumber:number,pageSize:number):Promise<DataPage<PermissionDefine>>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/findPermissionDefine`,{
    params:{
      pageNumber,
      pageSize
    }
  })
}
/**
 * 检查权限编码
 */
export function isPermissionCodeExistApi(permissionCode:string):Promise<boolean>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/isPermissionCodeExist`,{
    params:{
      permissionCode
    }
  })
}

/**
 * 新增/修改权限定义
 */
export function addOrUpdatePermissionDefineApi(permissionDefine:PermissionDefine):Promise<void>{
  return requestClient.post(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/addOrUpdatePermissionDefine`,permissionDefine)
}
/**
 * 删除权限定义
 */
export function deletePermissionDefineApi(permissionCodes:string[]):Promise<void>{
  return requestClient.delete(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/deletePermissionDefine`,{
    params:{
      permissionCodes
    }
  })
}

/**
 * 获取权限定义
 */
export function getPermissionDefineApi(permissionCode:string):Promise<PermissionDefine>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/getPermissionDefine`,{
    params:{
      permissionCode
    }
  })
}

/**
 * 查询权限定义
 */
export function findAllPermissionDefineApi():Promise<PermissionDefine[]>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/findAllPermissionDefine`)
}
