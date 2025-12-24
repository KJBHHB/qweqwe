import type {DataPage} from "@/api/types.ts";
import type {PermissionDefine, SystemRole} from "@/api/system-service/types.ts";
import requestClient from "@/api/request.ts";
/**
 * 查询角色
 */
export function findSystemRoleApi(pageNumber:number,pageSize:number):Promise<DataPage<SystemRole>>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/findSystemRole`,{
    params:{
      pageNumber,
      pageSize
    }
  })
}
/**
 * 删除角色
 */
export function deleteSystemRoleApi(roleCodes:string[]):Promise<void>{
  return requestClient.delete(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/deleteSystemRole`,{
    params:{
      roleCodes
    }
  })
}

/**
 * 检查角色编码
 */
export function isRoleCodeExistApi(roleCode:string):Promise<boolean>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/isRoleCodeExist`,{
    params:{
      roleCode
    }
  })
}
/**
 * 新增/修改角色
 */
export function addOrUpdateSystemRoleApi(systemRole:SystemRole):Promise<void>{
  return requestClient.post(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/addOrUpdateSystemRole`,systemRole)
}
/**
 * 获取角色信息
 */
export function getSystemRoleApi(roleCode:string):Promise<SystemRole>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/getSystemRole`,{
    params:{
      roleCode
    }
  })
}

/**
 * 查询角色已分配的权限
 */
export function findRolePermissionDefineApi(roleCode:string):Promise<PermissionDefine[]>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/findRolePermissionDefine`,{
    params:{
      roleCode
    }
  })
}

/**
 * 角色重新分配权限
 */
export function reAssignPermissionApi(roleCode:string,permissionCodes:string[]):Promise<void>{
  return requestClient.get(`${import.meta.env.VITE_SYSTEM_SERVICE_NAME}/system/reAssignPermission`,{
    params:{
      roleCode,
      permissionCodes
    }
  })
}
