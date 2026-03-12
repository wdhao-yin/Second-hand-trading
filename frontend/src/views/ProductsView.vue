<template>
  <div class="products">
    <el-container>
      <el-header height="60px">
        <h1>商品列表</h1>
      </el-header>
      <el-main>
        <el-card shadow="hover" style="margin-bottom: 20px;">
          <el-form :inline="true" :model="searchForm" class="search-form">
            <el-form-item label="分类">
              <el-select v-model="searchForm.categoryId" placeholder="选择分类">
                <el-option label="全部" value=""></el-option>
                <el-option v-for="category in categories" :key="category.id" :label="category.name" :value="category.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="关键词">
              <el-input v-model="searchForm.keyword" placeholder="输入商品名称" style="width: 300px;"></el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchProducts">搜索</el-button>
            </el-form-item>
          </el-form>
        </el-card>

        <el-row :gutter="20">
          <el-col :span="6" v-for="product in products" :key="product.id">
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

        <div class="pagination" v-if="total > 0">
          <el-pagination
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
            :current-page="currentPage"
            :page-sizes="[12, 24, 36, 48]"
            :page-size="pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="total"
          ></el-pagination>
        </div>
      </el-main>
    </el-container>
  </div>
</template>

<script>
import api from '../api/api'

export default {
  name: 'ProductsView',
  data() {
    return {
      searchForm: {
        categoryId: '',
        keyword: ''
      },
      categories: [],
      products: [],
      total: 0,
      currentPage: 1,
      pageSize: 12
    }
  },
  mounted() {
    this.loadCategories()
    this.loadProducts()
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
    async loadProducts() {
      try {
        const params = {
          page: this.currentPage,
          size: this.pageSize,
          categoryId: this.searchForm.categoryId,
          keyword: this.searchForm.keyword
        }
        const response = await api.product.list(params)
        this.products = response.data || []
        this.total = response.total || 0
      } catch (error) {
        console.error('Failed to load products:', error)
      }
    },
    searchProducts() {
      this.currentPage = 1
      this.loadProducts()
    },
    handleSizeChange(size) {
      this.pageSize = size
      this.loadProducts()
    },
    handleCurrentChange(current) {
      this.currentPage = current
      this.loadProducts()
    },
    goToProductDetail(id) {
      this.$router.push(`/product/${id}`)
    }
  }
}
</script>

<style scoped>
.products {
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

.search-form {
  display: flex;
  align-items: center;
  justify-content: center;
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

.pagination {
  margin-top: 30px;
  display: flex;
  justify-content: center;
}
</style>