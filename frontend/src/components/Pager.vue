<!-- **纯展示型分页器子组件, 翻页的判断和数据逻辑交给父组件或者 Pinia** -->

<script setup lang="ts">
// 分页器：只显示页码和按钮，翻页动作交给父组件处理
defineProps({
  currentPage: {
    type: Number,
    default: 1
  },
  totalPages: {
    type: Number,
    default: 1
  }
})

// 通知父组件：点了上一页或下一页
const emit = defineEmits(['prev', 'next'])
</script>

<template>
  <div class="pager">
    <button @click="emit('prev')">上一页</button>
    <span>第{{ currentPage }}页，共{{ totalPages }}页</span>
    <button @click="emit('next')">下一页</button>
  </div>
</template>

<style scoped>
.pager {
  margin-top: 20px;
}
.pager button {
  margin-right: 10px;
}
</style>
