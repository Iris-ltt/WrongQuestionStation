<!-- 根组件: 负责网站固定头部标题、导航，加上**响应式移动端适配**，是页面骨架-->

<!-- 根组件: 放网站头部标题 + 导航链接-->

<script setup lang="ts">
</script>

<template>
  <div class="app">
    <h1>错题学习站</h1>
    <header>
      <nav>
      <RouterLink to="/">错题列表</RouterLink>
      <RouterLink to="/statistics">学习统计</RouterLink>
    </nav>
    </header>
    <main>
      <!-- `<RouterView />` 是路由出口：访问不同地址时，对应的页面组件(列表 / 详情 / 统计)就渲染在这里 -->
      <RouterView />
    </main>
  </div>
</template>

<style>
body {
  margin: 0;
  font-family: "Microsoft YaHei", sans-serif;
}
.app {
  max-width: 900px;
  margin: 0 auto;
  padding: 20px;
}
nav a {
  margin-right: 20px;
}

/* 媒体查询，原因：768px以下按手机屏幕适配，桌面端保持原样 */
@media (max-width: 768px) {
  .app {
    /* 手机左右留白缩小，内容区更宽 */
    padding: 10px;
  }
  h1 {
    /* 标题字号调小 */
    font-size: 22px;
  }
  nav a {
    /* 导航间距和字号调小，避免换行 */
    margin-right: 12px;
    font-size: 14px;
  }
  /* 给页面区加横向滚动，原因：5列的表格手机放不下，允许左右滑动查看 */
  section {
    overflow-x: auto;
  }
  table {
    /* 表格给个最小宽度，超出部分靠滚动 */
    min-width: 500px;
  }
}
</style>
