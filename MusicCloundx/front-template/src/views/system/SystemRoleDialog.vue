<script setup lang="ts">
import {ref} from "vue";
import type {SystemRole} from "@/api/system-service/types.ts";
import {
  addOrUpdateSystemRoleApi, getSystemRoleApi,
  isRoleCodeExistApi
} from "@/api/system-service/systemRole.ts";

const visible = ref(false)
const submitting=ref(false);
const loading = ref(false);
const isUpdate=ref(false);
const systemRoleDialog=ref()
const systemRoleForm=ref()
const model=ref<SystemRole>({
  roleCode:"",
  roleLabel:""
});
const rules = {
  roleCode: [
    {required: true, message: '请输入角色编码', trigger: 'blur'},
    {max: 20, message: '角色编码最大长度为20', trigger: "blur"},
    {pattern: /^[a-zA-Z0-9-_]+$/, message: '角色编码必须为字母数字下划线或中横线', trigger: 'blur'},
    {validator:async (rule:any, value:any, callback:any)=>{
        if (isUpdate.value){
          callback()
        }else{
          if (value&&value.length>0) {
            let isPermissionCodeExist:boolean=await isRoleCodeExistApi(value)
            if (isPermissionCodeExist){
              callback(new Error('角色编码已经存在'))
            }
          }else{
            callback()
          }
        }
      },trigger:"blur"},
  ],
  roleLabel: [
    {required: true, message: '请输入角色名称', trigger: 'blur'},
    {max: 20, message: '角色名称最大长度为20', trigger: "blur"}
  ]
}
function beforeClose(done:()=>{}) {
  submitting.value = false
  isUpdate.value = false
  model.value={
    roleCode:"",
    roleLabel:""
  }
  done()
}
const emit = defineEmits<{
  submitSuccess: []
}>()
function submitSystemRole(){
  systemRoleForm.value.validate(async (valid: boolean) => {
    if (valid) {
      submitting.value = true
      await addOrUpdateSystemRoleApi(model.value)
      submitting.value = false
      systemRoleDialog.value.handleClose()
      emit("submitSuccess")
    }
  })
}
defineExpose({
  show: async function (roleCode:string) {
    visible.value = true;
    if (roleCode){
      isUpdate.value = true
      loading.value = true
      model.value=await getSystemRoleApi(roleCode)
      loading.value = false
    }else{
      console.log('新增')
    }
  }
})
</script>

<template>
  <el-dialog ref="systemRoleDialog" v-model="visible" :before-close="beforeClose" :close-on-click-modal="false" :title="isUpdate ? '编辑角色' : '新增角色'" width="500px" draggable destroy-on-close>
    <el-card style="width: 100%" shadow="never" v-loading="loading">
      <el-form ref="systemRoleForm" v-loading="submitting" :model="model" :rules="rules" label-width="90px" label-suffix=":">
        <el-form-item label="角色编码" required prop="roleCode">
          <el-input v-model="model.roleCode" placeholder="请输入角色编码" :disabled="isUpdate"/>
        </el-form-item>
        <el-form-item label="角色名称" required prop="roleLabel">
          <el-input v-model="model.roleLabel" placeholder="请输入角色名称"/>
        </el-form-item>
      </el-form>
    </el-card>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="systemRoleDialog.handleClose()">取消</el-button>
        <el-button type="primary" @click="submitSystemRole" :loading="submitting">确定</el-button>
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
