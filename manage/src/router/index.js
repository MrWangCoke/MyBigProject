import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import Layout from '../views/Layout.vue' // 引入布局
import StudentApply from '../views/student/StudentApply.vue'
import StudentMyProject from '../views/student/StudentMyProject.vue'
import AdminProject from '../views/admin/AdminProject.vue'

// ... import 语句 ...

const routes = [
    { path: '/', redirect: '/login' },
    { path: '/login', name: 'Login', component: Login }, // 登录页单独在外面
    {
        path: '/layout',
        component: Layout, // 布局页在这里
        redirect: '/student/apply',
        children: [
            // 里面的子页面才会显示在布局里
            { path: '/student/apply', component: StudentApply },
            { path: '/student/my-project', component: StudentMyProject },
            { path: '/admin/project', component: AdminProject }
        ]
    }
]
// ...

const router = createRouter({
    history: createWebHistory(),
    routes
})

export default router