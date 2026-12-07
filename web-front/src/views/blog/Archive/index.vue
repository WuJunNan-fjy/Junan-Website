<template>
  <div class="archive-page">
    <PageBanner title="归档" :sub="`共 ${totalCount} 篇文章`" />

    <div class="wrap">
      <div class="grid">
        <div class="panel">
          <template v-if="loading">
            <div class="sk-line w60" />
            <div class="sk-line w90" />
            <div class="sk-line w40" />
          </template>

          <template v-else-if="groups.length">
            <div v-for="g in groups" :key="g.key">
              <div class="archive-year">{{ g.key }}</div>
              <router-link v-for="a in g.items" :key="a.id" class="archive-item" :to="`/blog/article/${a.slug}`">
                <span class="d">{{ a.displayDate }}</span>
                <span>{{ a.title }}</span>
              </router-link>
            </div>
          </template>

          <div v-else class="empty-tip">暂无归档</div>
        </div>

        <BlogSidebar />
      </div>
    </div>
  </div>
</template>

<script setup>
  import { ref, onMounted } from 'vue';
  import { getArticleArchive } from '@/api/article';
  import { formatDay } from '@/utils/date';
  import PageBanner from '@/components/pixel/PageBanner.vue';
  import BlogSidebar from '@/components/pixel/BlogSidebar.vue';

  const groups = ref([]);
  const loading = ref(false);
  const totalCount = ref(0);

  const load = async () => {
    loading.value = true;
    try {
      const res = await getArticleArchive();
      const list = res.data.data ?? [];
      const map = new Map();
      let count = 0;
      list.forEach(group => {
        const month = String(group.month).padStart(2, '0');
        const key = `${group.year} 年 ${month} 月`;
        if (!map.has(key)) map.set(key, []);
        const items = (group.articles ?? []).map(a => ({
          ...a,
          // 新后端 publishTime 为毫秒时间戳，“日”通过统一日期工具格式化
          displayDate: `${month}-${formatDay(a.publishTime)}`
        }));
        map.get(key).push(...items);
        count += items.length;
      });
      groups.value = [...map.entries()].map(([key, items]) => ({
        key,
        items: items.sort((a, b) => new Date(b.publishTime) - new Date(a.publishTime))
      }));
      totalCount.value = count;
    } catch {
      groups.value = [];
      totalCount.value = 0;
    } finally {
      loading.value = false;
    }
  };

  onMounted(load);
</script>
