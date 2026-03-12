<template>
  <div id="app">
    <el-container>
      <el-header height="60px" class="header">
        <div class="logo">二手交易平台</div>
        <el-menu :default-active="activeIndex" class="el-menu-demo" mode="horizontal" @select="handleSelect">
          <el-menu-item index="/">首页</el-menu-item>
          <el-menu-item index="/products">商品列表</el-menu-item>
          <el-menu-item index="/orders">我的订单</el-menu-item>
          <el-menu-item index="/favorites">我的收藏</el-menu-item>
          <el-menu-item index="/about">关于我们</el-menu-item>
          <el-menu-item index="/login" v-if="!isLoggedIn">登录/注册</el-menu-item>
          <el-menu-item v-else>
            <el-dropdown>
              <span class="el-dropdown-link">
                {{ username }} <i class="el-icon-arrow-down"></i>
              </span>
              <el-dropdown-menu slot="dropdown">
                <el-dropdown-item>个人中心</el-dropdown-item>
                <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </el-dropdown>
          </el-menu-item>
        </el-menu>
      </el-header>
      <el-main>
        <router-view />
      </el-main>
      <el-footer height="60px" class="footer">
        <p>© 2026 二手交易平台 版权所有</p>
      </el-footer>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'App',
  data() {
    return {
      activeIndex: '/',
      isLoggedIn: false,
      username: ''
    }
  },
  mounted() {
    this.checkLoginStatus()
    this.updateActiveIndex()
  },
  watch: {
    $route() {
      this.updateActiveIndex()
    }
  },
  methods: {
    handleSelect(key, keyPath) {
      this.$router.push(key)
    },
    updateActiveIndex() {
      this.activeIndex = this.$route.path
    },
    checkLoginStatus() {
      // 检查本地存储中的token
      const token = localStorage.getItem('token')
      if (token) {
        this.isLoggedIn = true
        this.username = localStorage.getItem('username') || '用户'
      }
    },
    logout() {
      // 清除本地存储
      localStorage.removeItem('token')
      localStorage.removeItem('username')
      this.isLoggedIn = false
      this.username = ''
      // 跳转到登录页面
      this.$router.push('/login')
    }
  }
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: Arial, sans-serif;
  background-color: #f5f7fa;
}

.header {
  background-color: #409eff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
}

.logo {
  font-size: 24px;
  font-weight: bold;
  color: white;
}

.el-menu-demo {
  background-color: transparent;
  border-bottom: none;
}

.el-menu-demo .el-menu-item {
  color: white;
}

.el-menu-demo .el-menu-item:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

.el-menu-demo .el-menu-item.is-active {
  background-color: rgba(255, 255, 255, 0.2);
  color: white;
}

.footer {
  background-color: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-top: 20px;
}

.footer p {
  color: #999;
}

.el-container {
  min-height: 100vh;
}
</style>