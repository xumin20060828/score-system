# 大学成绩管理系统（Java Web 课程设计）

基于 **Spring Boot 4 + Vue 3 + MySQL 8.4** 的前后端分离成绩管理系统，支持管理员、教师、学生三类角色。

## 一、技术栈

| 端 | 技术 |
|---|---|
| 后端 | Spring Boot 4.0、Spring MVC、MyBatis、JDK 17、Maven 3.9 |
| 前端 | Vue 3、Vue Router、Axios、Vite 6、Node.js 22 |
| 数据库 | MySQL 8.4 |
| 部署 | Docker、Docker Compose、Nginx |

## 二、目录结构

```
score-system/
├── backend/    Spring Boot 后端（8080）
├── frontend/   Vue3 前端（5173 / 容器 80）
└── docker-compose.yml  一键编排 MySQL + 后端 + 前端
```

## 三、演示账号（默认密码均为 123456）

| 角色 | 账号 | 密码 |
|---|---|---|
| 管理员 | admin | 123456 |
| 教师 | t01 | 123456 |
| 学生 | s2401 | 123456 |

## 四、本地运行（分步）

### 1. 初始化数据库
在 MySQL 中依次执行：
- `backend/src/main/resources/db/schema.sql`（建库建表）
- `backend/src/main/resources/db/data.sql`（测试数据）

### 2. 启动后端
```bash
cd backend
mvn spring-boot:run
```
后端接口地址：http://localhost:8080/api

### 3. 启动前端
```bash
cd frontend
npm install
npm run dev
```
前端地址：http://localhost:5173

## 五、Docker 一键部署

### 1. 前置条件
- 已安装 Docker Desktop（Windows 需启用 WSL2），并确认右下角鲸鱼图标为运行状态。
- 在项目根目录（含 `docker-compose.yml`）打开终端。

### 2. 构建并启动三个容器

```bash
docker compose up -d --build
```

- `mysql`：MySQL 8.4，首次启动自动执行 `schema.sql` 建库建表、`data.sql` 导入测试数据。
- `backend`：Spring Boot 后端，8080 端口，等待 MySQL 健康检查通过后启动。
- `frontend`：Nginx 托管前端静态资源，并将 `/api/` 反向代理到后端，80 端口。

### 3. 查看容器状态

```bash
docker compose ps
```

三个容器均为 running（mysql 显示 healthy）后，浏览器访问 **http://localhost**（80 端口），使用上方演示账号登录即可。

### 4. 停止与清理

```bash
docker compose down
```

### 5. 常见问题
- 首次构建较慢：需要拉取基础镜像并下载 Maven / npm 依赖，请保持网络通畅。
- 查看后端日志：`docker compose logs -f backend`；查看数据库日志：`docker compose logs -f mysql`。
- 80、8080、3306 端口被占用时，先关闭占用程序，或在 `docker-compose.yml` 中修改端口映射。

## 六、主要功能

- **管理员**：用户/专业/班级/课程管理，成绩查询与录入
- **教师**：查看本人授课课程，录入/修改/删除所授课程成绩，课程成绩统计
- **学生**：查询本人成绩、学分加权平均分与排名

## 七、提交物清单

- 后端源码 `backend/`（不含 target 目录）
- 前端源码 `frontend/`（不含 node_modules、dist 目录）
- 数据库脚本 `backend/src/main/resources/db/`
- 设计报告 `大学成绩管理系统_课程设计报告.docx`（系统运行截图见附录3，已内嵌）
- AI 使用说明 `AI使用说明.md`
