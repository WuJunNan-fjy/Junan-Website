import axios from 'axios'
import router from '@/router'

// 新后端公开接口统一前缀（vite 代理到 http://localhost:48080）
const baseURL = '/app-api'

const instance = axios.create({
  baseURL,
  timeout: 15000
})

instance.interceptors.response.use(
  res => {
    const body = res?.data
    // 新后端统一返回体 { code, data, msg }，成功 code = 0
    if (body && typeof body === 'object' && 'code' in body) {
      if (body.code === 0) {
        return res
      }
      ElMessage.error(body.msg || '请求失败')
      return Promise.reject(body)
    }
    return res
  },
  err => {
    if (err?.response?.status === 403) {
      router.replace('/403')
    } else {
      ElMessage.error(err?.response?.data?.msg || err?.message || '网络异常')
    }
    return Promise.reject(err)
  }
)

export default instance
export { baseURL }
