<template>
  <div class="common-layout">
    <el-container>
      <el-aside width="200px" class="aside-menu">
        <div class="logo">大创管理平台</div>

        <el-menu
            active-text-color="#ffd04b"
            background-color="#304156"
            class="el-menu-vertical-demo"
            default-active="1"
            text-color="#fff"
            router
        >
          <template v-if="role == 1">
            <el-menu-item index="/admin/project">
              <el-icon><Menu /></el-icon>
              <span>立项管理</span> </el-menu-item>
          </template>

          <template v-else>
            <el-menu-item index="/student/apply">
              <el-icon><DocumentAdd /></el-icon>
              <span>申请项目</span> </el-menu-item>
            <el-menu-item index="/student/my-project">
              <el-icon><Document /></el-icon>
              <span>我的项目</span> </el-menu-item>
          </template>
        </el-menu>
      </el-aside>

      <el-container>
        <el-header class="header">
          <div class="header-left">
            <span>{{ role == 1 ? '二级管理员端' : '学生端' }}</span>
          </div>
          <div class="header-right">
            <span>{{ username }}</span>
            <el-button type="danger" size="small" style="margin-left: 15px;" @click="logout">退出</el-button>
          </div>
        </el-header>

        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Menu, Document, DocumentAdd } from '@element-plus/icons-vue' // 记得安装图标库

const router = useRouter()
const role = ref(0) // 0-学生, 1-管理员
const username = ref('')

onMounted(() => {
  // 从浏览器缓存获取用户信息
  const userStr = localStorage.getItem('user')
  if (userStr) {
    const user = JSON.parse(userStr)
    role.value = user.role
    username.value = user.username || '用户'
  }
})

const logout = () => {
  localStorage.removeItem('user')
  router.push('/login')
}
</script>

<style scoped>
.common-layout, .el-container {
  height: 100vh; /* 全屏高度 */
}

.aside-menu {
  background-color: #304156;
  color: white;
}

.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  font-size: 18px;
  font-weight: bold;
  background-color: #2b2f3a;
  color: white;
}

.el-menu {
  border-right: none;
}

.header {
  background-color: #409EFF; /* 对应截图 (6) 的蓝色顶部 */
  color: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 16px;
}
</style>