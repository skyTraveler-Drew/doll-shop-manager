# AGENTS.md 仓库AI约束文档
> 本文件是项目唯一真相源，所有AI生成代码必须遵守。
> IDEA+豆包 / GitHub Copilot / Cursor 均以此文件为准。
> 项目环境：Windows IDEA + WSL2，JDK17，SpringBoot3.x，Maven，Docker‑Compose提供MySQL/Redis

## 1 项目基础信息
项目名称：doll‑shop‑manager
项目定位：玩偶电商后台单体项目；M1第一期只实现基础CRUD、商品、订单、库存核心流程；Kafka属于二期功能，M1不开发。
技术栈清单：
- JDK 17
- Spring Boot 3.5.13
- MyBatis‑Plus 3.5.18
- MySQL8.0，Flyway 10.x 做数据库迁移
- Redis（无密码本地开发）
- SpringDoc‑OpenAPI(Swagger)接口文档
- Lombok

运行profile：
- local：本地开发，application‑local.yml 不提交git，存放本地兜底配置
- 公共配置 application.yml 禁止写明文密码兜底

> 注意：Kafka依赖配置已存在，但属于二期内容；M1阶段不新增kafka业务代码，不新建kafka相关包。

## 2 包结构约定（com.dollshop.dollshopmanager）
> 历史说明：曾经存在空 domain 包，早期MyBatis‑Plus、Kafka配置均填写domain路径；本项目**不使用DDD领域驱动设计，直接删除domain空包，彻底废弃domain**。
> PO数据库实体统一放在 entity。
> 包根名 `com.dollshop.dollshopmanager` 维持现状，不做重构改名。

com.dollshop.dollshopmanager
├── common                 // 【新增】通用返回、常量
├── controller              // HTTP 接口层，接收 http 请求
├── service                 //service 接口定义
│   └── impl                //service 业务实现类
├── mapper                  // MyBatis‑Plus Mapper 接口
├── entity                  // 数据库映射 PO 实体，和数据表一一对应
├── dto
│   ├── request             // Controller 入参 DTO
│   └── response            // Controller 输出 VO
├── enums                   // 枚举类存放位置：订单状态 OrderStatus 等状态枚举放此处；禁止在 entity 内写零散字符串常量代表状态
├── config                  // @Configuration 配置类、Bean 定义
├── util                    // 通用工具类
└── exception               // 自定义业务异常、全局异常处理器


### 包的职责严格区分
1. **entity：数据库PO(Persistent Object)**
   和数据库表一一映射，MyBatis‑Plus `@TableName` 写在此处；只包含数据库字段、简单字段注解；**不写复杂业务逻辑；状态字段使用枚举映射，不要硬编码字符串常量**。
> MyBatis‑Plus配置提示：`mybatis‑plus.type‑aliases‑package` 配置指向本包路径。

2. **dto.request**：前端传入的入参对象（controller接收）
3. **dto.response**：返回给前端的响应视图VO
> 禁止直接把entity实体直接返回给前端，需要转换成response下VO。

4. **enums**：全部业务枚举，例如订单五态 `OrderStatus`；状态不使用零散字符串常量，统一定义枚举。

## 3 数据库强制规范
1. **禁止创建物理外键**，全部使用逻辑外键id关联
2. 表命名：小写蛇形 `snake_case`；主键统一 `id BIGINT` 自增
3. 每张表必须包含：`create_time datetime`、`update_time datetime`；实体使用@TableField自动填充
4. 用户模型区分两套：
    - user：前台C端普通用户
    - sys_user：后台管理系统管理员；role角色只属于sys_user，两套账号登录隔离，不混用
5. 库存模型：
    - total_stock 总库存
    - locked_stock 预锁定库存
    - sold_stock 已售出库存
    - stock_lock表用于下单预扣库存、支付确认扣减、超时释放锁定库存
6. TEXT、LONGTEXT 字段不要设置DEFAULT默认值；时间字段禁止使用字符串存储。
7. 订单状态字段存储数据库使用字符串/varchar，Java代码映射enums包下OrderStatus枚举。

## 4 Flyway迁移脚本【红线，严禁违反】
存放路径：`resources/db/migration`
文件名格式：`V{版本}__{描述}.sql`，**双下划线分隔**
1. 脚本尚未git提交：可以直接修改脚本，本地配合drop数据库重建调试
2. 脚本一旦git提交：**禁止修改该文件任何内容**；表变更新建更高版本Vx脚本
3. 迁移脚本允许 CREATE TABLE / ALTER TABLE；禁止 DROP TABLE；禁止删库语句
4. DDL建表脚本、初始化DML插入脚本尽量拆分为不同版本文件
5. 不要写会话设置语句 `SET FOREIGN_KEY_CHECKS=0`、SET NAMES等。

## 5 命名规范
1. 数据库表、字段：小写蛇形 snake_case
2. Java类：大驼峰 `Product、ProductVO、ProductDTO、OrderStatus`；枚举类大驼峰，枚举常量全部大写下划线 `PENDING_PAYMENT`
3. 方法：小驼峰 `getProductById、lockStock`
4. Mapper后缀：XXXMapper
5. REST接口路径：全部小写，横线分隔 `/products` `/stock‑locks`；REST语义：GET查询，POST新增，PUT更新，DELETE删除
6. yml配置key使用短横线，不要驼峰。

## 6 AI禁止生成清单（红线）
❌ 禁止生成domain包，不使用domain存放任何类
❌ M1阶段禁止新增Kafka相关业务代码、kafka消息DTO包；kafka属于二期迭代内容
❌ 禁止把状态常量散落在entity类内部；状态枚举统一放到enums包
❌ 禁止生成物理外键约束
❌ 禁止修改已经git提交的Flyway迁移脚本
❌ 禁止混用user与sys_user两套账号权限逻辑
❌ 公共配置文件禁止硬编码明文密码；local配置可以带兜底默认，但必须加入gitignore不提交仓库
❌ 禁止把 entity 实体直接作为Controller返回值，必须输出response下VO
❌ 禁止依赖 `spring.jpa.hibernate.ddl‑auto=update` 用于线上环境，该配置仅本地临时调试
❌ 迁移脚本禁止写业务数据修改DML（基础初始化数据除外）

## 7 接口与异常规范
1. 统一返回包装对象 Result<T>；统一业务错误码、提示信息
2. 分页参数统一使用 pageNum / pageSize
3. 业务抛出自定义异常，不要直接抛出原生异常；配置全局异常处理器捕获
4. Controller只做参数接收、参数校验、调用service，业务逻辑下沉至service层。
5. Mapper层只做数据库操作，不写业务逻辑。

> 注意：Kafka依赖配置已存在，但属于二期内容；M1阶段不新增kafka业务代码。
> 【二期待办】启用Kafka时，需要修改配置 spring.kafka.properties.spring.json.trusted.packages，更新为消息对象对应的包路径。