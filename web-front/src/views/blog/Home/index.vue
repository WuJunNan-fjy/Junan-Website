<template>
  <div class="blog-home">
    <PageBanner title="博客" :sub="sub" />

    <div class="wrap">
      <div class="grid">
        <div>
          <div v-if="keyword" class="panel pad search-tip">
            <span>
              搜索：
              <b>{{ keyword }}</b>
            </span>
            <span class="muted">{{ total }} 篇结果</span>
            <router-link class="clear" to="/blog">清除</router-link>
          </div>

          <PostList :articles="articles" :total="total" :page="page" :page-size="pageSize" :loading="loading" empty-text="暂无文章" @page-change="handlePage" />
        </div>

        <BlogSidebar />
      </div>
    </div>
  </div>
</template>

<script setup>
  import { ref, computed, watch, onMounted } from 'vue';
  import { useRoute } from 'vue-router';
  import { getArticlePage, searchArticles } from '@/api/article';
  import { useBlogStore } from '@/stores';
  import PageBanner from '@/components/pixel/PageBanner.vue';
  import PostList from '@/components/pixel/PostList.vue';
  import BlogSidebar from '@/components/pixel/BlogSidebar.vue';

  const route = useRoute();
  const blogStore = useBlogStore();

  const articles = ref([]);
  const total = ref(0);
  const page = ref(1);
  const pageSize = 10;
  const loading = ref(false);
  const keyword = ref('');

  const sub = computed(() => `共 ${total.value} 篇文章 · ${blogStore.categories.length} 个分类 · ${blogStore.tags.length} 个标签`);

  const loadArticles = async () => {
    loading.value = true;
    try {
      const res = keyword.value ? await searchArticles(keyword.value, page.value, pageSize) : await getArticlePage({ pageNo: page.value, pageSize });
      const d = res.data.data;
      articles.value = d.list ?? [];
      total.value = d.total ?? 0;
    } catch {
      articles.value = [];
      total.value = 0;
    } finally {
      loading.value = false;
    }
  };

  const handlePage = p => {
    page.value = p;
    loadArticles();
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  watch(
    () => route.query.search,
    kw => {
      keyword.value = kw || '';
      page.value = 1;
      loadArticles();
    }
  );

  onMounted(async () => {
    await blogStore.init();
    keyword.value = route.query.search || '';
    loadArticles();
  });
</script>

<style scoped>
  .search-tip {
    display: flex;
    align-items: center;
    gap: 10px;
    margin-bottom: 18px;
    font-size: 13.5px;
  }
  .search-tip .clear {
    margin-left: auto;
    font-size: 13px;
    color: var(--muted);
  }
  .search-tip .clear:hover {
    color: var(--sky);
  }
</style>
