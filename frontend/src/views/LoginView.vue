<template>
  <div class="login">
    <el-container>
      <el-header height="60px">
        <h1>用户登录</h1>
      </el-header>
      <el-main>
        <el-card shadow="hover" class="login-card">
          <el-form :model="loginForm" :rules="loginRules" ref="loginForm" label-width="80px">
            <el-form-item label="用户名" prop="username">
              <el-input v-model="loginForm.username" placeholder="请输入用户名"></el-input>
            </el-form-item>
            <el-form-item label="密码" prop="password">
              <el-input type="password" v-model="loginForm.password" placeholder="请输入密码"></el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="login" style="width: 100%;">登录</el-button>
            </el-form-item>
            <el-form-item>
              <el-button @click="register" style="width: 100%;">注册</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-main>
    </el-container>
  </div>
</template>

<script>
import api from '../api/api'

export default {
  name: 'LoginView',
  data() {
    return {
      loginForm: {
        username: '',
        password: ''
      },
      loginRules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    async login() {
      try {
        const response = await api.user.login(this.loginForm)
        if (response.success) {
          // 保存token到本地存储
          localStorage.setItem('token', response.token)
          // 跳转到首页
          this.$router.push('/')
          this.$message.success('登录成功')
        } else {
          this.$message.error('登录失败：' + response.message)
        }
      } catch (error) {
        console.error('Login error:', error)
        this.$message.error('登录失败，请检查网络连接')
      }
    },
    register() {
      // 跳转到注册页面
      this.$router.push('/register')
    }
  }
}
</script>

<style scoped>
.login {
  padding: 20px;
}

.el-header {
  background-color: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
}

.el-header h1 {
  margin: 0;
  color: #333;
}

.login-card {
  max-width: 400px;
  margin: 0 auto;
  padding: 30px;
}
</style>