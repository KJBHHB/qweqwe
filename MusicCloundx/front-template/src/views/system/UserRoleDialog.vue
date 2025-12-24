<script setup lang="ts">
import {ref} from "vue";
import {
  findSystemRoleApi,
  findSystemUserRoleApi,
  reAssignSystemRoleApi
} from "@/api/system-service/systemUser.ts";
import type {SystemRole} from "@/api/system-service/types.ts";
const visible = ref(false)
const loading=ref(false);
const submitting=ref(false);
const userRoleDialog=ref()
const userNameRef=ref<string>('');
const model=ref<string[]>([])
const data=ref<SystemRole[]>([])
const dataProp={
  key:'roleCode',
  label:'roleLabel',
}
function beforeClose(done:()=>{}) {
  model.value=[]
  data.value=[]
  userNameRef.value=''
  done()
}
async function submitUserRole(){
  submitting.value=true
  await reAssignSystemRoleApi(userNameRef.value,model.value);
  submitting.value=false
  userRoleDialog.value.handleClose()
}
defineExpose({
  show: async function (userName:string) {
    userNameRef.value=userName
    visible.value = true;
    loading.value = true;
    data.value= await findSystemRoleApi();
    let systemRoles = await findSystemUserRoleApi(userName);
    systemRoles.forEach(systemRole => {
      model.value.push(systemRole.roleCode);
    });
    loading.value = false;
  }
})
</script>

<template>
  <el-dialog ref="userRoleDialog" v-model="visible" :before-close="beforeClose" :close-on-click-modal="false" title="用户角色" width="640px" draggable destroy-on-close>
    <el-card style="width: 100%" shadow="never" v-loading="loading">
      <el-transfer v-model="model" filterable :titles="['角色列表','用户角色']" :data="data" :props="dataProp"></el-transfer>
    </el-card>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="userRoleDialog.handleClose()">取消</el-button>
        <el-button type="primary" @click="submitUserRole" :loading="submitting">确定</el-button>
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
