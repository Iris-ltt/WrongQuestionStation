<!-- **通用状态提示子组件**，专门用来统一展示三种状态：加载中、加载出错、空数据 -->

<script setup lang="ts">
// 通用状态面板：加载中、加载失败、暂无数据显示在这里
// defineProps定义父组件传进来的数据
defineProps({
  loading: {
    type: Boolean,
    default: false
  },
  errorMsg: {
    type: String,
    default: ''
  },
  empty: {
    type: Boolean,
    default: false
  },
  emptyText: {
    type: String,
    default: '暂无数据'
  }
})

// defineEmits定义能通知父组件做的事，这里只有重试
const emit = defineEmits(['retry'])
</script>

<template>
  <div v-if="loading" class="state">加载中...</div>
  <div v-else-if="errorMsg !== ''" class="state error">
    <p>{{ errorMsg }}</p>
    <button @click="emit('retry')">重试</button>
  </div>
  <div v-else-if="empty" class="state empty">{{ emptyText }}</div>
</template>

<style scoped>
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
