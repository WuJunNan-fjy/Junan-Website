# Junan-Website

个人站点全栈工程：访客站（首页 / 博客 / 简历 / 书签）+ 管理后台 + 后端服务。
后端基于 [ruoyi-vue-pro（芋道）](https://github.com/YunaiV/ruoyi-vue-pro) 开源版裁剪改造，业务模块为自建。

## 目录结构

```
Junan-Website/
├── backend/               后端（Maven 多模块，com.junan.boot）
│   ├── junan-dependencies/   依赖版本管理
│   ├── junan-framework/      框架拓展（13 个 starter）
│   ├── junan-server/         启动主项目（:48080）
│   ├── junan-module-system/  系统功能（用户/角色/菜单/租户/字典...）
│   ├── junan-module-infra/   基础设施（代码生成/文件/任务/API 日志...）
│   ├── junan-module/         自建业务模块（见下）
│   ├── sql/                  数据库脚本
│   └── script/               docker / jenkins / shell 部署脚本
├── web-admin/             管理后台前端（Vue 3 + Vite 5 + TypeScript）
└── web-front/             访客站前端（Vue 3 + Vite 7，端口 8080）
```

## 自建业务模块（junan-module）

| 子域 | 说明 | 对外接口前缀 |
|------|------|--------------|
| article | 文章、分类、标签、评论、归档 | /app-api/article |
| message | 留言板与邮件通知 | /app-api/message |
| cv | 简历（个人信息/经历/项目/技能/社交账号） | /app-api/cv |
| bookmark | 书签与书签分类 | /app-api/bookmark |
| music | 音乐 | /app-api/music |
| portal | 站点配置、友链、RSS 订阅 | /app-api/portal |
| statistics | 访问日志与报表统计 | /app-api/statistics |
| feed | 站点订阅源（RSS/sitemap） | /app-api/feed |

每个子域均提供 admin（管理端，需登录）与 app（访客端，公开）两套 Controller。

## 技术栈

**后端**：JDK 17 · Spring Boot 3.5.9 · MyBatis Plus 3.5.15 · Druid 1.2.27 ·
Dynamic Datasource 4.5.0 · Redis + Redisson 3.52.0 · Spring Security · Knife4j 4.5.0

**管理后台**：Vue 3.5 · Vite 5 · TypeScript 5.3 · Element Plus 2.11 · Pinia · UnoCSS

**访客站**：Vue 3.5 · Vite 7 · Element Plus 2.11 · Pinia · md-editor-v3

## 快速开始

### 1. 后端

环境：JDK 17、Maven 3.8+、MySQL 5.7/8.0、Redis。

```bash
# 1) 建库并导入脚本（顺序：框架表 -> 业务表）
mysql -uroot -p < backend/sql/mysql/junan.sql          # 框架表（系统 + 基础设施）
mysql -uroot -p < backend/sql/mysql/quartz.sql         # 定时任务表（可选）
mysql -uroot -p < backend/sql/mysql/junan-biz-article.sql
mysql -uroot -p < backend/sql/mysql/junan-biz-message.sql
mysql -uroot -p < backend/sql/mysql/junan-biz-cv.sql
mysql -uroot -p < backend/sql/mysql/junan-biz-bookmark.sql
mysql -uroot -p < backend/sql/mysql/junan-biz-statistics.sql
mysql -uroot -p < backend/sql/mysql/junan-biz-misc.sql

# 2) 配置环境变量（见下一节），然后启动
cd backend
mvn clean package -DskipTests
java -jar junan-server/target/junan-server.jar --spring.profiles.active=dev
```

启动类：`com.junan.boot.server.ServerApplication`，服务端口 48080。
接口文档：http://localhost:48080/doc.html

### 2. 管理后台

```bash
cd web-admin
pnpm install
pnpm dev            # 走 env.local 模式
```

### 3. 访客站

```bash
cd web-front
npm install
npm run dev         # 端口 8080，/app-api 已代理到 48080
```

## 环境变量

`application-dev.yaml` 中的口令均为占位符，启动前需通过环境变量或 IDE 配置注入；
本地调试也可改用 `application-local.yaml`（该文件保留明文配置且已加入 .gitignore，不会入库）。

| 变量 | 用途 |
|------|------|
| DB_MASTER_PASSWORD | 主库口令 |
| DB_SLAVE_PASSWORD | 从库口令 |
| REDIS_PASSWORD | Redis 口令（未开启认证可留空） |
| RABBITMQ_PASSWORD | RabbitMQ 口令 |
| SBA_ADMIN_PASSWORD | Spring Boot Admin 客户端口令 |
| WX_MP_SECRET | 微信公众号 secret |
| JUSTAUTH_WECHAT_MINI_PROGRAM_SECRET | 微信小程序 secret |
| JUSTAUTH_DINGTALK_SECRET | 钉钉登录 secret |
| JUSTAUTH_ALIPAY_SECRET | 支付宝登录 secret |

未接入对应功能时，相关变量可以不设置。

## 与上游的差异

- 包路径 / 模块名由 `cn.iocoder.yudao` 迁移为 `com.junan.boot`
- 已裁剪模块：bpm、pay、mall、crm、erp、ai、mp、report、member（根 pom 中保留注释可随时恢复）
- 新增自建业务模块 `junan-module` 与访客站前端

## 开源协议

MIT。本项目衍生自 ruoyi-vue-pro，依据 MIT 要求保留上游版权声明，详见 [LICENSE](./LICENSE)。
