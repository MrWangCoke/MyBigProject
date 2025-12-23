<template>
  <div class="admin-container">
    <div class="action-bar">
      <el-button type="success" plain icon="Download" @click="exportData">批量导出数据</el-button>
      <el-button type="success" plain icon="Files" @click="downloadFiles">批量下载附件</el-button>
      <el-button type="success" plain icon="Check" @click="submitChanges">提交修改</el-button>
      <el-button type="success" plain icon="CircleCheck" @click="confirmAudit">确认审核</el-button>
    </div>

    <el-table
        :data="tableData"
        border
        style="width: 100%"
        @selection-change="handleSelectionChange"
        header-cell-class-name="table-header"
    >
      <el-table-column type="selection" width="50" align="center" />

      <el-table-column label="行序" width="60" align="center">
        <template #default="scope">
          {{ scope.$index + 1 }}
        </template>
      </el-table-column>

      <el-table-column prop="projectName" label="项目名称" min-width="150" show-overflow-tooltip />

      <el-table-column label="项目级别" width="160" align="center">
        <template #default="scope">
          <el-select v-model="scope.row.projectLevel" placeholder="请选择" size="default">
            <el-option label="国家级" value="国家级"/>
            <el-option label="省级" value="省级"/>
            <el-option label="校级" value="校级"/>
          </el-select>
        </template>
      </el-table-column>

      <el-table-column prop="projectCategory" label="项目类别" width="120" align="center" />
      <el-table-column prop="leaderName" label="负责人姓名" width="100" align="center" />
      <el-table-column prop="leaderId" label="负责人学号" width="120" align="center" />
      <el-table-column prop="phone" label="联系电话" width="120" align="center" />
      <el-table-column prop="advisorName" label="指导老师信息" width="120" align="center" />

      <el-table-column label="排名" width="160" align="center">
        <template #default="scope">
          <el-input-number
              v-model="scope.row.ranking"
              :min="1"
              size="small"
              controls-position="right"
              style="width: 100px;"
          />
        </template>
      </el-table-column>

      <el-table-column label="操作" width="180" align="center" fixed="right">
        <template #default="scope">
          <el-button link type="primary" size="small">预览</el-button>
          <el-button link type="primary" size="small">下载</el-button>
          <el-button link type="danger" size="small" @click="handleReject(scope.row)">退回</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination-container">
      <el-pagination
          background
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          :page-sizes="[10, 20, 50, 100]"
          @current-change="handlePageChange"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'

// 数据定义
const tableData = ref([])
const multipleSelection = ref([])
const total = ref(0)

// 初始化加载
const loadData = async () => {
  try {
    const res = await axios.get('http://localhost:8080/api/project/list')
    if (res.data.code === 200) {
      tableData.value = res.data.data
      total.value = tableData.value.length // 模拟总数
    }
  } catch (err) {
    ElMessage.error('无法连接到后端，请检查Java是否启动')
  }
}

onMounted(() => {
  loadData()
})

// 复选框事件
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}

// 按钮功能：导出
const exportData = () => {
  window.open('http://localhost:8080/api/project/export')
}

// 按钮功能：下载附件
const downloadFiles = () => {
  if (multipleSelection.value.length === 0) return ElMessage.warning('请先勾选项目')
  ElMessage.success('正在批量下载附件...')
}

// 按钮功能：提交修改 (保存级别和排名的变动)
const submitChanges = async () => {
  try {
    // 将整个列表发回给后端保存
    await axios.post('http://localhost:8080/api/project/audit', tableData.value)
    ElMessage.success('修改保存成功！')
  } catch (err) {
    ElMessage.error('保存失败')
  }
}

// 按钮功能：确认审核 (把选中的项目变成"通过")
const confirmAudit = async () => {
  if (multipleSelection.value.length === 0) return ElMessage.warning('请先勾选项目')

  ElMessageBox.confirm(`确定通过这 ${multipleSelection.value.length} 个项目的审核吗？`, '提示', {
    type: 'warning'
  }).then(async () => {
    // 1. 修改状态
    multipleSelection.value.forEach(item => item.status = 1)
    // 2. 发给后端
    await axios.post('http://localhost:8080/api/project/audit', multipleSelection.value)
    ElMessage.success('审核已通过！')
    loadData() // 刷新列表
  })
}

// 按钮功能：退回 (单个操作)
const handleReject = (row) => {
  ElMessageBox.prompt('请输入退回原因', '退回项目', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
  }).then(async ({ value }) => {
    row.status = 2 // 2代表驳回/退回
    await axios.post('http://localhost:8080/api/project/audit', [row])
    ElMessage.warning('项目已退回')
  })
}

const handlePageChange = () => {
  // 分页逻辑（如果是真分页，这里要调后端接口传 pageNum）
}
</script>

<style scoped>
.admin-container {
  padding: 20px;
  background-color: #fff;
  min-height: 100%;
}

.action-bar {
  margin-bottom: 20px;
  display: flex;
  gap: 10px; /* 按钮之间的间距 */
}

/* 调整表头样式，让它看起来更像截图 */
:deep(.table-header) {
  background-color: #f5f7fa;
  color: #606266;
  font-weight: bold;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-start;
}
</style>