<script setup lang="ts">
import { onMounted, ref } from "vue";
import type { DataPage } from "@/api/types.ts";
import type { PermissionDefine } from "@/api/system-service/types.ts";
import {
  deletePermissionDefineApi,
  findPermissionDefineApi
} from "@/api/system-service/permissionDefine.ts";
import PermissionDefineDialog from "@/views/system/PermissionDefineDialog.vue";
import { useArrayMap } from "@vueuse/core";
import { ElMessageBox, ElMessage } from "element-plus"
import { 
  Plus, 
  Delete, 
  Refresh, 
  Search,
  Edit,
  Menu,
  Pointer
} from '@element-plus/icons-vue'

const loading = ref<boolean>(false);
const selected = ref<boolean>(false)
const permissionDialog = ref()
const dataTable = ref()
const searchQuery = ref('')

const dataPage = ref<DataPage<PermissionDefine>>({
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

function selectionChange(selections: PermissionDefine[]) {
  selected.value = selections.length > 0
}

async function findDataPage() {
  loading.value = true
  try {
    dataPage.value = await findPermissionDefineApi(dataPage.value.pageNumber, dataPage.value.pageSize)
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

function showPermissionDialog(permissionCode?: string) {
  permissionDialog.value.show(permissionCode)
}

async function deletePermissionDefine(permissionCodes: string[]) {
  ElMessageBox.confirm('确认删除选中的权限定义吗？此操作不可撤销。', '警告', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
    draggable: true
  }).then(async () => {
    await deletePermissionDefineApi(permissionCodes)
    ElMessage.success('删除成功')
    await findDataPage()
  }).catch(() => { })
}

function batchDelete() {
  let rows = dataTable.value.getSelectionRows();
  let permissionCodes = useArrayMap(rows, (row: any) => {
    return row.permissionCode
  })
  deletePermissionDefine(permissionCodes.value)
}
</script>

<template>
  <div class="page_container">
    <!-- 搜索栏 -->
    <el-card shadow="never" class="search_card">
      <el-form :inline="true" class="search_form">
        <el-form-item label="权限名称">
          <el-input v-model="searchQuery" placeholder="请输入权限名称" clearable @keyup.enter="findDataPage" />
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
            <el-button type="primary" :icon="Plus" @click="showPermissionDialog()">新增权限</el-button>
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
        row-key="permissionDefineId" 
        stripe 
        border 
        style="width: 100%"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column type="index" label="序号" width="70" align="center" />
        <el-table-column prop="permissionCode" label="权限编码" width="220" sortable>
          <template #default="{row}">
            <el-tag size="small" type="info" effect="plain">{{ row.permissionCode }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="permissionLabel" label="权限名称" min-width="150" sortable />
        <el-table-column prop="permissionType" label="权限类型" width="120" align="center" sortable>
          <template #default="{row}">
            <el-tag :type="row.permissionType === 'menu' ? 'success' : 'warning'" effect="light">
              <el-icon class="mr-5">
                <component :is="row.permissionType === 'menu' ? Menu : Pointer" />
              </el-icon>
              {{ row.permissionType === 'menu' ? '菜单' : '按钮' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="permissionDefineId" label="权限ID" width="280" show-overflow-tooltip />
        
        <el-table-column label="操作" width="150" fixed="right" align="center">
          <template #default="{row}">
            <el-button-group>
              <el-tooltip content="编辑" placement="top">
                <el-button type="primary" :icon="Edit" link @click="showPermissionDialog(row.permissionCode)">修改</el-button>
              </el-tooltip>
              <el-tooltip content="删除" placement="top">
                <el-button type="danger" :icon="Delete" link @click="deletePermissionDefine([row.permissionCode])">删除</el-button>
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
    <permission-define-dialog ref="permissionDialog" @submit-success="findDataPage" />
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

.mr-5 {
  margin-right: 5px;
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

