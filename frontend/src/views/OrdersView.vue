<template>
  <div class="orders">
    <el-container>
      <el-header height="60px">
        <h1>我的订单</h1>
      </el-header>
      <el-main>
        <el-card shadow="hover" style="margin-bottom: 20px;">
          <el-tabs v-model="activeTab">
            <el-tab-pane label="全部" name="all"></el-tab-pane>
            <el-tab-pane label="待处理" name="pending"></el-tab-pane>
            <el-tab-pane label="已完成" name="completed"></el-tab-pane>
          </el-tabs>
        </el-card>

        <el-card v-for="order in orders" :key="order.id" shadow="hover" style="margin-bottom: 20px;">
          <el-row>
            <el-col :span="12">
              <h3>订单号：{{ order.orderNo }}</h3>
              <p>商品：{{ order.productTitle }}</p>
              <p>价格：¥{{ order.price }}</p>
              <p>状态：<el-tag :type="getOrderStatusType(order.status)">{{ order.status }}</el-tag></p>
            </el-col>
            <el-col :span="12">
              <p>收货人：{{ order.receiver }}</p>
              <p>联系电话：{{ order.phone }}</p>
              <p>收货地址：{{ order.address }}</p>
              <p>下单时间：{{ formatDate(order.createTime) }}</p>
            </el-col>
          </el-row>
          <el-row style="margin-top: 15px;">
            <el-col :span="24" style="text-align: right;">
              <el-button v-if="order.status === 'PENDING'" type="primary" @click="updateOrderStatus(order.id, 'COMPLETED')">
                确认收货
              </el-button>
              <el-button v-else type="info" @click="viewOrderDetail(order.id)">
                查看详情
              </el-button>
            </el-col>
          </el-row>
        </el-card>

        <el-empty v-if="orders.length === 0" description="暂无订单"></el-empty>
      </el-main>
    </el-container>
  </div>
</template>

<script>
import api from '../api/api'

export default {
  name: 'OrdersView',
  data() {
    return {
      activeTab: 'all',
      orders: []
    }
  },
  mounted() {
    this.loadOrders()
  },
  watch: {
    activeTab() {
      this.loadOrders()
    }
  },
  methods: {
    async loadOrders() {
      try {
        const params = {
          status: this.activeTab === 'all' ? '' : this.activeTab.toUpperCase()
        }
        const response = await api.order.list(params)
        this.orders = response.data || []
      } catch (error) {
        console.error('Failed to load orders:', error)
      }
    },
    async updateOrderStatus(id, status) {
      try {
        await api.order.update(id, { status })
        this.loadOrders()
        this.$message.success('订单状态更新成功')
      } catch (error) {
        console.error('Failed to update order status:', error)
        this.$message.error('订单状态更新失败')
      }
    },
    viewOrderDetail(id) {
      // 跳转到订单详情页面
      this.$router.push(`/orders/${id}`)
    },
    getOrderStatusType(status) {
      switch (status) {
        case 'PENDING':
          return 'warning'
        case 'COMPLETED':
          return 'success'
        default:
          return 'info'
      }
    },
    formatDate(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return date.toLocaleString()
    }
  }
}
</script>

<style scoped>
.orders {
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

.el-card h3 {
  margin-bottom: 15px;
  color: #333;
}

.el-card p {
  margin-bottom: 8px;
}
</style>