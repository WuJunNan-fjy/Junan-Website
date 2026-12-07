import { defineStore } from 'pinia'
import { ref } from 'vue'

/**
 * 新后端已无访客指纹体系，这里只在本地保留访客填写的昵称/联系方式，
 * 用于评论、留言表单的自动回填（纯前端持久化）。
 */
export const useVisitorStore = defineStore(
  'visitor',
  () => {
    const nickname = ref('')
    const email = ref('')
    const contact = ref('')

    return { nickname, email, contact }
  },
  {
    persist: {
      pick: ['nickname', 'email', 'contact']
    }
  }
)
