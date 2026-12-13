// axios 的二次封装文件，专门错题后端用,单独创建一个 axios 实例，
// 统一配置基础地址、超时，统一处理后端返回的 `Result` 包装，不用每个页面重复写判断 `code` 的逻辑

// 导入 axios 库，用来发网络请求
import axios from 'axios'

// 创建一个专用请求对象，后面五个接口都走它
const request = axios.create({
//SpringBoot默认跑在8080,浏览器地址栏直接访问http://localhost:8080/api/questions能看到JSON就说明后端在跑
    // 基础地址。之后写接口时，写 `/api/questions` 就会自动拼成 `http://localhost:8080/api/questions`
    // 【修改】http://localhost:8080→Cloudflare隧道公网地址，原因：线上前端的localhost指向用户自己的电脑，必须改成后端公网地址
    baseURL: 'https://jpg-kelkoo-taxes-sentences.trycloudflare.com',
    // 5秒还没回来就报错，不许页面一直转圈
    timeout: 5000
})

// 响应拦截器：**后端返回数据之后、到达你页面代码之前，先跑这里**
// 后端每次返回 {code, message, data},code不是200就统一抛错，code是200就原样放行，页面里只管取data
request.interceptors.response.use(
    (response) => {
        // `response.data` 就是后端返回的 `{code,message,data}`
        const res = response.data
        // 空值，或者业务码不是 200（业务失败），抛出异常，页面 `try catch` 可以捕获。
        if(res && res.code !== 200) {
            return Promise.reject(new Error(res.message || '请求失败'))
        }
        // 成功，把完整响应继续传给调用的地方
        return response
    },
    // HTTP 层面错误：404、500、超时、无网络，进入这个 error 回调，继续向外抛出错误
    (error) => {
        return Promise.reject(error)
    }
)

export default request