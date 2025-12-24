<script setup lang="ts">
import {ref} from "vue";
import type {SystemUser} from "@/api/system-service/types.ts";
import {
  addOrUpdateSystemUserApi, getSystemUserApi,
  isUserNameExistApi
} from "@/api/system-service/systemUser.ts";

const visible = ref(false)
const submitting=ref(false);
const loading = ref(false);
const isUpdate=ref(false);
const systemUserDialog=ref()
const systemUserForm=ref()
const model=ref<SystemUser>({
  userName:"",
  fullName:"",
  activated:true,
  height:100,
  birthday:"",
  gender:"",
  remark:"",
});
const rules = {
  userName: [
    {required: true, message: '请输入用户名', trigger: 'blur'},
    {max: 20, message: '用户名最大长度为20', trigger: "blur"},
    {pattern: /^[a-zA-Z0-9-_]+$/, message: '用户名必须为字母数字下划线或中横线', trigger: 'blur'},
    {validator:async (rule:any, value:any, callback:any)=>{
        if (isUpdate.value){
          callback()
        }else{
          if (value&&value.length>0) {
            let isUserNameExist:boolean=await isUserNameExistApi(value)
            if (isUserNameExist){
              callback(new Error('用户名已经存在'))
            }
          }else{
            callback()
          }
        }
      },trigger:"blur"},
  ],
  fullName: [
    {required: true, message: '请输入姓名', trigger: 'blur'},
    {max: 15, message: '姓名最大长度为20', trigger: "blur"}
  ]
}
function beforeClose(done:()=>{}) {
  submitting.value = false
  isUpdate.value = false
  model.value={
    userName:"",
    fullName:"",
    activated:true,
    height:100,
    birthday:"",
    gender:"",
    remark:"",
  }
  done()
}
const emit = defineEmits<{
  submitSuccess: []
}>()
function submitSystemUser(){
  systemUserForm.value.validate(async (valid: boolean) => {
    if (valid) {
      submitting.value = true
      await addOrUpdateSystemUserApi(model.value)
      submitting.value = false
      systemUserDialog.value.handleClose()
      emit("submitSuccess")
    }
  })
}
defineExpose({
  show: async function (userName:string) {
    visible.value = true;
    if (userName){
      isUpdate.value = true
      loading.value = true
      model.value=await getSystemUserApi(userName)
      loading.value = false
    }else{
      console.log('新增')
    }
  }
})
</script>

<template>
  <el-dialog ref="systemUserDialog" v-model="visible" :before-close="beforeClose" :close-on-click-modal="false" :title="isUpdate ? '编辑用户' : '新增用户'" width="500px" draggable destroy-on-close>
    <el-card style="width: 100%" shadow="never" v-loading="loading">
      <el-form ref="systemUserForm" v-loading="submitting" :model="model" :rules="rules" label-width="80px" label-suffix=":">
        <el-form-item label="用户名" required prop="userName">
          <el-input v-model="model.userName" placeholder="请输入用户名" :disabled="isUpdate"/>
        </el-form-item>
        <el-form-item label="姓名" required prop="fullName">
          <el-input v-model="model.fullName" placeholder="请输入姓名"/>
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="model.gender" placeholder="请选择性别" style="width: 100%">
            <el-option label="男" value="male" />
            <el-option label="女" value="female" />
          </el-select>
        </el-form-item>
        <el-form-item label="身高">
          <el-input-number style="width: 100%" v-model="model.height" :min="100" :max="300" placeholder="请输入身高">
            <template #suffix>厘米</template>
          </el-input-number>
        </el-form-item>
        <el-form-item label="出生日期">
          <el-date-picker v-model="model.birthday" value-format="YYYY-MM-DD" style="width: 100%" :editable="false" placeholder="请输入出生日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="model.remark" style="width: 100%" :row="2" type="textarea" placeholder="请输入备注"></el-input>
        </el-form-item>
      </el-form>
    </el-card>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="systemUserDialog.handleClose()">取消</el-button>
        <el-button type="primary" @click="submitSystemUser" :loading="submitting">确定</el-button>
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
