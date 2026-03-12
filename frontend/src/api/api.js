import axios from 'axios'

// 创建axios实例
const api = axios.create({
  baseURL: 'http://localhost:8081', // 后端API地址
  timeout: 10000, // 请求超时时间
  headers: {
    'Content-Type': 'application/json'
  }
})

// 请求拦截器
api.interceptors.request.use(
  config => {
    // 可以在这里添加token等认证信息
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
api.interceptors.response.use(
  response => {
    return response.data
  },
  error => {
    console.error('API Error:', error)
    return Promise.reject(error)
  }
)

// API方法
export default {
  // 用户相关
  user: {
    login: (data) => api.post('/api/users/login', data),
    register: (data) => api.post('/api/users/register', data),
    getProfile: () => api.get('/api/users/profile')
  },
  // 产品相关
  product: {
    list: (params) => api.get('/api/products', { params }),
    detail: (id) => api.get(`/api/products/${id}`),
    create: (data) => api.post('/api/products', data),
    update: (id, data) => api.put(`/api/products/${id}`, data),
    delete: (id) => api.delete(`/api/products/${id}`)
  },
  // 订单相关
  order: {
    list: (params) => api.get('/api/orders', { params }),
    detail: (id) => api.get(`/api/orders/${id}`),
    create: (data) => api.post('/api/orders', data),
    update: (id, data) => api.put(`/api/orders/${id}`, data)
  },
  // 收藏相关
  favorite: {
    list: () => api.get('/api/favorites'),
    add: (productId) => api.post('/api/favorites', { productId }),
    remove: (productId) => api.delete(`/api/favorites/${productId}`)
  },
  // 分类相关
  category: {
    list: () => api.get('/api/categories')
  }
}