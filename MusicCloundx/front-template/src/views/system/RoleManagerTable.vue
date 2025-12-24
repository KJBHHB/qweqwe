<script setup lang="ts">
import { onMounted, ref } from "vue";
import type { DataPage } from "@/api/types.ts";
import type { SystemRole } from "@/api/system-service/types.ts";
import {
  deleteSystemRoleApi,
  findSystemRoleApi
} from "@/api/system-service/systemRole.ts";
import SystemRoleDialog from "@/views/system/SystemRoleDialog.vue";
import { useArrayMap } from "@vueuse/core";
import { ElMessageBox, ElMessage } from "element-plus";
import { 
  Plus, 
  Delete, 
  Refresh, 
  Search, 
  Edit, 
  Setting
} from '@element-plus/icons-vue'
import RolePermissionDialog from "@/views/system/RolePermissionDialog.vue";

const loading = ref<boolean>(false);
const selected = ref<boolean>(false)
const roleDialog = ref()
const rolePermissionDialog = ref()
const dataTable = ref()
const searchQuery = ref('')

const dataPage = ref<DataPage<SystemRole>>({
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

function selectionChange(selections: SystemRole[]) {
  selected.value = selections.length > 0
}

async function findDataPage() {
  loading.value = true
  try {
    // 假设 API 支持搜索参数，如果不支持则需要在前端过滤或修改后端
    dataPage.value = await findSystemRoleApi(dataPage.value.pageNumber, dataPage.value.pageSize)
  } catch (error: any) {
    ElMessage.error(error.message || '获取数据失败')
  } finally {
    loading.value = false
  }
}

function resetSearch() {
  searchQuery.value = ''
  findDataPage()
}

onMounted(() => {
  findDataPage()
})

function showSystemRoleDialog(roleCode?: string) {
  roleDialog.value.show(roleCode)
}

async function deleteSystemRole(roleCodes: string[]) {
  ElMessageBox.confirm('确认删除选中的角色吗？此操作不可撤销。', '警告', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
    draggable: true
  }).then(async () => {
    await deleteSystemRoleApi(roleCodes)
    ElMessage.success('删除成功')
    await findDataPage()
  }).catch(() => { })
}

function batchDelete() {
  let rows = dataTable.value.getSelectionRows();
  let roleCodes = useArrayMap(rows, (row: any) => {
    return row.roleCode
  })
  deleteSystemRole(roleCodes.value)
}

function showRolePermissionDialog(roleCode: string) {
  rolePermissionDialog.value.show(roleCode)
}
</script>

<template>
  <div class="page_container">
    <!-- 搜索栏 -->
    <el-card shadow="never" class="search_card">
      <el-form :inline="true" class="search_form">
        <el-form-item label="角色名称">
          <el-input v-model="searchQuery" placeholder="请输入角色名称" clearable @keyup.enter="findDataPage" />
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
            <el-button type="primary" :icon="Plus" @click="showSystemRoleDialog()">新增角色</el-button>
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
        row-key="roleId" 
        stripe 
        border 
        style="width: 100%"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column type="index" label="序号" width="70" align="center" />
        <el-table-column prop="roleCode" label="角色编码" width="180" sortable>
          <template #default="{row}">
            <el-tag size="small" effect="plain">{{ row.roleCode }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="roleLabel" label="角色名称" min-width="150" sortable />
        <el-table-column prop="roleId" label="角色ID" width="280" show-overflow-tooltip />
        
        <el-table-column label="操作" width="200" fixed="right" align="center">
          <template #default="{row}">
            <el-button-group>
              <el-tooltip content="编辑" placement="top">
                <el-button type="primary" :icon="Edit" link @click="showSystemRoleDialog(row.roleCode)">修改</el-button>
              </el-tooltip>
              <el-tooltip content="权限分配" placement="top">
                <el-button type="info" :icon="Setting" link @click="showRolePermissionDialog(row.roleCode)">权限</el-button>
              </el-tooltip>
              <el-tooltip content="删除" placement="top">
                <el-button type="danger" :icon="Delete" link @click="deleteSystemRole([row.roleCode])">删除</el-button>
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
    <system-role-dialog ref="roleDialog" @submit-success="findDataPage" />
    <role-permission-dialog ref="rolePermissionDialog" />
  </div>
</template>

<style scoped>
.page_container {
  padding: 0;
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

.pagination_container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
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

