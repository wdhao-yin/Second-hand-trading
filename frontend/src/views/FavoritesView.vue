<template>
  <div class="favorites">
    <el-container>
      <el-header height="60px">
        <h1>我的收藏</h1>
      </el-header>
      <el-main>
        <el-row :gutter="20">
          <el-col :span="6" v-for="favorite in favorites" :key="favorite.id">
            <el-card shadow="hover">
              <div class="favorite-item">
                <img :src="favorite.productImages" alt="" class="product-image">
                <div class="product-info">
                  <h3 class="product-title">{{ favorite.productTitle }}</h3>
                  <p class="product-price">¥{{ favorite.productPrice }}</p>
                  <div class="product-actions">
                    <el-button type="primary" size="small" @click="goToProductDetail(favorite.productId)">
                      查看详情
                    </el-button>
                    <el-button type="danger" size="small" @click="removeFavorite(favorite.id)">
                      取消收藏
                    </el-button>
                  </div>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>

        <el-empty v-if="favorites.length === 0" description="暂无收藏"></el-empty>
      </el-main>
    </el-container>
  </div>
</template>

<script>
import api from '../api/api'

export default {
  name: 'FavoritesView',
  data() {
    return {
      favorites: []
    }
  },
  mounted() {
    this.loadFavorites()
  },
  methods: {
    async loadFavorites() {
      try {
        const response = await api.favorite.list()
        this.favorites = response.data || []
      } catch (error) {
        console.error('Failed to load favorites:', error)
      }
    },
    async removeFavorite(id) {
      try {
        await api.favorite.remove(id)
        this.loadFavorites()
        this.$message.success('取消收藏成功')
      } catch (error) {
        console.error('Failed to remove favorite:', error)
        this.$message.error('取消收藏失败')
      }
    },
    goToProductDetail(productId) {
      this.$router.push(`/product/${productId}`)
    }
  }
}
</script>

<style scoped>
.favorites {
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

.favorite-item {
  position: relative;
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
  margin-bottom: 15px;
}

.product-actions {
  display: flex;
  justify-content: space-between;
}
</style>