<template>
  <div class="about">
    <el-container>
      <el-header height="60px">
        <h1>关于我们</h1>
      </el-header>
      <el-main>
        <el-card shadow="hover">
          <h2>二手交易平台</h2>
          <p>我们是一个专注于二手商品交易的平台，致力于为用户提供安全、便捷、高效的二手交易服务。</p>
          <p>我们的使命是：让闲置物品重新发挥价值，减少资源浪费，促进可持续发展。</p>
          <p>我们的愿景是：成为最值得信赖的二手交易平台。</p>
          <p>我们的价值观：诚信、创新、服务、共赢。</p>
        </el-card>
        <el-card shadow="hover" style="margin-top: 20px;">
          <h3>联系我们</h3>
          <p>邮箱：contact@secondhand.com</p>
          <p>电话：13800138000</p>
          <p>地址：北京市朝阳区建国路88号</p>
        </el-card>
      </el-main>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'AboutView'
}
</script>

<style scoped>
.about {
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

.el-card {
  margin-bottom: 20px;
}

.el-card h2 {
  color: #333;
  margin-bottom: 20px;
}

.el-card h3 {
  color: #606266;
  margin-bottom: 15px;
}

.el-card p {
  margin-bottom: 10px;
  line-height: 1.5;
}
</style>