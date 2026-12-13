// Pinia 是 Vue3 官方推荐状态管理库,把多个页面共享的数据和筛选条件集中存放
// **Pinia 的组合式仓库（setup 写法）**，用来存放多个页面共享的数据、函数

import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getQuestions } from '../api/question'
import type { Question } from '../types'

// defineStore第一个参数是仓库唯一名字，第二个参数用函数返回数据和方法
export const useQuestionStore = defineStore('question', () => {
  // 全部错题，列表页和详情页共用这一份数据
  const allData = ref<Question[]>([])

  // 三个筛选条件，也属于页面状态，一起放进仓库
  const selectedSubject = ref('全部')
  const keyword = ref('')
  const currentPage = ref(1)

  // 加载状态和错误信息
  // 【修改】原来ref(false)→改成ref(true)，原因：首屏先显示加载中，避免闪一下空状态
  const loading = ref(true)
  const errorMsg = ref('')

  // 拉数据：按当前选中的学科请求后端
  function loadData() {
    errorMsg.value = ''
    loading.value = true
    let param = ''
    if (selectedSubject.value !== '全部') {
      param = selectedSubject.value
    }
    getQuestions(param).then(data => {
      allData.value = data
      currentPage.value = 1
      loading.value = false
    }).catch(err => {
      console.error('加载失败', err)
      errorMsg.value = '加载失败，请检查后端是否启动'
      loading.value = false
    })
  }

  // 改掌握状态成功后，只更新共享数据里对应的那一条
  function setMastered(id: number, flag: boolean) {
    for (let i = 0; i < allData.value.length; i++) {
      if (allData.value[i].id === id) {
        allData.value[i].mastered = flag
      }
    }
  }

  // 必须return出去，组件里才能用到
  return {
    allData,
    selectedSubject,
    keyword,
    currentPage,
    loading,
    errorMsg,
    loadData,
    setMastered
  }
})
