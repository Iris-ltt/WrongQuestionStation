// vue 包导入 `createApp`，用来创建 Vue 应用实例
import { createApp } from 'vue'
import { createPinia } from 'pinia'
// 导入根组件 `App.vue`，所有页面都从它开始渲染
import App from './App.vue'
import router from './router'

// 创建应用实例，根组件是 `App`
const app = createApp(App)
// 安装 Pinia 插件
app.use(createPinia())
// 安装路由！ 加上这一行，`RouterView`、`RouterLink` 才可以正常工作，路由跳转才生效。
app.use(router)
// 把整个 Vue 应用挂载到 `index.html` 里面 id 为 `app` 的 DOM 元素上
app.mount('#app')