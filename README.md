# Java EE 课程设计 · 班级学生成绩管理系统

## 一、题目信息

- **题目编号**：J.4A
- **题目名称**：班级学生成绩管理：教师录入 / 学生查询 / 平均分 / 及格率
- **学生**：胡思晨（24110741064，24 软工 2 班）
- **课程**：Java EE 及高级开发课程设计

## 二、技术栈

| 层 | 技术 |
|---|---|
| 运行环境 | JDK 11、Tomcat 9.0、MySQL 8.0、Maven 3.9 |
| Web 层 | Servlet（`javax.servlet` 4.0.1）、JSP |
| 持久层 | JDBC + 手写 DAO（`PreparedStatement`，无 SQL 拼接） |
| 分层 | Controller（Servlet）→ Service（业务）→ DAO（数据访问）→ POJO |
| 打包 | war 部署到 Tomcat |

> 技术选型与备选方案比选见 `docs/设计/ADR-技术选型记录.md`。

## 三、目录说明

```
├── README.md                 项目说明、运行步骤（本文件）
├── AI_LOG.md                 AI 协作记录（时间/工具/目的/提示/产出/采纳与修改）
├── db/init.sql               建库、建表、初始化数据脚本
├── docs/
│   ├── 需求/                 需求规格说明书（用例、功能/非功能清单、验收标准、边界取舍）
│   ├── 设计/                 架构说明书、数据库设计说明书、接口清单、ADR
│   └── 测试/                 测试用例集、测试报告、缺陷与回归记录
└── src/main/
    ├── java/com/hsc/cd/
    │   ├── controller/       Servlet 控制器，接请求、调 Service、跳转视图
    │   ├── service/         业务逻辑接口 + impl 实现
    │   ├── dao/              数据访问接口 + JDBC 实现
    │   ├── pojo/             实体类
    │   ├── filter/           登录校验、角色权限拦截器
    │   └── util/             DBUtil、配置加载、密码加密等工具
    └── webapp/
        ├── WEB-INF/web.xml   应用配置与 Servlet 映射
        ├── jsp/              视图页面
        └── css/              样式
```

## 四、数据库初始化

1. 启动 MySQL 8.0，确保可本地连接（默认 root 账号）。
2. 执行 `db/init.sql`，自动创建库 `javaee_cd`、三张表及样例数据：

```bash
mysql -uroot -p < db/init.sql
```

> 数据库连接地址、账号、密码在 `src/main/resources/db.properties`（本地配置，已被 `.gitignore` 排除，不入库）。首次运行需按本机实际情况创建该文件。

## 五、本地运行步骤

1. 确认 JDK 11、Maven、Tomcat 9、MySQL 8 已安装。
2. 按上一步初始化数据库。
3. 在项目根目录打包：

```bash
mvn clean package
```

4. 将 `target/javaee-cd.war` 部署到 Tomcat 9 的 `webapps` 目录，启动 Tomcat。
5. 浏览器访问：

```
http://localhost:8080/javaee-cd/
```

## 六、默认登录账号（样例数据）

| 角色 | 用户名 | 初始密码 | 说明 |
|---|---|---|---|
| 教师 | teacher | 123456 | 学生档案、成绩录入与维护、统计看板 |
| 学生 | student | 123456 | 查看本人成绩与个人统计 |

> 密码在数据库中以 SHA-256 + 随机盐的哈希形式存储，不保存明文；登录时校验哈希。

## 七、AI 工具使用声明

本项目在开发过程中使用 AI 编程助手辅助完成：代码补全、语法与 API 查询、报错解释、测试骨架生成（L1，自由使用），以及架构方案比选、需求拆解、库表与接口设计草案、核心业务规则与重构方案（L2，已在 `AI_LOG.md` 逐条记录）。所有代码、设计与文档均由本人理解、核对并修改后采纳；答辩时可就任意代码片段说明入参、出参与调用链。未使用 AI 直接生成整包无法解释的项目，未伪造运行结果或测试数据。
