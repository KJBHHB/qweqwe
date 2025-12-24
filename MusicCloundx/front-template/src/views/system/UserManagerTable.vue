<script setup lang="ts">
import { onMounted, ref } from "vue";
import type { DataPage } from "@/api/types.ts";
import type { SystemUser } from "@/api/system-service/types.ts";
import {
  deleteSystemUserApi,
  findSystemUserApi,
  activatedSystemUserApi,
} from "@/api/system-service/systemUser.ts";
import SystemUserDialog from "@/views/system/SystemUserDialog.vue";
import { useArrayMap } from "@vueuse/core";
import { ElMessageBox, ElMessage } from "element-plus";
import { 
  Plus, 
  Delete, 
  Refresh, 
  Search, 
  Edit, 
  Setting, 
  Key,
  Check,
  Close,
  User
} from '@element-plus/icons-vue'
import UserRoleDialog from "@/views/system/UserRoleDialog.vue";
import UserPasswordDialog from "@/views/system/UserPasswordDialog.vue";

const loading = ref<boolean>(false);
const selected = ref<boolean>(false)
const userDialog = ref()
const userRoleDialog = ref()
const dataTable = ref()
const userPasswordDialog = ref()
const searchQuery = ref({
  fullName: '',
  userName: ''
})

const dataPage = ref<DataPage<SystemUser>>({
  pageNumber: 1,
  pageSize: 10,
  totalCount: 0,
  content: []
})

function onSizeChange(pageSize: number) {
  dataPage.value.pageSize = pageSize;
  findDataPage()
}

function onCurrentChange(pageNumber: number) {
  dataPage.value.pageNumber = pageNumber;
  findDataPage()
}

function selectionChange(selections: SystemUser[]) {
  selected.value = selections.length > 0
}

async function findDataPage() {
  loading.value = true
  try {
    dataPage.value = await findSystemUserApi(searchQuery.value, dataPage.value.pageNumber, dataPage.value.pageSize)
  } catch (error: any) {
    ElMessage.error(error.message || '获取数据失败')
  } finally {
    loading.value = false
  }
}

function resetSearch() {
  searchQuery.value = {
    fullName: '',
    userName: ''
  }
  findDataPage()
}

onMounted(() => {
  findDataPage()
})

function showSystemUserDialog(userName?: string) {
  userDialog.value.show(userName)
}

async function deleteSystemRole(userNames: string[]) {
  ElMessageBox.confirm('确认删除选中的用户吗？此操作不可撤销。', '警告', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
    draggable: true
  }).then(async () => {
    await deleteSystemUserApi(userNames)
    ElMessage.success('删除成功')
    await findDataPage()
  }).catch(() => { })
}

function batchDelete() {
  let rows = dataTable.value.getSelectionRows();
  let userNames = useArrayMap(rows, (row: any) => {
    return row.userName
  })
  deleteSystemRole(userNames.value)
}

function showUserRoleDialog(userName: string) {
  userRoleDialog.value.show(userName)
}

function heightFormatter(row: SystemUser) {
  return `${row.height} CM`;
}

async function activeUser(userName: string, activated: boolean) {
  await activatedSystemUserApi(userName, activated);
  ElMessage.success(activated ? '用户已激活' : '用户已停用')
  await findDataPage()
}

function showUserPasswordDialog(userName: string) {
  userPasswordDialog.value.show(userName);
}
</script>

