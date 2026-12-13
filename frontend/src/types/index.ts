// TS 的**类型定义文件**，给前后端约定好的数据格式

// 和后端Question.java一一对应，字段名必须完全一致，否则TS会报错
// `export interface`：导出 TS 接口，相当于自定义数据类型
export interface Question {
    id: number,
    subject: string,
    question: string,
    myAnswer: string,
    correctAnswer: string,
    knowledgePoint: string,
    mastered: boolean,
    createdAt: string
}

// 新增错题时不需要传id和createdAt，后端会自己生成
export interface QuestionInput {
    subject: string,
    question: string, // 【修改】原来末尾没逗号→补上逗号，原因：和其他字段写法统一
    myAnswer: string,
    correctAnswer: string,
    knowledgePoint: string,
    mastered: boolean
}

// 和后端Result.java对应，data里装什么由T决定
export interface Result<T> {
    code: number,
    message: string,
    data: T
}