<template>
  <div class="category-page">
    <PageBanner :title="`分类 · ${categoryName || '分类'}`" :sub="`共 ${total} 篇文章`" />

    <div class="wrap">
      <div class="grid">
        <div>
          <PostList :articles="articles" :total="total" :page="page" :page-size="pageSize" :loading="loading" empty-text="该分类下暂无文章" @page-change="handlePage" />
        </div>

        <BlogSidebar />
      </div>
    </div>
  </div>
</template>

<script setup>
  import { ref, watch, onMounted } from 'vue';
  import { useRoute } from 'vue-router';
  import { getArticlesByCategory } from '@/api/article';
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
  const categoryName = ref('');

  const load = async () => {
    const catId = blogStore.getCategoryIdBySlug(route.params.slug);
    categoryName.value = blogStore.getCategoryNameBySlug(route.params.slug);
    if (!catId) {
      articles.value = [];
      total.value = 0;
      return;
    }
    loading.value = true;
    try {
      const res = await getArticlesByCategory(catId, page.value, pageSize);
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
    load();
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  watch(
    () => route.params.slug,
    () => {
      page.value = 1;
      load();
    }
  );

  onMounted(async () => {
    await blogStore.init();
    load();
  });
</script>
