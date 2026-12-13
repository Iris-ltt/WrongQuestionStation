<!-- 学习统计页面：拉取全部错题，按学科分组算总数、已掌握数、掌握率；渲染表格和ECharts柱状图、饼图 -->

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import { getQuestions } from '../api/question'
import type { Question } from '../types'
import StatePanel from '../components/StatePanel.vue'

const allData = ref<Question[]>([])
const loading = ref(true)
const errorMsg = ref('')

const barRef = ref<HTMLElement | null>(null)
const pieRef = ref<HTMLElement | null>(null)

let barChart: echarts.ECharts | null = null
let pieChart: echarts.ECharts | null = null

interface StatRow {
  subject: string
  total: number
  mastered: number
  rate: number
}
const statRows = ref<StatRow[]>([])

const subjectNames: string[] = []
const totals: number[] = []
const masteredCounts: number[] = []
const rates: number[] = []

onMounted(() => {
  // 图表容器在页面上，这里能拿到元素，初始化图表
  if (barRef.value !== null) {
    barChart = echarts.init(barRef.value)
  }
  if (pieRef.value !== null) {
    pieChart = echarts.init(pieRef.value)
  }
  loadData()
  window.addEventListener('resize', onResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', onResize)
  if (barChart !== null) {
    barChart.dispose()
  }
  if (pieChart !== null) {
    pieChart.dispose()
  }
})

function onResize() {
  if (barChart !== null) {
    barChart.resize()
  }
  if (pieChart !== null) {
    pieChart.resize()
  }
}

function loadData() {
  loading.value = true
  errorMsg.value = ''
  getQuestions().then(data => {
    allData.value = data
    buildStats()
    loading.value = false
  }).catch(err => {
    console.error('统计加载失败', err)
    errorMsg.value = '统计加载失败，请检查后端是否启动'
    loading.value = false
  })
}

// 按学科分组，算每个学科的错题数和掌握率
function buildStats() {
  subjectNames.length = 0
  totals.length = 0
  masteredCounts.length = 0
  rates.length = 0

  for (let i = 0; i < allData.value.length; i++) {
    const name = allData.value[i].subject
    if (subjectNames.indexOf(name) === -1) {
      subjectNames.push(name)
    }
  }

  for (let i = 0; i < subjectNames.length; i++) {
    const name = subjectNames[i]
    let total = 0
    let masteredCount = 0
    for (let j = 0; j < allData.value.length; j++) {
      const item = allData.value[j]
      if (item.subject === name) {
        total = total + 1
        if (item.mastered) {
          masteredCount = masteredCount + 1
        }
      }
    }
    totals.push(total)
    masteredCounts.push(masteredCount)
    const rate = Math.round(masteredCount / total * 1000) / 10
    rates.push(rate)
  }

  statRows.value = []
  for (let i = 0; i < subjectNames.length; i++) {
    statRows.value.push({
      subject: subjectNames[i],
      total: totals[i],
      mastered: masteredCounts[i],
      rate: rates[i]
    })
  }

  drawCharts()
}

function drawCharts() {
  if (barChart === null || pieChart === null) {
    return
  }
  barChart.setOption({
    title: { text: '各学科错题数量' },
    tooltip: {},
    xAxis: { type: 'category', data: subjectNames },
    yAxis: { type: 'value' },
    series: [
      { name: '错题数', type: 'bar', data: totals },
      { name: '已掌握', type: 'bar', data: masteredCounts }
    ]
  })

  const pieData: { value: number, name: string }[] = []
  for (let i = 0; i < subjectNames.length; i++) {
    pieData.push({ value: rates[i], name: subjectNames[i] })
  }
  pieChart.setOption({
    title: { text: '各学科掌握率' },
    tooltip: {},
    series: [
      {
        name: '掌握率',
        type: 'pie',
        data: pieData
      }
    ]
  })
}
</script>

<template>
  <section>
    <h2>学习统计</h2>

    <!-- 三种状态提示，分别对应加载中、失败、空数据 -->
    <StatePanel
      :loading="loading"
      :errorMsg="errorMsg"
      :empty="statRows.length === 0"
      emptyText="暂无错题数据"
      @retry="loadData"
    />

    <!-- 只在正常有数据时显示 -->
    <table v-if="!loading && errorMsg === '' && statRows.length > 0">
      <thead>
        <tr>
          <th>学科</th>
          <th>错题数</th>
          <th>已掌握</th>
          <th>掌握率</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="row in statRows" :key="row.subject">
          <td>{{ row.subject }}</td>
          <td>{{ row.total }}</td>
          <td>{{ row.mastered }}</td>
          <td>{{ row.rate }}%</td>
        </tr>
      </tbody>
    </table>

    <div ref="barRef" class="chart"></div>
    <div ref="pieRef" class="chart"></div>
  </section>
</template>

<style scoped>
table {
  width: 100%;
  border-collapse: collapse;
}
th, td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: left;
}
.chart {
  width: 100%;
  height: 320px;
  margin-top: 30px;
}
.state {
  padding: 30px;
  text-align: center;
  color: #888;
}
.state.error {
  color: #d32f2f;
}
.state.empty {
  color: #999;
}
</style>
