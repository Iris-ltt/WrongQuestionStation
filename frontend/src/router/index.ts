// Vue Router 的路由配置，**路由懒加载方案**。把组件改成动态 `import`
// 实现代码分割，不再一次性把所有页面打包进首屏 bundle；访问对应路由时才加载该页面组件，用来优化首屏性能

// Vue Router的路由配置文件
// 定义页面地址和组件的对应关系，实现单页应用跳转
import { createRouter, createWebHistory } from 'vue-router'

// 【修改】原来顶部三行静态import→改成箭头函数动态import，原因：打包时拆成独立文件，首屏只下载列表页
// 动态import返回Promise，进入这个路由时才会去下载对应文件
const QuestionList = () => import('../views/QuestionList.vue')
const QuestionDetail = () => import('../views/QuestionDetail.vue')
const Statistics = () => import('../views/Statistics.vue')

const routes = [
  { path: '/', name: 'list', component: QuestionList },
  { path: '/question/:id', name: 'detail', component: QuestionDetail },
  { path: '/statistics', name: 'statistics', component: Statistics }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
