$env:MYSQL_PWD = '111111'
mysql -u root -p$env:MYSQL_PWD secondhand_trading -e "INSERT INTO sys_user (username, password, nickname, phone, email, status) VALUES ('admin', 'admin123', '管理员', '13800138001', 'admin@secondhand.com', 'ACTIVE');"
