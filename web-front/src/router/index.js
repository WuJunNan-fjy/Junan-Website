import { createRouter, createWebHistory } from 'vue-router'
import { trackPageView } from '@/utils/tracker'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  scrollBehavior: () => ({ top: 0 }),
  routes: [
    /* ============ Home 个人主页 ============ */
    {
      path: '/',
      name: 'site-home',
      component: () => import('@/views/home/index.vue'),
      meta: { title: 'Junan | 个人主页' }
    },

    /* ============ Blog 博客 ============ */
    {
      path: '/blog',
      name: 'blog-home',
      component: () => import('@/views/blog/Home/index.vue'),
      meta: { title: '博客首页' }
    },
    {
      path: '/blog/article/:slug',
      name: 'blog-article',
      component: () => import('@/views/blog/Article/index.vue'),
      meta: { title: '文章' }
    },
    {
      path: '/blog/category/:slug',
      name: 'blog-category',
      component: () => import('@/views/blog/Category/index.vue'),
      meta: { title: '分类' }
    },
    {
      path: '/blog/tag/:slug',
      name: 'blog-tag',
      component: () => import('@/views/blog/Tag/index.vue'),
      meta: { title: '标签' }
    },
    {
      path: '/blog/archive',
      name: 'blog-archive',
      component: () => import('@/views/blog/Archive/index.vue'),
      meta: { title: '归档' }
    },
    {
      path: '/blog/links',
      name: 'blog-links',
      component: () => import('@/views/blog/Links/index.vue'),
      meta: { title: '友链' }
    },
    {
      path: '/blog/message',
      name: 'blog-message',
      component: () => import('@/views/blog/Message/index.vue'),
      meta: { title: '留言板' }
    },
    {
      path: '/blog/about',
      name: 'blog-about',
      component: () => import('@/views/blog/About/index.vue'),
      meta: { title: '关于' }
    },

    /* ============ CV 简历 ============ */
    {
      path: '/cv',
      name: 'cv-home',
      component: () => import('@/views/cv/index.vue'),
      meta: { title: 'Junan的简历' }
    },

    /* ============ Bookmarks 书签 ============ */
    {
      path: '/bookmarks',
      name: 'bookmarks-home',
      component: () => import('@/views/bookmarks/Home/index.vue'),
      meta: { title: '书签' }
    },

    /* ============ 错误页 ============ */
    {
      path: '/403',
      name: 'forbidden',
      component: () => import('@/views/error/Forbidden.vue'),
      meta: { title: '访问受限' }
    },
    {
      path: '/:pathMatch(.*)*',
      name: 'not-found',
      component: () => import('@/views/error/NotFound.vue'),
      meta: { title: '页面不存在' }
    }
  ]
})

router.afterEach(to => {
  document.title = to.meta.title ? `${to.meta.title} - Junan` : 'Junan'
  trackPageView()
})

export default router
