# 二手交易平台系统

基于Java SpringBoot和MySQL 8.0开发的二手交易平台系统。

## 技术栈

- **后端框架**: Spring Boot 2.7.18
- **数据库**: MySQL 8.0
- **ORM框架**: Spring Data JPA
- **工具库**: Lombok, FastJSON

## 项目结构

```
secondhand-trading/
├── src/main/java/com/secondhand/
│   ├── SecondhandTradingApplication.java    # 主启动类
│   ├── common/                               # 公共类
│   │   └── Result.java                       # 统一响应结果
│   ├── config/                               # 配置类
│   │   └── CorsConfig.java                   # 跨域配置
│   ├── controller/                           # 控制器层
│   │   ├── UserController.java
│   │   ├── CategoryController.java
│   │   ├── ProductController.java
│   │   ├── OrderController.java
│   │   └── FavoriteController.java
│   ├── entity/                               # 实体类
│   │   ├── User.java
│   │   ├── Category.java
│   │   ├── Product.java
│   │   ├── Order.java
│   │   └── Favorite.java
│   ├── exception/                            # 异常处理
│   │   ├── BusinessException.java
│   │   └── GlobalExceptionHandler.java
│   ├── repository/                           # 数据访问层
│   │   ├── UserRepository.java
│   │   ├── CategoryRepository.java
│   │   ├── ProductRepository.java
│   │   ├── OrderRepository.java
│   │   └── FavoriteRepository.java
│   └── service/                              # 业务逻辑层
│       ├── UserService.java
│       ├── CategoryService.java
│       ├── ProductService.java
│       ├── OrderService.java
│       ├── FavoriteService.java
│       └── impl/
│           ├── UserServiceImpl.java
│           ├── CategoryServiceImpl.java
│           ├── ProductServiceImpl.java
│           ├── OrderServiceImpl.java
│           └── FavoriteServiceImpl.java
└── src/main/resources/
    ├── application.yml                       # 配置文件
    └── schema.sql                            # 数据库初始化脚本
```

## 数据库设计

### 用户表 (sys_user)
- 用户基本信息管理
- 支持用户名、手机号、邮箱登录

### 商品分类表 (sys_category)
- 商品分类管理
- 支持分类排序和状态管理

### 商品表 (sys_product)
- 商品信息管理
- 支持商品浏览量、点赞量统计
- 支持商品状态管理（在售、已售、已删除）

### 订单表 (sys_order)
- 订单管理
- 支持订单状态流转（待处理、已完成、已取消）

### 收藏表 (sys_favorite)
- 用户收藏管理
- 支持收藏和取消收藏

## API接口文档

### 用户模块

#### 注册
```
POST /api/user/register
Content-Type: application/json

{
  "username": "testuser",
  "password": "123456",
  "nickname": "测试用户",
  "phone": "13800138000",
  "email": "test@example.com"
}
```

#### 登录
```
POST /api/user/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "123456"
}
```

#### 获取用户信息
```
GET /api/user/{id}
```

#### 更新用户信息
```
PUT /api/user/{id}
Content-Type: application/json

{
  "nickname": "新昵称",
  "phone": "13900139000",
  "email": "new@example.com"
}
```

#### 删除用户
```
DELETE /api/user/{id}
```

### 分类模块

#### 创建分类
```
POST /api/category
Content-Type: application/json

{
  "name": "数码电子",
  "description": "手机、电脑等数码产品",
  "icon": "icon-digital",
  "sortOrder": 1
}
```

#### 获取所有分类
```
GET /api/category
```

#### 获取活跃分类
```
GET /api/category/active
```

### 商品模块

#### 发布商品
```
POST /api/product
Content-Type: application/json

{
  "userId": 1,
  "categoryId": 1,
  "title": "iPhone 12 Pro Max",
  "description": "95新，无划痕",
  "price": 5999.00,
  "images": "image1.jpg,image2.jpg",
  "location": "北京市朝阳区"
}
```

#### 获取商品列表
```
GET /api/product?page=0&size=10
```

#### 按分类获取商品
```
GET /api/product/category/{categoryId}?page=0&size=10
```

#### 获取用户商品
```
GET /api/product/user/{userId}?page=0&size=10
```

#### 搜索商品
```
GET /api/product/search?keyword=iPhone&page=0&size=10
```

#### 获取商品详情
```
GET /api/product/{id}
```

#### 点赞商品
```
POST /api/product/{id}/like
```

### 订单模块

#### 创建订单
```
POST /api/order
Content-Type: application/json

{
  "userId": 1,
  "productId": 1,
  "address": "北京市朝阳区xxx",
  "phone": "13800138000",
  "receiver": "张三"
}
```

#### 获取用户订单
```
GET /api/order/user/{userId}?page=0&size=10
```

#### 获取卖家订单
```
GET /api/order/seller/{sellerId}?page=0&size=10
```

#### 取消订单
```
POST /api/order/{id}/cancel
```

#### 完成订单
```
POST /api/order/{id}/complete
```

### 收藏模块

#### 添加收藏
```
POST /api/favorite?userId=1&productId=1
```

#### 取消收藏
```
DELETE /api/favorite?userId=1&productId=1
```

#### 获取用户收藏
```
GET /api/favorite/user/{userId}
```

#### 检查是否收藏
```
GET /api/favorite/check?userId=1&productId=1
```

## 快速开始

### 1. 环境要求
- JDK 11+
- Maven 3.6+
- MySQL 8.0+

### 2. 数据库配置
修改 `application.yml` 中的数据库连接信息：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/secondhand_trading
    username: root
    password: your_password
```

### 3. 初始化数据库
执行 `schema.sql` 脚本创建数据库和表：
```bash
mysql -u root -p < src/main/resources/schema.sql
```

### 4. 启动项目
```bash
mvn clean install
mvn spring-boot:run
```

### 5. 访问接口
项目启动后，访问：http://localhost:8080/api

## 功能特性

- 用户注册登录
- 商品分类管理
- 商品发布、浏览、搜索
- 商品收藏功能
- 订单创建、管理
- 商品浏览量和点赞统计
- 统一异常处理
- 跨域支持

## 注意事项

- 密码在生产环境中应加密存储
- 建议添加JWT或Session进行身份认证
- 建议添加文件上传功能处理商品图片
- 建议添加Redis缓存提升性能
- 建议添加日志记录和监控

## License

MIT License
