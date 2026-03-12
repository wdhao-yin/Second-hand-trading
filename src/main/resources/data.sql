-- 数据填充脚本
-- 用于填入测试数据
-- 数据库密码：111111

USE secondhand_trading;

-- 插入分类数据
INSERT INTO sys_category (name, description, icon, sort_order, status) VALUES
('Digital', 'Mobile phones, computers, tablets, etc.', 'icon-digital', 1, 'ACTIVE'),
('Appliances', 'Refrigerators, washing machines, air conditioners, etc.', 'icon-appliance', 2, 'ACTIVE'),
('Clothing', 'Men\'s clothing, women\'s clothing, shoes, bags, etc.', 'icon-clothing', 3, 'ACTIVE'),
('Books', 'Books, music, movies, etc.', 'icon-book', 4, 'ACTIVE'),
('Sports', 'Sports equipment, outdoor gear, etc.', 'icon-sports', 5, 'ACTIVE'),
('Baby', 'Baby products, toys, etc.', 'icon-baby', 6, 'ACTIVE'),
('Home', 'Furniture, decorations, etc.', 'icon-home', 7, 'ACTIVE'),
('Other', 'Other second-hand goods', 'icon-other', 8, 'ACTIVE');

-- 插入用户数据
INSERT INTO sys_user (username, password, nickname, phone, email, status) VALUES 
('admin', 'admin123', '管理员', '13800138001', 'admin@secondhand.com', 'ACTIVE'),
('user1', 'password1', 'Zhang San', '13800138001', 'user1@example.com', 'ACTIVE'),
('user2', 'password2', 'Li Si', '13800138002', 'user2@example.com', 'ACTIVE'),
('user3', 'password3', 'Wang Wu', '13800138003', 'user3@example.com', 'ACTIVE'),
('user4', 'password4', 'Zhao Liu', '13800138004', 'user4@example.com', 'ACTIVE'),
('user5', 'password5', 'Sun Qi', '13800138005', 'user5@example.com', 'ACTIVE');

