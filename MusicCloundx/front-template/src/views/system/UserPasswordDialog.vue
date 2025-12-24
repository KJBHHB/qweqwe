<script setup lang="ts">
import {ref} from "vue";
import {
  updateSystemUserPasswordApi
} from "@/api/system-service/systemUser.ts";

const visible=ref(false);
const submitting=ref(false);
const userPasswordDialog=ref()
const userPasswordForm=ref()
const model=ref({
  userName:'',
  password:'',
  replyPassword:'',
});
const rules = {
  password: [
    {required: true, message: '请输入密码', trigger: 'blur'},
    {max: 20, message: '密码最大长度为20', trigger: "blur"},
    {pattern: /^[a-zA-Z0-9-_]+$/, message: '密码必须为字母数字下划线或中横线', trigger: 'blur'},
  ],
  replyPassword: [
    {required: true, message: '请输入密码', trigger: 'blur'},
    {max: 20, message: '密码最大长度为20', trigger: "blur"},
    {pattern: /^[a-zA-Z0-9-_]+$/, message: '密码必须为字母数字下划线或中横线', trigger: 'blur'},
    {validator:async (rule:any, value:any, callback:any)=>{
        if (value&&value.length>0) {
          if (value!==model.value.password){
            callback(new Error('两次输入的密码不匹配'))
          }
        }else{
          callback()
        }
      },trigger:"blur"},
  ]
}
function beforeClose(done:()=>{}) {
  submitting.value = false
  model.value={
    userName:'',
    password:'',
    replyPassword:'',
  }
  done()
}
function submitUserPasswordForm(){
  userPasswordForm.value.validate(async (valid: boolean) => {
    if (valid) {
      submitting.value = true
      await updateSystemUserPasswordApi(model.value.userName,model.value.password)
      submitting.value = false
      userPasswordDialog.value.handleClose()
    }
  })
}
defineExpose({
  show: async function (userName:string) {
    visible.value = true;
    model.value.userName = userName;
  }
})
</script>

<template>
  <el-dialog ref="userPasswordDialog" v-model="visible" :before-close="beforeClose" :close-on-click-modal="false" title="修改密码" width="500px" draggable destroy-on-close>
    <el-card style="width: 100%" shadow="never">
      <el-form ref="userPasswordForm" v-loading="submitting" :model="model" :rules="rules" label-width="85px" label-suffix=":">
        <el-form-item label="密码" required prop="password">
          <el-input v-model="model.password" clearable placeholder="请输入密码"/>
        </el-form-item>
        <el-form-item label="确认密码" required prop="replyPassword">
          <el-input v-model="model.replyPassword" type="password" clearable placeholder="请再次输入密码"/>
        </el-form-item>
      </el-form>
    </el-card>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="userPasswordDialog.handleClose()">取消</el-button>
        <el-button type="primary" @click="submitUserPasswordForm" :loading="submitting">确定</el-button>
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
