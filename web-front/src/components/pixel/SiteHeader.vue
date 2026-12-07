<template>
  <header class="site-header">
    <div class="wrap">
      <router-link class="brand" to="/">Junan's Blog</router-link>

      <nav class="nav">
        <router-link v-for="item in NAV" :key="item.key" :to="item.to" :class="{ on: item.key === navKey }">{{ item.label }}</router-link>
      </nav>

      <div class="hdr-right">
        <button class="ibtn" type="button" aria-label="搜索" title="搜索" @click="toggleSearch">
          <PixelIcon name="search" />
        </button>
        <button class="ibtn" type="button" aria-label="暗色模式" :title="themeStore.isDark ? '切换到浅色' : '切换到深色'" @click="themeStore.toggle">
          <PixelIcon :name="themeStore.isDark ? 'sun' : 'moon'" />
        </button>
        <button class="ibtn only-mobile" type="button" aria-label="菜单" @click="mobileNav = !mobileNav">
          <PixelIcon :name="mobileNav ? 'close' : 'menu'" />
        </button>
      </div>
    </div>

    <!-- 搜索条 -->
    <div v-show="searchOpen" class="search-bar">
      <div class="wrap">
        <div class="search-box">
          <PixelIcon name="search" />
          <input ref="searchInputRef" v-model="keyword" type="text" placeholder="搜索文章标题、分类或标签…" autocomplete="off" @keyup.enter="goSearch" />
          <button class="btn sm" type="button" @click="goSearch">搜索</button>
        </div>
        <div class="search-results">
          <template v-if="results.length">
            <router-link v-for="a in results" :key="a.id" class="sr-item" :to="`/blog/article/${a.slug}`" @click="closeSearch">
              <span class="chip">{{ a.categoryName || '未分类' }}</span>
              <span class="t">{{ a.title }}</span>
            </router-link>
          </template>
          <div v-else-if="keyword.trim() && !searching" class="sr-empty">没有匹配的文章</div>
        </div>
      </div>
    </div>

    <!-- 移动端抽屉 -->
    <nav v-show="mobileNav" class="mobile-nav">
      <router-link v-for="item in NAV" :key="item.key" :to="item.to" :class="{ on: item.key === navKey }" @click="mobileNav = false">
        <PixelIcon :name="item.icon" />
        {{ item.label }}
      </router-link>
    </nav>
  </header>
</template>

<script setup>
  import { ref, computed, watch, nextTick, onUnmounted } from 'vue';
  import { useRoute, useRouter } from 'vue-router';
  import { searchArticles } from '@/api/article';
  import { useThemeStore } from '@/stores';
  import PixelIcon from './PixelIcon.vue';

  const route = useRoute();
  const router = useRouter();
  const themeStore = useThemeStore();

  const NAV = [
    { key: 'home', label: '主页', to: '/', icon: 'home' },
    { key: 'blog', label: '博客', to: '/blog', icon: 'folder' },
    { key: 'archive', label: '归档', to: '/blog/archive', icon: 'calendar' },
    { key: 'links', label: '友链', to: '/blog/links', icon: 'link' },
    { key: 'message', label: '留言', to: '/blog/message', icon: 'comment' },
    { key: 'about', label: '关于', to: '/blog/about', icon: 'user' }
  ];

  /* 路由名 → 导航高亮项 */
  const NAV_KEY_BY_ROUTE = {
    'site-home': 'home',
    'bookmarks-home': 'home',
    'blog-home': 'blog',
    'blog-article': 'blog',
    'blog-category': 'blog',
    'blog-tag': 'blog',
    'blog-archive': 'archive',
    'blog-links': 'links',
    'blog-message': 'message',
    'blog-about': 'about',
    'cv-home': 'about'
  };
  const navKey = computed(() => NAV_KEY_BY_ROUTE[route.name] || '');

  /* 搜索 */
  const searchOpen = ref(false);
  const keyword = ref('');
  const results = ref([]);
  const searching = ref(false);
  const searchInputRef = ref(null);
  const mobileNav = ref(false);
  let timer = null;

  const toggleSearch = () => {
    mobileNav.value = false;
    searchOpen.value = !searchOpen.value;
    if (searchOpen.value) {
      nextTick(() => searchInputRef.value?.focus());
    } else {
      keyword.value = '';
      results.value = [];
    }
  };

  const closeSearch = () => {
    searchOpen.value = false;
    keyword.value = '';
    results.value = [];
  };

  const goSearch = () => {
    const kw = keyword.value.trim();
    if (!kw) return;
    closeSearch();
    router.push({ path: '/blog', query: { search: kw } });
  };

  const runSearch = async kw => {
    searching.value = true;
    try {
      const res = await searchArticles(kw, 1, 5);
      results.value = res.data.data?.list ?? [];
    } catch {
      results.value = [];
    } finally {
      searching.value = false;
    }
  };

  watch(keyword, v => {
    clearTimeout(timer);
    const kw = v.trim();
    if (!kw) {
      results.value = [];
      return;
    }
    timer = setTimeout(() => runSearch(kw), 260);
  });

  /* 路由变化时收起搜索条与抽屉 */
  watch(
    () => route.fullPath,
    () => {
      mobileNav.value = false;
      if (searchOpen.value) closeSearch();
    }
  );

  onUnmounted(() => clearTimeout(timer));
</script>
