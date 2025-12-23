<template>
  <div class="app-container">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>首页 > 项目申请</span>
          <div>
            <el-button @click="resetForm">重置</el-button>
            <el-button type="success" @click="submitForm">√ 提交</el-button>
          </div>
        </div>
      </template>

      <el-form :model="form" label-width="140px" :rules="rules" ref="ruleFormRef">

        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="项目级别" prop="level">
              <el-select v-model="form.level" placeholder="请选择">
                <el-option label="国家级" value="国家级" />
                <el-option label="省级" value="省级" />
                <el-option label="校级" value="校级" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="项目来源" prop="source">
              <el-select v-model="form.source" placeholder="请选择">
                <el-option label="自选" value="自选" />
                <el-option label="教师指定" value="教师指定" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="项目类别" prop="category">
              <el-select v-model="form.category" placeholder="请选择">
                <el-option label="创新训练项目" value="创新训练项目" />
                <el-option label="创业训练项目" value="创业训练项目" />
                <el-option label="创业实践项目" value="创业实践项目" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="学院" prop="college">
              <el-select v-model="form.college" placeholder="请选择">
                <el-option label="计算机学院" value="计算机学院" />
                <el-option label="通信学院" value="通信学院" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="项目经费 (元)" prop="budget">
              <el-input v-model="form.budget" placeholder="请输入金额" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="项目所属专业代码" prop="majorCode">
              <el-select v-model="form.majorCode" placeholder="请选择">
                <el-option label="080901" value="080901" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="项目负责人姓名">
              <el-input v-model="form.leaderName" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="项目负责人学号">
              <el-input v-model="form.leaderId" disabled />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="项目负责人联系方式" prop="contact">
              <el-input v-model="form.contact" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="项目名称" prop="projectName">
          <el-input v-model="form.projectName" />
        </el-form-item>

        <div class="section-title">指导教师信息</div>
        <el-row :gutter="20" v-for="(teacher, index) in form.teachers" :key="'teacher'+index" style="margin-bottom: 10px;">
          <el-col :span="8">
            <el-form-item :label="'指导教师姓名'" :prop="'teachers.' + index + '.name'" :rules="{ required: true, message: '必填', trigger: 'blur' }">
              <el-input v-model="teacher.name" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="工号">
              <el-input v-model="teacher.id" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="职称">
              <el-select v-model="teacher.title">
                <el-option label="教授" value="教授"/>
                <el-option label="副教授" value="副教授"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="2">
            <el-button type="primary" link @click="addTeacher" v-if="index===0">添加</el-button>
            <el-button type="danger" link @click="removeTeacher(index)" v-if="index>0">删除</el-button>
          </el-col>
        </el-row>

        <div class="section-title">成员信息</div>
        <el-row :gutter="20" v-for="(member, index) in form.members" :key="'member'+index" style="margin-bottom: 10px;">
          <el-col :span="8">
            <el-form-item label="成员姓名">
              <el-input v-model="member.name" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="成员学号">
              <el-input v-model="member.studentId" />
            </el-form-item>
          </el-col>
          <el-col :span="2">
            <el-button type="primary" link @click="addMember" v-if="index===0">添加</el-button>
            <el-button type="danger" link @click="removeMember(index)" v-if="index>0">删除</el-button>
          </el-col>
        </el-row>

        <el-form-item label="立项预期成果" prop="expectedResult">
          <el-input type="textarea" v-model="form.expectedResult" placeholder="调研报告/发表文章/..." />
        </el-form-item>

        <el-form-item label="项目简介(200字内)" prop="introduction">
          <el-input type="textarea" v-model="form.introduction" maxlength="200" show-word-limit rows="4" />
        </el-form-item>

        <el-form-item label="项目申请书">
          <el-button type="success" size="default" style="margin-right: 20px;">下载对应项目类型的申请书模板</el-button>
        </el-form-item>

        <el-form-item label="上传文件" required>
          <el-upload
              class="upload-demo"
              action="#"
              :auto-upload="false"
              :limit="1"
              accept=".pdf"
              :on-change="handleFileChange"
          >
            <el-button type="primary">选取文件</el-button>
            <el-button type="success" style="margin-left: 10px;">确认上传</el-button>
            <template #tip>
              <div class="el-upload__tip">
                只能上传pdf文件，且不超过2M
              </div>
            </template>
          </el-upload>
        </el-form-item>

      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'

const ruleFormRef = ref()

const form = reactive({
  level: '',
  source: '',
  category: '',
  college: '',
  budget: '',
  majorCode: '',
  leaderName: '薛朝阳', // 模拟当前登录人
  leaderId: '209064097',
  contact: '',
  projectName: '',
  teachers: [{ name: '', id: '', title: '' }], // 默认至少一个导师
  members: [{ name: '', studentId: '' }],
  expectedResult: '',
  introduction: ''
})

const rules = {
  level: [{ required: true, message: '请选择项目级别', trigger: 'change' }],
  projectName: [{ required: true, message: '请输入项目名称', trigger: 'blur' }],
  // 其他必填项可按需添加
}

const addTeacher = () => {
  form.teachers.push({ name: '', id: '', title: '' })
}

const removeTeacher = (index) => {
  form.teachers.splice(index, 1)
}

const addMember = () => {
  form.members.push({ name: '', studentId: '' })
}

const removeMember = (index) => {
  form.members.splice(index, 1)
}

const handleFileChange = (file) => {
  const isPDF = file.raw.type === 'application/pdf'
  const isLt2M = file.raw.size / 1024 / 1024 < 2

  if (!isPDF) {
    ElMessage.error('上传文件只能是 PDF 格式!')
    return false
  }
  if (!isLt2M) {
    ElMessage.error('上传文件大小不能超过 2MB!')
    return false
  }
  return true
}

import axios from 'axios' // 记得在顶部引入 axios

// ... 其他代码不变 ...

const submitForm = async () => {
  if (!ruleFormRef.value) return
  await ruleFormRef.value.validate(async (valid, fields) => {
    if (valid) {
      try {
        // ✅ 发送真实请求给后端
        const res = await axios.post('http://localhost:8080/api/project/add', form)

        if (res.data.code === 200) {
          ElMessage.success('提交申请成功！请通知管理员审核。')
          // 提交成功后，清空表单或者跳转
          // router.push('/student/my-project')
        } else {
          ElMessage.error('提交失败：' + res.data.msg)
        }
      } catch (error) {
        ElMessage.error('连接服务器失败')
      }
    } else {
      console.log('校验失败', fields)
    }
  })
}
const resetForm = () => {
  if (!ruleFormRef.value) return
  ruleFormRef.value.resetFields()
}
</script>

<style scoped>
.app-container {
  padding: 20px;
  background-color: #f0f2f5;
  min-height: 100vh;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.section-title {
  font-size: 14px;
  color: #606266;
  margin: 10px 0;
  font-weight: bold;
  border-left: 3px solid #409EFF;
  padding-left: 10px;
}
</style>