<!-- **错题详情页组件**，配合路由 `/question/:id` 使用.
点击列表里的「查看」，跳转到单独页面，展示**单条错题的全部信息** -->

<script setup lang="ts">
import { useRoute } from 'vue-router'
import { ref, onMounted } from 'vue'
import { getQuestionById, updateMastered } from '../api/question';
import type { Question } from '../types';
import { useQuestionStore } from '../stores/question'

const route = useRoute()
const id = Number(route.params.id)
const store = useQuestionStore()
const item = ref<Question | null>(null)
// 页面状态：loading加载中，error出错，空字符串表示正常
const status = ref('loading')

onMounted(() => {
    loadDetail()
})

function loadDetail() {
    status.value = 'loading'
    getQuestionById(id).then(data => {
        item.value = data
        status.value = ''
    }).catch(err => {
        console.error(err)
        status.value = 'error'
    })
}

function masterText(flag: boolean) {
    if (flag) {
        return '已掌握'
    }
    return '未掌握'
}

function buttonText(flag: boolean) {
    if (flag) {
        return '取消掌握'
    }
    return '标记为已掌握'
}

// 点击按钮触发。如果还没有拿到错题数据（`item` 是 null），直接 return，不执行后面逻辑，避免报错
function toggleMastered() {
    if (item.value == null) {
        return
    }
    const newFlag = !item.value?.mastered
    updateMastered(id, newFlag).then(() => {
        if (item.value !== null) {
            store.setMastered(id, newFlag)
            item.value.mastered = newFlag
        }
    }).catch(err => {
        console.error('更新失败', err)
    })
}


</script>

<template>
    <section>
        <h2>错题详情</h2>

        <div v-if="status === 'loading'">加载中...</div>
        <div v-else-if="status === 'error'">加载失败,请刷新页面重试</div>
        <div v-else-if="item !== null">
            <p>学科：{{ item.subject }}</p>
            <p>题目：{{ item.question }}</p>
            <p>我的答案：{{ item.myAnswer }}</p>
            <p>正确答案：{{ item.correctAnswer }}</p>
            <p>知识点：{{ item.knowledgePoint }}</p>
            <p>当前状态：{{ masterText(item.mastered) }}</p>
            <p>创建时间：{{ item.createdAt }}</p>
            <button @click="toggleMastered">{{ buttonText(item.mastered) }}</button>
        </div>
        <div v-else>没有这条错题，可能已被删除</div>
        <div>
            <!-- 【修改】原来显示"<-"→改成箭头"←"，原因：符号显示更规范 -->
            <RouterLink to="/">← 返回列表</RouterLink>
        </div>
    </section>
</template>

<!-- 样式只在当前组件生效，不会污染别的页面。设置段落、按钮间距和样式 -->
<style scoped>
p {
    margin: 8px 0;
}

button {
    margin-top: 12px;
    padding: 6px 16px;
    /* 鼠标放到这个元素上的时候，光标变成**小手** */
    cursor: pointer;
}
</style>