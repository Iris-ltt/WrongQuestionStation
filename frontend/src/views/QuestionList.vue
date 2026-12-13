<!-- **错题列表业务页面（容器组件）** -->
 <!-- **状态和请求交给 Pinia，UI 交给通用子组件，这个页面负责把它们串起来** -->

<script setup lang="ts">
// 错题列表页：数据和筛选条件走Pinia仓库，页面只负责拼装组件
import { computed, onMounted } from 'vue'
import type { Question } from '../types'
import { useQuestionStore } from '../stores/question'
import StatePanel from '../components/StatePanel.vue'
import QuestionTable from '../components/QuestionTable.vue'
import Pager from '../components/Pager.vue'

const store = useQuestionStore()

const pageSize = 3
const subjects = ['全部', '数学', '英语', '物理']

onMounted(() => {
  store.loadData()
})

function onSubjectChange() {
  store.loadData()
}

// 按关键词在前端过滤。后端没有关键词参数，只能前端做
const filteredData = computed(() => {
  const result: Question[] = []
  for (let i = 0; i < store.allData.length; i++) {
    const item = store.allData[i]
    if (item.question.indexOf(store.keyword) !== -1 || item.knowledgePoint.indexOf(store.keyword) !== -1) {
      result.push(item)
    }
  }
  return result
})

// 分页也在前端做，从过滤后的数组里切出一小段
const pageData = computed(() => {
  const start = (store.currentPage - 1) * pageSize
  return filteredData.value.slice(start, start + pageSize)
})

const totalPages = computed(() => {
  if (filteredData.value.length === 0) {
    return 1
  }
  return Math.ceil(filteredData.value.length / pageSize)
})

function prevPage() {
  if (store.currentPage > 1) {
    store.currentPage = store.currentPage - 1
  }
}

function nextPage() {
  if (store.currentPage < totalPages.value) {
    store.currentPage = store.currentPage + 1
  }
}
</script>

<template>
  <section>
    <h2>错题列表</h2>
    <div class="bar">
      <select v-model="store.selectedSubject" @change="onSubjectChange">
        <option v-for="s in subjects" :key="s" :value="s">{{ s }}</option>
      </select>
      <input type="text" v-model="store.keyword" @input="store.currentPage = 1" placeholder="搜索题目或知识点" />
    </div>

    <StatePanel
      :loading="store.loading"
      :errorMsg="store.errorMsg"
      :empty="filteredData.length === 0"
      emptyText="暂无错题，换个条件试试"
      @retry="store.loadData"
    />

    <QuestionTable
      v-if="!store.loading && store.errorMsg === '' && filteredData.length > 0"
      :items="pageData"
    />

    <Pager
      v-if="!store.loading && store.errorMsg === '' && filteredData.length > 0"
      :currentPage="store.currentPage"
      :totalPages="totalPages"
      @prev="prevPage"
      @next="nextPage"
    />

    <!-- 新增错题原图区块，原因：演示图片懒加载，滚动到可见区域才加载 -->
    <div class="image-section">
      <h3>错题原图</h3>
      <div v-for="n in 4" :key="n" class="image-item">
        <!-- loading=lazy让浏览器只在图片快进入视口时才发请求 -->
        <img :src="'/images/q' + n + '.png'" :alt="'错题原图' + n" loading="lazy" />
      </div>
    </div>
  </section>
</template>

<style scoped>
h2 {
  margin-top: 10px;
}
.bar {
  margin-bottom: 20px;
}
.bar input {
  margin-left: 10px;
}

.image-section {
  margin-top: 30px;
}
.image-item {
  margin-bottom: 20px;
}
.image-item img {
  width: 100%;
  max-width: 600px;
  height: 400px;
  display: block;
  background: #f5f5f5;
}
</style>
