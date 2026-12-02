# 企业资产管理系统

企业资产全生命周期管理系统，围绕采购、入库、领用、维修、报废等环节管理固定资产台账。

> 团队协作项目，本人负责后端开发：采购流程、资产台账、审核与权限。

## 技术栈

| 层 | 技术 |
| --- | --- |
| 后端 | Java 8、Spring Boot 2.5、MyBatis、Druid、MySQL |
| 权限 | 角色菜单权限、数据权限、操作日志 |

## 目录结构

```
.
└── backend/
    ├── ruoyi-admin/         # 启动模块与配置
    ├── ruoyi-common/        # 公共工具
    ├── ruoyi-framework/     # 安全、拦截器、数据权限
    ├── ruoyi-system/        # 系统管理
    ├── ruoyi-asset/         # ★ 资产与采购业务模块
    ├── ruoyi-quartz/        # 定时任务
    ├── ruoyi-generator/     # 代码生成
    └── sql/                 # 数据库脚本
```

## 主要功能

- 基础数据：资产分类、计量单位、供应商、仓库、使用人
- 采购管理：采购申请、多级审核、入库并生成资产明细
- 资产台账：资产明细、仓库关联、领用归还
- 维修与报废：维修登记、报废申请与审核
- 系统能力：统一审核状态机、操作日志、角色与数据权限

## 快速开始

```bash
cd backend
mvn -DskipTests clean package
java -jar ruoyi-admin/target/ruoyi-admin.jar --server.port=8080
```

数据库脚本位于 `backend/sql`，导入后即可使用。

## 环境变量

见 `.env.example`：

| 变量 | 说明 |
| --- | --- |
| `MYSQL_HOST` / `MYSQL_PASSWORD` | 数据库地址与密码 |
| `JWT_SECRET` | 令牌签名密钥 |
| `DRUID_PASSWORD` | Druid 监控台登录密码 |
