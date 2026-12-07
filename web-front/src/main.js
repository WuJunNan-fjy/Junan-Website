import { createApp } from 'vue'

import App from './App.vue'
import router from './router'
import pinia from './stores'

// 全站共用的像素风设计系统（主页 / 博客 / 简历 / 书签）
import '@/assets/blog/styles/main.scss'

const app = createApp(App)

app.use(pinia)
app.use(router)

app.mount('#app')
