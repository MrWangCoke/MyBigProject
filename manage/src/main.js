import { createApp } from 'vue'
// import './style.css' // 这一行如果报错就注释掉
import App from './App.vue'
import router from './router'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'

// ✅ 1. 引入图标库
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

const app = createApp(App)

// ✅ 2. 注册所有图标 (关键步骤！没有这步 Layout.vue 会报错)
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}

app.use(router)
app.use(ElementPlus)
app.mount('#app')