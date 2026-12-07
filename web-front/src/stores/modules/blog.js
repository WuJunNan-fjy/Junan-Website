import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getPersonalInfo } from '@/api/personalInfo'
import { getCategories } from '@/api/category'
import { getTags } from '@/api/tag'
import { getMusicList } from '@/api/music'

export const useBlogStore = defineStore('blog', () => {
  const personalInfo = ref({})
  const categories = ref([])
  const tags = ref([])
  const musics = ref([])
  const loaded = ref(false)

  /* 通过 slug 反查分类 id */
  const getCategoryIdBySlug = slug => {
    const cat = categories.value.find(c => c.slug === slug)
    return cat ? cat.id : null
  }

  /* 通过 slug 反查标签 id */
  const getTagIdBySlug = slug => {
    const tag = tags.value.find(t => t.slug === slug)
    return tag ? tag.id : null
  }

  /* 通过 slug 取分类名 */
  const getCategoryNameBySlug = slug => {
    const cat = categories.value.find(c => c.slug === slug)
    return cat ? cat.name : ''
  }

  /* 通过 slug 取分类描述 */
  const getCategoryDescBySlug = slug => {
    const cat = categories.value.find(c => c.slug === slug)
    return cat ? cat.description || '' : ''
  }

  /* 通过 slug 取标签名 */
  const getTagNameBySlug = slug => {
    const tag = tags.value.find(t => t.slug === slug)
    return tag ? tag.name : ''
  }

  /* 通过分类名反查 slug（文章列表只带 categoryName） */
  const getCategorySlugByName = name => {
    const cat = categories.value.find(c => c.name === name)
    return cat ? cat.slug : ''
  }

  /* 通过标签名反查 slug（文章列表只带 tagNames） */
  const getTagSlugByName = name => {
    const tag = tags.value.find(t => t.name === name)
    return tag ? tag.slug : ''
  }

  const init = async () => {
    if (loaded.value) return
    try {
      const [infoRes, catRes, tagRes, musicRes] = await Promise.all([
        getPersonalInfo(),
        getCategories(),
        getTags(),
        getMusicList()
      ])
      personalInfo.value = infoRes.data.data ?? {}
      categories.value = catRes.data.data ?? []
      tags.value = tagRes.data.data ?? []
      musics.value = musicRes.data.data ?? []
      loaded.value = true
    } catch (e) {
      console.error('博客数据加载失败', e)
    }
  }

  return {
    personalInfo,
    categories,
    tags,
    musics,
    loaded,
    init,
    getCategoryIdBySlug,
    getTagIdBySlug,
    getCategoryNameBySlug,
    getCategoryDescBySlug,
    getTagNameBySlug,
    getCategorySlugByName,
    getTagSlugByName
  }
})
