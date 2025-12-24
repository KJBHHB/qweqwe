export interface PermissionDefine{
  permissionDefineId?:string,
  permissionCode:string,
  permissionLabel:string,
  permissionType:string
}
export interface SystemRole{
  roleId?:string,
  roleCode:string,
  roleLabel:string,
}

export interface SystemUser{
  userId?:string,
  userName:string,
  fullName:string,
  activated:boolean,
  height:number,
  birthday:string,
  gender:string,
  remark:string,
}

export interface QuerySystemUser{
  userName?:string,
  fullName?:string,
  gender?:string
}
