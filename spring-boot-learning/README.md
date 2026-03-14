# Spring Boot Learning Project

用于练习 Claude Code 功能的 Spring Boot 学习项目。

## 功能特性

- RESTful API (Users, Tasks, Auth)
- Spring Security + JWT 认证
- Spring Data JPA + H2 数据库
- 单元测试 + 集成测试 (80%+ 覆盖率)
- 全局异常处理
- DTO 模式

## 技术栈

- Java 17
- Spring Boot 3.2.0
- Spring Security
- Spring Data JPA
- JWT (jjwt 0.12.3)
- H2 Database
- Lombok
- Maven

## 项目结构

```
src/main/java/com/example/learning/
├── LearningApplication.java      # 启动类
├── controller/                    # REST 控制器
│   ├── AuthController.java
│   ├── UserController.java
│   └── TaskController.java
├── service/                       # 业务逻辑
│   ├── AuthService.java
│   ├── UserService.java
│   └── TaskService.java
├── repository/                    # 数据访问层
│   ├── UserRepository.java
│   └── TaskRepository.java
├── entity/                        # JPA 实体
│   ├── User.java
│   └── Task.java
├── dto/                           # 数据传输对象
│   ├── UserDTO.java
│   ├── TaskDTO.java
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   └── AuthResponse.java
├── security/                      # 安全相关
│   ├── CustomUserDetails.java
│   ├── CustomUserDetailsService.java
│   ├── JwtTokenProvider.java
│   └── JwtAuthenticationFilter.java
├── config/                        # 配置类
│   └── SecurityConfig.java
└── exception/                     # 异常处理
    ├── ResourceNotFoundException.java
    ├── DuplicateResourceException.java
    ├── ErrorResponse.java
    └── GlobalExceptionHandler.java
```

## 快速开始

### 前提条件

- Java 17+
- Maven 3.6+

### 构建项目

```bash
cd spring-boot-learning
mvn clean install
```

### 运行应用

```bash
mvn spring-boot:run
```

应用将在 http://localhost:8080 启动

### 运行测试

```bash
mvn test
```

## API 接口

### 认证接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/auth/register | 注册用户 |
| POST | /api/auth/login | 用户登录 |

### 用户接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/users | 获取所有用户 |
| GET | /api/users/{id} | 获取指定用户 |
| GET | /api/users/me | 获取当前用户 |
| POST | /api/users | 创建用户 |
| PUT | /api/users/{id} | 更新用户 |
| DELETE | /api/users/{id} | 删除用户 |

### 任务接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/tasks | 获取所有任务 |
| GET | /api/tasks/{id} | 获取指定任务 |
| GET | /api/tasks/user/{userId} | 获取用户的任务 |
| POST | /api/tasks | 创建任务 |
| PUT | /api/tasks/{id} | 更新任务 |
| PATCH | /api/tasks/{id}/status | 更新任务状态 |
| DELETE | /api/tasks/{id} | 删除任务 |

## 使用示例

### 1. 注册用户

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john",
    "email": "john@example.com",
    "password": "password123"
  }'
```

### 2. 登录获取 Token

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john",
    "password": "password123"
  }'
```

### 3. 使用 Token 访问受保护接口

```bash
curl -X GET http://localhost:8080/api/users/me \
  -H "Authorization: Bearer <your-token>"
```

### 4. 创建任务

```bash
curl -X POST "http://localhost:8080/api/tasks?userId=1&title=My+Task&description=Description" \
  -H "Authorization: Bearer <your-token>"
```

## H2 控制台

访问 http://localhost:8080/h2-console

- JDBC URL: `jdbc:h2:mem:testdb`
- 用户名：`sa`
- 密码：(空)

## Claude Code 练习场景

这个项目可以用来练习以下 Claude Code 功能：

1. **代码生成** - 创建新的 Controller、Service、Entity
2. **TDD** - 先写测试，再实现功能
3. **代码审查** - 分析代码质量，提出改进建议
4. **重构** - 优化现有代码结构
5. **调试** - 定位和修复 bug
6. **添加功能** - 扩展新的 API 或业务逻辑

## 练习任务

- [ ] 添加任务评论功能
- [ ] 添加分页支持
- [ ] 添加邮箱验证
- [ ] 添加密码重置功能
- [ ] 添加角色管理（ADMIN）
- [ ] 优化异常处理
- [ ] 添加 API 文档（SpringDoc）