<template>
  <div class="page_container">
    <!-- 搜索栏 -->
    <el-card shadow="never" class="search_card">
      <el-form :inline="true" :model="searchQuery" class="search_form">
        <el-form-item label="姓名">
          <el-input v-model="searchQuery.fullName" placeholder="请输入姓名" clearable @keyup.enter="findDataPage" />
        </el-form-item>
        <el-form-item label="用户名">
          <el-input v-model="searchQuery.userName" placeholder="请输入用户名" clearable @keyup.enter="findDataPage" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :icon="Search" @click="findDataPage">查询</el-button>
          <el-button :icon="Refresh" @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 数据表格 -->
    <el-card shadow="never" class="table_card mt-20">
      <template #header>
        <div class="table_header">
          <div class="left">
            <el-button type="primary" :icon="Plus" @click="showSystemUserDialog()">新增用户</el-button>
            <el-button type="danger" :icon="Delete" :disabled="!selected" @click="batchDelete">批量删除</el-button>
          </div>
          <div class="right">
            <el-tooltip content="刷新数据" placement="top">
              <el-button :icon="Refresh" circle @click="findDataPage" />
            </el-tooltip>
          </div>
        </div>
      </template>

      <el-table 
        ref="dataTable" 
        v-loading="loading" 
        :data="dataPage.content" 
        @selection-change="selectionChange"
        row-key="userId" 
        stripe 
        border 
        style="width: 100%"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column type="index" label="序号" width="70" align="center" />
        <el-table-column prop="userName" label="用户名" width="120" sortable />
        <el-table-column prop="fullName" label="姓名" min-width="120" sortable>
          <template #default="{row}">
            <div class="user_cell">
              <el-avatar :size="24" :icon="User" class="mr-10" />
              {{ row.fullName }}
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="activated" label="状态" width="100" align="center">
          <template #default="{row}">
            <el-tag :type="row.activated ? 'success' : 'danger'" effect="light">
              {{ row.activated ? '已激活' : '已停用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="gender" label="性别" width="80" align="center">
          <template #default="{row}">
            <span :class="row.gender === 'male' ? 'text_blue' : 'text_pink'">
              {{ row.gender === 'male' ? '男' : '女' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="birthday" label="出生日期" width="120" align="center" />
        <el-table-column prop="height" label="身高" width="100" align="center" :formatter="heightFormatter" />
        
        <el-table-column label="操作" width="280" fixed="right" align="center">
          <template #default="{row}">
            <el-button-group>
              <el-tooltip content="编辑" placement="top">
                <el-button type="primary" :icon="Edit" link @click="showSystemUserDialog(row.userName)">修改</el-button>
              </el-tooltip>
              <el-tooltip :content="row.activated ? '停用' : '激活'" placement="top">
                <el-button 
                  :type="row.activated ? 'warning' : 'success'" 
                  :icon="row.activated ? Close : Check" 
                  link 
                  @click="activeUser(row.userName, !row.activated)"
                >
                  {{ row.activated ? '停用' : '激活' }}
                </el-button>
              </el-tooltip>
              <el-tooltip content="角色分配" placement="top">
                <el-button type="info" :icon="Setting" link @click="showUserRoleDialog(row.userName)">权限</el-button>
              </el-tooltip>
              <el-tooltip content="重置密码" placement="top">
                <el-button type="success" :icon="Key" link @click="showUserPasswordDialog(row.userName)">密码</el-button>
              </el-tooltip>
              <el-tooltip content="删除" placement="top">
                <el-button type="danger" :icon="Delete" link @click="deleteSystemRole([row.userName])">删除</el-button>
              </el-tooltip>
            </el-button-group>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination_container">
        <el-pagination
          v-model:current-page="dataPage.pageNumber"
          v-model:page-size="dataPage.pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :background="true"
          layout="total, sizes, prev, pager, next, jumper"
          :total="dataPage.totalCount"
          @size-change="onSizeChange"
          @current-change="onCurrentChange"
        />
      </div>
    </el-card>

    <!-- 对话框 -->
    <system-user-dialog ref="userDialog" @submit-success="findDataPage" />
    <user-role-dialog ref="userRoleDialog" />
    <user-password-dialog ref="userPasswordDialog" />
  </div>
</template>

<style scoped>
.page_container {
  padding: 0;
}

.search_card {
  margin-bottom: 20px;
  border: none;
  border-radius: 8px;
}

.table_card {
  border: none;
  border-radius: 8px;
}

.table_header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.user_cell {
  display: flex;
  align-items: center;
}

.pagination_container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.text_blue {
  color: #409eff;
}

.text_pink {
  color: #f56c6c;
}

.mt-20 {
  margin-top: 20px;
}

.mr-10 {
  margin-right: 10px;
}

:deep(.el-table__header-wrapper th) {
  background-color: #f8f9fa;
  color: #333;
  font-weight: 600;
}

:deep(.el-button--link) {
  padding: 4px 8px;
}
</style>
