<template>
  <div class="product-detail">
    <el-container>
      <el-header height="60px">
        <h1>商品详情</h1>
      </el-header>
      <el-main>
        <el-card v-if="product" shadow="hover">
          <el-row>
            <el-col :span="12">
              <img :src="product.images" alt="" class="product-image">
            </el-col>
            <el-col :span="12">
              <h2 class="product-title">{{ product.title }}</h2>
              <p class="product-price">¥{{ product.price }}</p>
              <div class="product-info">
                <p><span class="label">分类：</span>{{ product.categoryName }}</p>
                <p><span class="label">卖家：</span>{{ product.sellerName }}</p>
                <p><span class="label">所在地：</span>{{ product.location }}</p>
                <p><span class="label">浏览次数：</span>{{ product.viewCount }}</p>
                <p><span class="label">收藏次数：</span>{{ product.likeCount }}</p>
                <p><span class="label">发布时间：</span>{{ formatDate(product.createTime) }}</p>
              </div>
              <div class="product-actions">
                <el-button type="primary" size="large" @click="buyProduct" style="margin-right: 20px;">
                  立即购买
                </el-button>
                <el-button type="success" size="large" @click="toggleFavorite">
                  <i :class="isFavorite ? 'el-icon-star-on' : 'el-icon-star-off'"></i> {{ isFavorite ? '已收藏' : '收藏' }}
                </el-button>
              </div>
            </el-col>
          </el-row>
          <el-row style="margin-top: 30px;">
            <el-col :span="24">
              <h3>商品描述</h3>
              <div class="product-description">{{ product.description }}</div>
            </el-col>
          </el-row>
        </el-card>
        <el-empty v-else description="商品不存在"></el-empty>
      </el-main>
    </el-container>
  </div>
</template>

<script>
import api from '../api/api'

export default {
  name: 'ProductDetailView',
  data() {
    return {
      product: null,
      isFavorite: false
    }
  },
  mounted() {
    this.loadProductDetail()
    this.checkFavorite()
  },
  methods: {
    async loadProductDetail() {
      try {
        const id = this.$route.params.id
        const response = await api.product.detail(id)
        this.product = response.data
      } catch (error) {
        console.error('Failed to load product detail:', error)
      }
    },
    async checkFavorite() {
      try {
        const id = this.$route.params.id
        const response = await api.favorite.list()
        const favorites = response.data || []
        this.isFavorite = favorites.some(fav => fav.productId === parseInt(id))
      } catch (error) {
        console.error('Failed to check favorite:', error)
      }
    },
    async toggleFavorite() {
      try {
        const id = this.$route.params.id
        if (this.isFavorite) {
          await api.favorite.remove(id)
        } else {
          await api.favorite.add(id)
        }
        this.isFavorite = !this.isFavorite
        // 更新收藏数
        if (this.product) {
          this.product.likeCount += this.isFavorite ? 1 : -1
        }
      } catch (error) {
        console.error('Failed to toggle favorite:', error)
      }
    },
    buyProduct() {
      if (this.product) {
        // 跳转到订单确认页面
        this.$router.push({
          path: '/orders/create',
          query: { productId: this.product.id }
        })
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
.product-detail {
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

.product-image {
  width: 100%;
  height: 400px;
  object-fit: cover;
}

.product-title {
  font-size: 24px;
  margin-bottom: 20px;
  color: #333;
}

.product-price {
  font-size: 28px;
  font-weight: bold;
  color: #f56c6c;
  margin-bottom: 20px;
}

.product-info {
  margin-bottom: 30px;
}

.product-info p {
  margin-bottom: 10px;
}

.label {
  font-weight: bold;
  margin-right: 10px;
  color: #606266;
}

.product-actions {
  margin-bottom: 30px;
}

.product-description {
  line-height: 1.6;
  color: #333;
  white-space: pre-wrap;
}
</style>