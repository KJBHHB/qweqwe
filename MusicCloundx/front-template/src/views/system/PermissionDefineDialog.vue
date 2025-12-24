<script setup lang="ts">
import {ref} from "vue";
import type {PermissionDefine} from "@/api/system-service/types.ts";
import {
  addOrUpdatePermissionDefineApi, getPermissionDefineApi,
  isPermissionCodeExistApi
} from "@/api/system-service/permissionDefine.ts";

const visible = ref(false)
const submitting=ref(false);
const loading = ref(false);
const isUpdate=ref(false);
const permissionDefineDialog=ref()
const permissionDefineForm=ref()
const model=ref<PermissionDefine>({
  permissionCode:"",
  permissionLabel:"",
  permissionType:"menu"
});
const rules = {
  permissionCode: [
    {required: true, message: '请输入权限编码', trigger: 'blur'},
    {max: 20, message: '权限编码最大长度为20', trigger: "blur"},
    {pattern: /^[a-zA-Z0-9-_]+$/, message: '权限编码必须为字母数字下划线或中横线', trigger: 'blur'},
    {validator:async (rule:any, value:any, callback:any)=>{
        if (isUpdate.value){
          callback()
        }else{
          if (value&&value.length>0) {
            let isPermissionCodeExist:boolean=await isPermissionCodeExistApi(value)
            if (isPermissionCodeExist){
              callback(new Error('权限编码已经存在'))
            }
          }else{
            callback()
          }
        }
      },trigger:"blur"},
  ],
  permissionLabel: [
    {required: true, message: '请输入权限名称', trigger: 'blur'},
    {max: 20, message: '权限名称最大长度为20', trigger: "blur"}
  ]
}
function beforeClose(done:()=>{}) {
  submitting.value = false
  isUpdate.value = false
  model.value={
    permissionCode:"",
    permissionLabel:"",
    permissionType:"menu"
  }
  done()
}
const emit = defineEmits<{
  submitSuccess: []
}>()
function submitPermissionDefine(){
  permissionDefineForm.value.validate(async (valid: boolean) => {
    if (valid) {
      submitting.value = true
      await addOrUpdatePermissionDefineApi(model.value)
      submitting.value = false
      permissionDefineDialog.value.handleClose()
      emit("submitSuccess")
    }
  })
}
defineExpose({
  show: async function (permissionCode:string) {
    visible.value = true;
    if (permissionCode){
      isUpdate.value = true
      loading.value = true
      model.value=await getPermissionDefineApi(permissionCode)
      loading.value = false
    }else{
      console.log('新增')
    }
  }
})
const options=[{
  value:"menu",
  label:"菜单"
},{
  value:"button",
  label:"按钮"
}]
</script>

<template>
  <el-dialog ref="permissionDefineDialog" v-model="visible" :before-close="beforeClose" :close-on-click-modal="false" :title="isUpdate ? '编辑权限' : '新增权限'" width="500px" draggable destroy-on-close>
    <el-card style="width: 100%" shadow="never" v-loading="loading">
      <el-form ref="permissionDefineForm" v-loading="submitting" :model="model" :rules="rules" label-width="90px" label-suffix=":">
      <el-form-item label="权限编码" required prop="permissionCode">
        <el-input v-model="model.permissionCode" placeholder="请输入权限编码" :disabled="isUpdate"/>
      </el-form-item>
      <el-form-item label="权限名称" required prop="permissionLabel">
        <el-input v-model="model.permissionLabel" placeholder="请输入权限名称"/>
      </el-form-item>
      <el-form-item label="权限类型" required>
        <el-select v-model="model.permissionType" placeholder="请选择权限类型" style="width: 100%">
          <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
    </el-form>
    </el-card>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="permissionDefineDialog.handleClose()">取消</el-button>
        <el-button type="primary" @click="submitPermissionDefine" :loading="submitting">确定</el-button>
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
