// **api 请求封装文件**，把和后端交互的 5 个接口统一包装成函数，页面直接调用函数就行，
// 不用重复写 `request.get/post` 和取 `data`

import request from "./request";
import type { Question, QuestionInput, Result } from '../types'

// 1 查列表。subject传空字符串时，后端返回全部
// `?` 代表这个参数可选，可以不传
export function getQuestions(subject?: string) {
    // `request.get(...)` 会返回一个 Promise
    return request.get<Result<Question[]>>('/api/questions', {
        // `params`：就是 url 问号后面的查询参数，如 `/api/questions?subject=数学`
        // `?subject=数学` 用 `@RequestParam` 接收
        params: { subject: subject || ''}
    }).then(res => res.data.data)
}

// 2 查详情。路径拼上id，例如 /api/questions/1
export function getQuestionById(id: number) {
    // id直接拼进**路径 path**里，是动态路径变量
    // `/api/questions/1` 这种路径里的 id，后端用 `@PathVariable` 接收
    return request.get<Result<Question>>('/api/questions/' + id)
    .then(res => res.data.data)
}

// 3 新增错题
export function addQuestion(data: QuestionInput) {
    return request.post<Result<string>>('/api/questions', data)
    .then(res => res.data.data)
}

// 4 改掌握状态。后端只认body里的mastered字段
export function updateMastered(id: number, mastered: boolean) {
    return request.put<Result<string>>('/api/questions/' + id + '/mastered', {
        // 请求体
        mastered: mastered
    }).then(res => res.data.data)
}

// 5 删除错题
export function deleteQuestion(id: number) {
    return request.delete<Result<string>>('/api/questions/' + id)
    .then(res => res.data.data)
}