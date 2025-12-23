<template>
  <div class="my-project-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>首页 > 我的项目</span>
        </div>
      </template>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column type="expand">
          <template #default="props">
            <div style="padding: 20px">
              <p><b>项目简介：</b> {{ props.row.introduction }}</p>
              <p><b>成员信息：</b> {{ props.row.members }}</p>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="项目名称" prop="projectName" min-width="180" />
        <el-table-column label="项目级别" prop="level" width="100" />
        <el-table-column label="项目类别" prop="category" width="120" />
        <el-table-column label="负责人姓名" prop="leaderName" width="100" />
        <el-table-column label="负责人学号" prop="leaderId" width="120" />
        <el-table-column label="学院" prop="college" width="120" />
        <el-table-column label="联系电话" prop="phone" width="120" />
        <el-table-column label="项目经费" prop="budget" width="100" />

        <el-table-column label="审核节点" width="100">
          <template #default="scope">
            <el-tag type="success" v-if="scope.row.status === '通过'">审核通过</el-tag>
            <el-tag type="warning" v-else-if="scope.row.status === '审核中'">学院审核中</el-tag>
            <el-tag type="danger" v-else>已驳回</el-tag>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="100">
          <template #default>
            <el-button type="primary" link>下载</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'

// 模拟数据，对应截图里的列
const tableData = ref([
  {
    projectName: '基于SpringBoot的大创管理系统',
    level: '国家级',
    category: '创新训练项目',
    leaderName: '薛朝阳',
    leaderId: '209064097',
    college: '计算机学院',
    phone: '13800138000',
    budget: '5000',
    status: '审核中',
    introduction: '这是一个模拟的项目简介...',
    members: '张三, 李四'
  }
])
</script>

<style scoped>
.my-project-container {
  padding: 20px;
}
</style>