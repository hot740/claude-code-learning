# Spring Boot 学习项目 - 快速开始指南

## 已创建的内容

项目已完成创建，位于：`spring-boot-learning/`

### 包含的模块

1. **实体层 (Entity)**
   - `User` - 用户实体，包含角色管理
   - `Task` - 任务实体，与用户关联

2. **Repository 层**
   - `UserRepository` - 用户数据访问
   - `TaskRepository` - 任务数据访问

3. **Service 层**
   - `AuthService` - 认证服务（注册/登录）
   - `UserService` - 用户 CRUD 服务
   - `TaskService` - 任务 CRUD 服务

4. **Controller 层**
   - `AuthController` - 认证接口
   - `UserController` - 用户管理接口
   - `TaskController` - 任务管理接口

5. **安全配置**
   - `SecurityConfig` - Spring Security 配置
   - `JwtTokenProvider` - JWT 令牌生成/验证
   - `JwtAuthenticationFilter` - JWT 认证过滤器

6. **异常处理**
   - `GlobalExceptionHandler` - 全局异常处理
   - 自定义异常：`ResourceNotFoundException`, `DuplicateResourceException`

7. **测试**
   - `UserServiceTest` - 用户服务单元测试
   - `TaskServiceTest` - 任务服务单元测试
   - `AuthControllerIntegrationTest` - 认证集成测试
   - `UserControllerIntegrationTest` - 用户接口集成测试

## 运行步骤

### 1. 安装 Maven（如果未安装）

**Ubuntu/Debian:**
```bash
sudo apt update
sudo apt install maven
```

**macOS:**
```bash
brew install maven
```

**Windows:**
下载并安装：https://maven.apache.org/download.cgi

### 2. 编译项目

```bash
cd spring-boot-learning
mvn clean compile
```

### 3. 运行测试

```bash
mvn test
```

### 4. 运行应用

```bash
mvn spring-boot:run
```

### 5. 测试 API

**注册用户:**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"test","email":"test@example.com","password":"123456"}'
```

**登录:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"123456"}'
```

## 使用 Claude Code 练习

### 场景 1: 添加新功能
```
/claude 添加一个任务评论功能，用户可以给任务添加评论
```

### 场景 2: TDD 练习
```
/claude 使用 TDD 流程添加用户头像上传功能
```

### 场景 3: 代码审查
```
/claude 审查这个项目的代码质量，提出改进建议
```

### 场景 4: 重构练习
```
/claude 重构 Service 层，提取公共逻辑到基类
```

### 场景 5: 调试练习
```
# 故意在代码中制造一个 bug，然后让 Claude 帮忙调试
```

## 下一步

1. 运行 `mvn test` 验证所有测试通过
2. 运行 `mvn spring-boot:run` 启动应用
3. 使用 curl 或 Postman 测试 API
4. 选择一个练习场景开始使用 Claude Code
