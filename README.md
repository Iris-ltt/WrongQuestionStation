# 错题学习站

把散落的错题收拢起来，按学科查、按知识点筛，标记是否已经掌握，再用图表看薄弱环节。前端Vue3，后端SpringBoot，数据库H2，前后端分离。

## 技术栈

前端：Vue3、Vite、TypeScript、VueRouter、Pinia、Axios、ECharts
后端：SpringBoot、JdbcTemplate、H2
本机环境：Node.js22.23.4、npm10.9.9、JDK25、Maven3.10.2

## 目录结构

    WrongBookStation/
    ├── backend/
    │   ├── src/main/java/com/example/wrongbook/
    │   │   ├── controller/    接收请求
    │   │   ├── service/       业务判断
    │   │   ├── mapper/        查数据库
    │   │   ├── entity/        数据表对应的类
    │   │   ├── config/        缓存响应头配置
    │   │   └── Result.java    统一返回格式
    │   ├── src/main/resources/
    │   │   ├── schema.sql     建表
    │   │   ├── init.sql       测试数据
    │   │   └── application.properties
    │   └── data/              H2数据库文件
    ├── frontend/
    │   ├── public/
    │   │   ├── images/        错题原图
    │   │   └── _headers       CDN缓存规则
    │   └── src/
    │       ├── api/           五个接口的封装
    │       ├── types/         TypeScript类型
    │       ├── router/        三个页面的路由，动态引入
    │       ├── views/         列表页、详情页、统计页
    │       ├── components/    状态面板、表格、分页器
    │       ├── stores/        Pinia仓库
    │       └── main.ts        入口
    ├── docs/
    │   └── performance/       Lighthouse数据与截图
    └── README.md

## 本地启动

后端，进入backend目录执行：

    mvn spring-boot:run

也可以用IntelliJ打开backend，直接运行BackendApplication。启动后访问 http://localhost:8080/api/questions 能看到JSON就正常。

前端，进入frontend目录执行：

    npm install
    npm run dev

浏览器打开 http://localhost:5173 。

后端必须先启动，否则前端请求会报连接失败。

构建生产版本并本地预览：

    npm run build
    npm run preview

预览地址是 http://localhost:4173 ，Lighthouse测试用的就是它。

## 接口列表

五个接口，统一前缀 `/api/questions`。

| 方法 | 路径 | 作用 | 参数 |
| --- | --- | --- | --- |
| GET | /api/questions | 查列表，可按学科筛选 | subject可选，传空表示全部 |
| GET | /api/questions/{id} | 查单条错题 | 路径里的id |
| POST | /api/questions | 新增错题 | JSON请求体 |
| PUT | /api/questions/{id}/mastered | 改掌握状态 | JSON请求体 {"mastered":true} |
| DELETE | /api/questions/{id} | 删除错题 | 路径里的id |

统一返回格式：

    {
      "code": 200,
      "message": "success",
      "data": {}
    }

失败时code是400或500，message写原因。字段用驼峰命名，例如myAnswer、correctAnswer、knowledgePoint。列表接口目前只支持subject筛选，没有关键词和分页参数，前端在本地数组上做搜索和翻页。

## 数据库

H2文件模式，数据在 backend/data/wrongbook_db.mv.db，重启不丢。

浏览器访问 http://localhost:8080/h2-console 可以打开控制台。JDBC URL填 jdbc:h2:file:./data/wrongbook_db，用户名sa，密码留空。

表只有一张question。启动时自动执行schema.sql建表、init.sql插入5条测试数据，覆盖数学、英语、物理。init.sql里有判断，表非空时不会重复插入。

## 性能优化

### 做了什么

路由懒加载。router/index.ts里三个页面由静态import改成动态import，打包后拆成四个文件，进哪个路由才下载哪一块。ECharts在统计页里引入，跟着统计页单独分包，首页不加载。

图片懒加载。列表页的错题原图用原生loading="lazy"属性，视口外的图片请求推迟到快滚到时才发。

CDN与强缓存。前端产物部署在Netlify，全球节点分发。frontend/public/_headers给带hash的JS和图片配了 `public, max-age=31536000, immutable`，浏览器一年内直接用本地缓存，不再回服务器校验。后端CacheConfig.java给静态资源配了同样的强缓存响应头，不过这个项目后端没有static目录，这个文件是配置示例。

响应式布局。App.vue里用媒体查询写了两套样式，768px以下压缩留白和字号，表格允许横向滚动，375px手机和1440px桌面各有一张截图。

### Lighthouse数据

本机Edge159、无痕窗口、Mobile模拟、localhost4173生产预览。完整记录在 docs/performance/lighthouse数据.md。

| 指标 | 优化前 | 优化后 | 变化 |
| --- | --- | --- | --- |
| FCP首次内容绘制 | 0.8秒 | 0.8秒 | 持平 |
| LCP最大内容绘制 | 0.8秒 | 2.4秒 | 变差 |
| TBT总阻塞时间 | 120毫秒 | 10毫秒 | 大幅改善 |
| CLS累计布局偏移 | 0 | 0.075 | 略有增加 |
| Performance分数 | 99 | 97 | 略降 |

构建产物：单个index.js由1284.74KB拆成主包101KB，另有QuestionList、QuestionDetail、Statistics三块，Statistics块1119KB含ECharts，只在进统计页时下载。

### 怎么看这组数字

TBT从120毫秒降到10毫秒是真实收益。代码分割把首页用不到的脚本拆走，主线程解析执行的量少了，阻塞时间跟着降下来。

LCP从0.8秒涨到2.4秒是新增4张错题图带来的，最大内容元素从文字变成图片。这一项如实保留，不算优化成果。代码分割降的是脚本阻塞，和图片加载是两回事。

CLS从0变成0.075，仍低于0.1的良好线。图片设了固定高度，加载时没有明显跳动。Performance分数从99到97受LCP影响，仍在优秀区间。

### 证据文件

    docs/performance/
    ├── lighthouse数据.md
    ├── 优化前-lighthouse.png
    ├── 优化后-lighthouse.png
    ├── 响应式-桌面1440.png
    └── 响应式-手机375.png

## 线上地址

源码仓库：https://github.com/Iris-ltt/WrongQuestionStation

前端已部署：https://regal-bonbon-a5dd96.netlify.app

后端通过Cloudflare Tunnel把本机8080端口暴露成公网HTTPS地址，前端request.ts里的baseURL指向该隧道地址，线上页面可正常增删改查。

演示时需保持本机后端和隧道进程运行。隧道地址为临时分配，重启进程后会变化，届时更新baseURL并重新构建部署前端即可。
