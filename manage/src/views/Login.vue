<template>
  <div class="login-container">
    <div class="login-box">
      <div class="title">大创项目管理平台</div>
      <el-form :model="form" ref="loginForm">
        <el-form-item>
          <el-input v-model="form.username" placeholder="请输入用户名/学号" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" placeholder="请输入密码" show-password />
        </el-form-item>
        <el-form-item>
          <el-select v-model="form.role" placeholder="请选择身份" style="width: 100%">
            <el-option label="学生" :value="0" />
            <el-option label="二级管理员" :value="1" />
          </el-select>
        </el-form-item>
        <el-button type="primary" class="login-btn" @click="handleLogin">登录</el-button>
      </el-form>
    </div>
  </div>
</template>
<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios' // 1. 引入 axios

const router = useRouter()
const form = reactive({
  username: '',
  password: '',
  role: null
})

const handleLogin = async () => {
  // 1. 基础非空校验
  if (!form.username || !form.password) {
    ElMessage.warning('请输入用户名和密码')
    return
  }
  if (form.role === null) {
    ElMessage.warning('请选择身份')
    return
  }

  try {
    // 2. 发送真实请求给后端 (http://localhost:8080/api/login)
    // 注意：这里直接写后端全路径，或者配置代理
    const res = await axios.post('http://localhost:8080/api/login', {
      username: form.username,
      password: form.password,
      role: form.role
    })

    // 3. 后端返回成功 (code === 200)
    if (res.data.code === 200) {
      ElMessage.success('登录成功')

      // 保存用户信息和Token
      localStorage.setItem('user', JSON.stringify(res.data.data))

      // 跳转
      if (form.role === 0) {
        router.push('/student/apply')
      } else {
        router.push('/admin/project')
      }
    } else {
      // 后端返回失败 (比如密码错误)
      ElMessage.error(res.data.msg || '登录失败')
    }
  } catch (error) {
    console.error(error)
    ElMessage.error('连接服务器失败，请检查后端是否启动')
  }
}
</script>

<style scoped>
.login-container { background-color: #2d3a4b; height: 100vh; width: 100%; display: flex; justify-content: center; align-items: center; }
.login-box { width: 400px; background: white; padding: 40px; border-radius: 8px; box-shadow: 0 0 20px rgba(255, 255, 255, 0.5); text-align: center; }
.title { font-size: 24px; font-weight: bold; margin-bottom: 30px; color: #333; }
.login-btn { width: 100%; margin-top: 10px; background-color: #409EFF; height: 40px; font-size: 16px; }
</style>