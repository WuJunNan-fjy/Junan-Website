# Junan 后端

基于 [ruoyi-vue-pro（芋道）](https://github.com/YunaiV/ruoyi-vue-pro) 开源版裁剪改造的后端服务，
包名 `com.junan.boot`，JDK 17 + Spring Boot 3.5.9。

完整的项目说明（目录结构、启动步骤、环境变量）见仓库根目录的 [README](../README.md)。

## 模块

| 模块 | 说明 | 状态 |
|------|------|------|
| `junan-dependencies` | Maven 依赖版本管理 | 启用 |
| `junan-framework` | 框架拓展，13 个 starter（web / security / mybatis / redis / job / excel / websocket / monitor / mq / protection / tenant / data-permission / ip） | 启用 |
| `junan-server` | 启动主项目，端口 48080 | 启用 |
| `junan-module-system` | 系统功能：用户、角色、菜单、部门、岗位、租户、字典、通知、日志、地区 | 启用 |
| `junan-module-infra` | 基础设施：代码生成、文件、定时任务、API 日志、数据源、配置、Redis 监控 | 启用 |
| `junan-module` | 自建业务：article / message / cv / bookmark / music / portal / statistics / feed | 启用 |

已裁剪（根 `pom.xml` 中保留注释，需要时可恢复）：
`junan-module-bpm`、`junan-module-pay`、`junan-module-mall`、`junan-module-crm`、
`junan-module-erp`、`junan-module-ai`、`junan-module-mp`、`junan-module-report`、`junan-module-member`。

## 启动

```bash
mvn clean package -DskipTests
java -jar junan-server/target/junan-server.jar --spring.profiles.active=dev
```

- 启动类：`com.junan.boot.server.ServerApplication`
- 接口文档：http://localhost:48080/doc.html
- 管理端接口前缀 `/admin-api`，访客端接口前缀 `/app-api`

`application-dev.yaml` 中的口令一律使用 `${XXX}` 占位符，通过环境变量或 IDE 的
Environment variables 注入；本地想保留明文请用 `application-local.yaml`（已加入 .gitignore，不入库）。

## 数据库

脚本位于 `sql/mysql/`：

| 文件 | 内容 |
|------|------|
| `junan.sql` | 框架表：系统功能 + 基础设施 |
| `quartz.sql` | 定时任务表（可选） |
| `junan-biz-article.sql` | 文章、分类、标签、评论 |
| `junan-biz-message.sql` | 留言 |
| `junan-biz-cv.sql` | 简历：个人信息、经历、项目、技能、社交账号 |
| `junan-biz-bookmark.sql` | 书签与分类 |
| `junan-biz-statistics.sql` | 访问日志 |
| `junan-biz-misc.sql` | 音乐、友链、RSS 订阅、站点配置 |

`sql/` 下另有 oracle、postgresql、sqlserver、dm、db2 等方言脚本，为上游遗留，当前只用 MySQL。

## 代码生成

`junan-module-infra` 的代码生成在 `CodegenEngine` 中产出前端文件路径 `junan-ui-xxx-vue3/src/...`，
这是上游的目录名约定。生成后需手工把 `src/` 下的内容拷到 `web-admin/src/` 对应位置
（`api/`、`views/`），与 `src/views/junan/` 下的既有业务页面保持一致。

## 部署

`script/` 提供 docker、jenkins、shell 三套脚本。注意 `script/docker/docker-compose.yml`
中的 admin 前端构建上下文 `./junan-ui-admin` 已失效（该目录不存在），如要用 docker 编排前端，
需把上下文改到 `web-admin` 并补 Dockerfile。

## 开源协议

MIT。本模块衍生自 ruoyi-vue-pro，保留上游版权声明，详见仓库根目录 [LICENSE](../LICENSE)。