-- 插入产品数据
-- 为每个用户创建一些产品
-- User 1 products
INSERT INTO sys_product (user_id, category_id, title, description, price, status, images, view_count, like_count, location) VALUES
(1, 1, 'iPhone 13 Pro', '9成新，无划痕，功能完好', 4999.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=iPhone13', 120, 15, 'Beijing'),
(1, 1, 'MacBook Pro 14', '2022款，16GB内存', 8999.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=MacBook', 80, 10, 'Beijing'),
(1, 2, 'Air Conditioner', '1.5匹，变频，节能', 2999.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=AirConditioner', 50, 5, 'Beijing');

-- User 2 products
INSERT INTO sys_product (user_id, category_id, title, description, price, status, images, view_count, like_count, location) VALUES
(2, 1, 'iPad Pro 12.9', '2021款，128GB', 4299.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=iPad', 90, 12, 'Shanghai'),
(2, 3, 'Nike Air Max', '全新，尺码42', 899.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=NikeShoes', 60, 8, 'Shanghai'),
(2, 5, 'Tennis Racket', 'Wilson品牌，几乎全新', 399.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=TennisRacket', 40, 3, 'Shanghai');

-- User 3 products
INSERT INTO sys_product (user_id, category_id, title, description, price, status, images, view_count, like_count, location) VALUES
(3, 4, 'Python Programming', '全新，未开封', 89.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=PythonBook', 70, 4, 'Shenzhen'),
(3, 7, 'Office Chair', '人体工学设计', 599.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=OfficeChair', 50, 6, 'Shenzhen'),
(3, 2, 'Washing Machine', '全自动，8公斤', 1299.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=WashingMachine', 30, 2, 'Shenzhen');

-- User 4 products
INSERT INTO sys_product (user_id, category_id, title, description, price, status, images, view_count, like_count, location) VALUES
(4, 1, 'Samsung Galaxy S22', '95新，双卡双待', 3999.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=SamsungS22', 100, 14, 'Guangzhou'),
(4, 6, 'Baby Stroller', '轻便折叠，可坐可躺', 899.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=BabyStroller', 40, 5, 'Guangzhou'),
(4, 5, 'Bicycle', '山地车，21速', 1299.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=Bicycle', 60, 7, 'Guangzhou');

-- User 5 products
INSERT INTO sys_product (user_id, category_id, title, description, price, status, images, view_count, like_count, location) VALUES
(5, 1, 'iPhone 12 Pro Max', '95新，无划痕，功能完好，原装配件齐全', 5999.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=iPhone12', 156, 23, 'Chengdu'),
(5, 7, 'Coffee Table', '实木材质，简约风格', 699.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=CoffeeTable', 30, 4, 'Chengdu'),
(5, 3, 'Adidas Jacket', '保暖防风，尺码M', 499.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=AdidasJacket', 50, 6, 'Chengdu');

-- 插入更多产品以确保有足够的产品ID供订单和收藏使用
INSERT INTO sys_product (user_id, category_id, title, description, price, status, images, view_count, like_count, location) VALUES
(1, 1, 'Apple Watch Series 7', 'GPS版，45mm', 1999.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=AppleWatch', 80, 10, 'Beijing'),
(2, 2, 'Refrigerator', '双开门，大容量', 3999.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=Refrigerator', 40, 5, 'Shanghai'),
(3, 4, 'Java Programming', '经典教材，第二版', 99.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=JavaBook', 60, 3, 'Shenzhen'),
(4, 6, 'Baby Car Seat', '0-4岁适用', 1299.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=CarSeat', 30, 4, 'Guangzhou'),
(5, 5, 'Yoga Mat', '加厚防滑，6mm', 89.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=YogaMat', 50, 2, 'Chengdu'),
(1, 3, 'Levi\'s Jeans', '经典款，尺码32', 299.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=Jeans', 70, 6, 'Beijing'),
(2, 7, 'Bookshelf', '多层收纳，白色', 899.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=Bookshelf', 40, 3, 'Shanghai'),
(3, 1, 'AirPods Pro', '二代，带充电盒', 1299.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=AirPods', 90, 12, 'Shenzhen'),
(4, 2, 'Microwave Oven', '20升，多功能', 599.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=Microwave', 30, 2, 'Guangzhou'),
(5, 4, 'Data Science', '入门教材', 129.00, 'ON_SALE', 'https://via.placeholder.com/600x400?text=DataScienceBook', 40, 3, 'Chengdu');

-- 插入测试订单数据
-- 为每个用户创建一些订单
INSERT INTO sys_order (user_id, product_id, seller_id, price, status, address, phone, receiver, order_no) VALUES
-- User 1 orders
(1, 11, 2, 5999.00, 'COMPLETED', 'Jianguo Road 88, Chaoyang District, Beijing', '13800138001', 'Zhang San', 'ORD2026031100001'),
(1, 12, 3, 8999.00, 'PENDING', 'Guomao Center, Chaoyang District, Beijing', '13800138001', 'Zhang San', 'ORD2026031100002'),
(1, 13, 4, 2999.00, 'PENDING', 'Sanlitun, Chaoyang District, Beijing', '13800138001', 'Zhang San', 'ORD2026031100003'),

-- User 2 orders
(2, 14, 1, 1299.00, 'COMPLETED', 'Zhangjiang Road 123, Pudong District, Shanghai', '13800138002', 'Li Si', 'ORD2026031100004'),
(2, 15, 3, 6999.00, 'PENDING', 'Lujiazui, Pudong District, Shanghai', '13800138002', 'Li Si', 'ORD2026031100005'),
(2, 16, 4, 699.00, 'PENDING', 'Century Avenue, Pudong District, Shanghai', '13800138002', 'Li Si', 'ORD2026031100006'),

-- User 3 orders
(3, 17, 1, 399.00, 'COMPLETED', 'Science Park 56, Nanshan District, Shenzhen', '13800138003', 'Wang Wu', 'ORD2026031100007'),
(3, 18, 2, 4999.00, 'PENDING', 'Shekou, Nanshan District, Shenzhen', '13800138003', 'Wang Wu', 'ORD2026031100008'),
(3, 19, 4, 2499.00, 'PENDING', 'OCT, Nanshan District, Shenzhen', '13800138003', 'Wang Wu', 'ORD2026031100009'),

-- User 4 orders
(4, 20, 1, 1999.00, 'COMPLETED', 'Zhongshan Avenue 789, Tianhe District, Guangzhou', '13800138004', 'Zhao Liu', 'ORD2026031100010'),
(4, 21, 2, 3999.00, 'PENDING', 'Zhujiang New Town, Tianhe District, Guangzhou', '13800138004', 'Zhao Liu', 'ORD2026031100011'),
(4, 22, 3, 899.00, 'PENDING', 'Tiyu West Road, Tianhe District, Guangzhou', '13800138004', 'Zhao Liu', 'ORD2026031100012'),

-- User 5 orders
(5, 23, 1, 499.00, 'COMPLETED', 'Renmin Road 456, Wuhou District, Chengdu', '13800138005', 'Sun Qi', 'ORD2026031100013'),
(5, 24, 2, 5999.00, 'PENDING', 'Jinli, Wuhou District, Chengdu', '13800138005', 'Sun Qi', 'ORD2026031100014'),
(5, 25, 3, 1299.00, 'PENDING', 'Kuanzhai Alley, Wuhou District, Chengdu', '13800138005', 'Sun Qi', 'ORD2026031100015');

-- 插入测试收藏数据
-- 为每个用户创建一些收藏
INSERT INTO sys_favorite (user_id, product_id) VALUES
-- User 1 favorites
(1, 11), (1, 12), (1, 13), (1, 14), (1, 15),
(1, 16), (1, 17), (1, 18), (1, 19), (1, 20),

-- User 2 favorites
(2, 11), (2, 13), (2, 15), (2, 17), (2, 19),
(2, 21), (2, 23), (2, 25), (2, 27), (2, 29),

-- User 3 favorites
(3, 12), (3, 14), (3, 16), (3, 18), (3, 20),
(3, 22), (3, 24), (3, 26), (3, 28), (3, 30),

-- User 4 favorites
(4, 11), (4, 14), (4, 17), (4, 20), (4, 23),
(4, 26), (4, 29), (4, 31), (4, 13), (4, 16),

-- User 5 favorites
(5, 12), (5, 15), (5, 18), (5, 21), (5, 24),
(5, 27), (5, 30), (5, 14), (5, 17), (5, 20);

-- 显示插入结果统计
SELECT '分类数据插入完成' AS message;
SELECT COUNT(*) AS category_count FROM sys_category;

SELECT '用户数据插入完成' AS message;
SELECT COUNT(*) AS user_count FROM sys_user;

SELECT '产品数据插入完成' AS message;
SELECT COUNT(*) AS product_count FROM sys_product;

SELECT '订单数据插入完成' AS message;
SELECT COUNT(*) AS order_count FROM sys_order;

SELECT '收藏数据插入完成' AS message;
SELECT COUNT(*) AS favorite_count FROM sys_favorite;

SELECT '所有数据插入完成' AS message;
SELECT 
    (SELECT COUNT(*) FROM sys_user) AS user_count,
    (SELECT COUNT(*) FROM sys_category) AS category_count,
    (SELECT COUNT(*) FROM sys_product) AS product_count,
    (SELECT COUNT(*) FROM sys_order) AS order_count,
    (SELECT COUNT(*) FROM sys_favorite) AS favorite_count;