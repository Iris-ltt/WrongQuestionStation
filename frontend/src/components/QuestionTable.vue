<!-- **纯展示型子组件（错题表格组件）** -->

<script setup lang="ts">
// 错题表格：只负责把传进来的数据显示成表格，不管数据从哪来

import type { Question } from '../types'

// items是父组件传进来的当前页数据
defineProps<{
  items: Question[]
}>()

// 把布尔值显示成中文
function masterText(flag: boolean) {
  if (flag) {
    return '已掌握'
  }
  return '未掌握'
}
</script>

<template>
  <table>
    <thead>
      <tr>
        <th>学科</th>
        <th>题目</th>
        <th>知识点</th>
        <th>状态</th>
        <th>操作</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="item in items" :key="item.id">
        <td>{{ item.subject }}</td>
        <td>{{ item.question }}</td>
        <td>{{ item.knowledgePoint }}</td>
        <td>{{ masterText(item.mastered) }}</td>
        <td><RouterLink :to="'/question/' + item.id">查看</RouterLink></td>
      </tr>
    </tbody>
  </table>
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
</style>
