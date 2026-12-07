<template>
  <div class="bookmarks-page">
    <PageBanner title="书签" :sub="`收藏了 ${bookmarks.length} 个常用站点`" />

    <div class="wrap bm-wrap">
      <div class="bm">
        <!-- 分类 -->
        <aside class="panel pad">
          <div class="side-title">分类</div>
          <div class="bm-cats">
            <a :class="{ on: activeCategory === 0 }" @click="activeCategory = 0">
              全部
              <span>{{ bookmarks.length }}</span>
            </a>
            <a v-for="cat in categories" :key="cat.id" :class="{ on: activeCategory === cat.id }" @click="activeCategory = cat.id">
              {{ cat.name }}
              <span>{{ countOf(cat.id) }}</span>
            </a>
          </div>
        </aside>

        <div>
          <!-- 搜索 -->
          <div class="bm-search">
            <div class="search-box">
              <PixelIcon name="search" />
              <input v-model="keyword" type="text" placeholder="搜索书签…" autocomplete="off" />
            </div>
            <div class="bm-dropdown">
              <a v-for="s in suggestions" :key="s.id" class="sr-item" :href="s.url" target="_blank" rel="noreferrer">
                <span class="t">{{ s.title }}</span>
                <span class="muted">{{ categoryName(s.categoryId) }}</span>
              </a>
            </div>
          </div>

          <!-- 列表 -->
          <div v-if="loading" class="card-grid">
            <div v-for="i in 6" :key="i" class="panel card">
              <div class="sk-line w60" style="margin: 0 0 10px" />
              <div class="sk-line w90" style="margin: 0" />
            </div>
          </div>

          <div v-else-if="list.length" class="card-grid">
            <a v-for="b in list" :key="b.id" class="panel card" :href="b.url" target="_blank" rel="noreferrer">
              <div class="card-title">
                <img v-if="b.icon" :src="b.icon" :alt="b.title" class="bm-icon" />
                <PixelIcon v-else name="bookmark" />
                {{ b.title }}
              </div>
              <p v-if="b.description" class="card-ex">{{ b.description }}</p>
              <div class="card-meta">
                <span class="chip">{{ categoryName(b.categoryId) }}</span>
              </div>
            </a>
          </div>

          <div v-else class="panel empty-tip">该分类下还没有书签</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
  import { ref, computed, onMounted } from 'vue';
  import { getBookmarkCategories, getBookmarkList } from '@/api/bookmark';
  import PageBanner from '@/components/pixel/PageBanner.vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  const categories = ref([]);
  const bookmarks = ref([]);
  const loading = ref(false);
  const keyword = ref('');
  const activeCategory = ref(0);

  const loadData = async () => {
    loading.value = true;
    try {
      const [catRes, bookmarkRes] = await Promise.all([getBookmarkCategories(), getBookmarkList()]);
      categories.value = catRes.data?.data || [];
      bookmarks.value = (bookmarkRes.data?.data || []).map(item => ({
        id: item.id,
        title: item.title,
        url: item.url,
        description: item.description,
        icon: item.iconUrl,
        categoryId: item.categoryId
      }));
    } catch (error) {
      console.error('书签数据加载失败:', error);
    } finally {
      loading.value = false;
    }
  };

  const list = computed(() => (activeCategory.value === 0 ? bookmarks.value : bookmarks.value.filter(b => b.categoryId === activeCategory.value)));

  const suggestions = computed(() => {
    const kw = keyword.value.trim().toLowerCase();
    if (!kw) return [];
    return bookmarks.value.filter(b => `${b.title} ${b.description || ''}`.toLowerCase().includes(kw)).slice(0, 8);
  });

  const countOf = id => bookmarks.value.filter(b => b.categoryId === id).length;
  const categoryName = id => categories.value.find(c => c.id === id)?.name || '未分类';

  onMounted(loadData);
</script>

<style scoped>
  .bm-wrap {
    padding-top: 36px;
    padding-bottom: 56px;
  }
  .bm-cats span {
    font-size: 12px;
    opacity: 0.7;
  }
  .bm-icon {
    width: 16px;
    height: 16px;
    object-fit: cover;
    display: inline-block;
    vertical-align: -2px;
  }
</style>
