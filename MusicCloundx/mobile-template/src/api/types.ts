export interface DataPage<T> {
  totalCount: number;
  pageNumber: number;
  pageSize: number;
  content:T[]
}

export interface LoginUser {
  username: string,
  password: string
}

export interface Authority {
  authority:string;
}

export interface CurrentUser {
  username: string,
  fullName?: string,
  accessToken: string,
  authorities: Authority[]
}
export interface DocumentFile{
  docId?:string,
  fileName:string,
  fileSize:string,
  contentType:string,
  fileId:string,
  businessType:string,
  businessId:string,
}
