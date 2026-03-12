<template>
  <div class="home">
    <el-carousel :interval="5000" type="card" height="400px">
      <el-carousel-item v-for="item in carouselItems" :key="item.id">
        <img :src="item.image" alt="" style="width: 100%; height: 100%; object-fit: cover;">
      </el-carousel-item>
    </el-carousel>

    <div class="categories">
      <h2>商品分类</h2>
      <el-row :gutter="20">
        <el-col :span="3" v-for="category in categories" :key="category.id">
          <el-card shadow="hover">
            <div class="category-item">
              <div class="category-icon">{{ category.icon }}</div>
              <div class="category-name">{{ category.name }}</div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <div class="hot-products">
      <h2>热门商品</h2>
      <el-row :gutter="20">
        <el-col :span="6" v-for="product in hotProducts" :key="product.id">
          <el-card shadow="hover" @click="goToProductDetail(product.id)">
            <img :src="product.images" alt="" class="product-image">
            <div class="product-info">
              <h3 class="product-title">{{ product.title }}</h3>
              <p class="product-price">¥{{ product.price }}</p>
              <div class="product-stats">
                <span>{{ product.viewCount }} 浏览</span>
                <span>{{ product.likeCount }} 收藏</span>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import api from '../api/api'

export default {
  name: 'HomeView',
  data() {
    return {
      carouselItems: [
        { id: 1, image: 'https://via.placeholder.com/1200x400?text=Second+Hand+Trading' },
        { id: 2, image: 'https://via.placeholder.com/1200x400?text=Great+Deals' },
        { id: 3, image: 'https://via.placeholder.com/1200x400?text=Quality+Products' }
      ],
      categories: [],
      hotProducts: []
    }
  },
  mounted() {
    this.loadCategories()
    this.loadHotProducts()
  },
  methods: {
    async loadCategories() {
      try {
        const response = await api.category.list()
        this.categories = response.data || []
      } catch (error) {
        console.error('Failed to load categories:', error)
      }
    },
    async loadHotProducts() {
      try {
        const response = await api.product.list({ sort: 'viewCount', order: 'desc', limit: 8 })
        this.hotProducts = response.data || []
      } catch (error) {
        console.error('Failed to load hot products:', error)
      }
    },
    goToProductDetail(id) {
      this.$router.push(`/product/${id}`)
    }
  }
}
</script>

<style scoped>
.home {
  padding: 20px;
}

.categories {
  margin: 40px 0;
}

.categories h2,
.hot-products h2 {
  margin-bottom: 20px;
  text-align: center;
  color: #333;
}

.category-item {
  text-align: center;
  padding: 20px;
}

.category-icon {
  font-size: 48px;
  margin-bottom: 10px;
}

.category-name {
  font-size: 16px;
  font-weight: bold;
}

.product-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
  margin-bottom: 15px;
}

.product-info {
  padding: 0 10px;
}

.product-title {
  font-size: 16px;
  margin-bottom: 10px;
  height: 48px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.product-price {
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c;
  margin-bottom: 10px;
}

.product-stats {
  font-size: 12px;
  color: #999;
  display: flex;
  justify-content: space-between;
}
</style>