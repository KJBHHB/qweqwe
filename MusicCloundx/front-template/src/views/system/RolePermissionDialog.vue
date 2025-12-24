<script setup lang="ts">
import {ref} from "vue";
import {
  findRolePermissionDefineApi,
  reAssignPermissionApi
} from "@/api/system-service/systemRole.ts";
import {findAllPermissionDefineApi} from "@/api/system-service/permissionDefine.ts";
import type {PermissionDefine} from "@/api/system-service/types.ts";
const visible = ref(false)
const loading=ref(false);
const submitting=ref(false);
const rolePermissionDialog=ref()
const roleCodeRef=ref<string>('');
const model=ref<string[]>([])
const data=ref<PermissionDefine[]>([])
const dataProp={
  key:'permissionCode',
  label:'permissionLabel',
}
function beforeClose(done:()=>{}) {
  model.value=[]
  data.value=[]
  roleCodeRef.value=''
  done()
}
async function submitRolePermission(){
  submitting.value=true
  await reAssignPermissionApi(roleCodeRef.value,model.value);
  submitting.value=false
  rolePermissionDialog.value.handleClose()
}
defineExpose({
  show: async function (roleCode:string) {
    roleCodeRef.value=roleCode
    visible.value = true;
    loading.value = true;
    data.value= await findAllPermissionDefineApi();
    let permissionDefines = await findRolePermissionDefineApi(roleCode);
    permissionDefines.forEach(permission => {
      model.value.push(permission.permissionCode);
    });
    loading.value = false;
  }
})
</script>

<template>
  <el-dialog ref="rolePermissionDialog" v-model="visible" :before-close="beforeClose" :close-on-click-modal="false" title="分配权限" width="640px" draggable destroy-on-close>
    <el-card style="width: 100%" shadow="never" v-loading="loading">
      <el-transfer v-model="model" filterable :titles="['权限定义','权限列表']" :data="data" :props="dataProp"></el-transfer>
    </el-card>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="rolePermissionDialog.handleClose()">取消</el-button>
        <el-button type="primary" @click="submitRolePermission" :loading="submitting">确定</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<style scoped>
.dialog-footer {
  display: flex;
  flex-direction: row;
  justify-content: center;
  align-items: center;
}
</style>
