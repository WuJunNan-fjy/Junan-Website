<template>
  <aside class="side">
    <!-- 个人信息 -->
    <div class="panel pad me">
      <PixelAvatar />
      <div class="me-name">{{ info.nickname || 'Junan' }}</div>
      <div v-if="info.tag" class="me-role">{{ info.tag }}</div>
      <div class="me-nums">
        <span><b>{{ articleTotal }}</b>文章</span>
        <span><b>{{ blogStore.categories.length }}</b>分类</span>
        <span><b>{{ blogStore.tags.length }}</b>标签</span>
      </div>
      <div class="socials">
        <router-link to="/" title="主页"><PixelIcon name="home" /></router-link>
        <router-link to="/blog/message" title="留言"><PixelIcon name="mail" /></router-link>
        <a v-if="info.github" :href="info.github" target="_blank" rel="noopener" title="GitHub"><PixelIcon name="github" /></a>
        <a :href="rssFeedUrl" target="_blank" rel="noopener" title="RSS 订阅"><PixelIcon name="rss" /></a>
      </div>
    </div>

    <!-- 默认插槽（文章页插入目录等） -->
    <slot />

    <!-- 分类 -->
    <div class="panel pad">
      <div class="side-title">分类</div>
      <ul class="cat-list">
        <li v-for="c in blogStore.categories" :key="c.id">
          <router-link :to="`/blog/category/${c.slug}`">{{ c.name }}</router-link>
          <i></i>
          <span>{{ c.articleCount ?? 0 }}</span>
        </li>
        <li v-if="!blogStore.categories.length" class="muted">暂无分类</li>
      </ul>
    </div>

    <!-- 标签 -->
    <div class="panel pad">
      <div class="side-title">标签</div>
      <div class="tag-cloud">
        <router-link v-for="t in blogStore.tags" :key="t.id" class="tag" :to="`/blog/tag/${t.slug}`"># {{ t.name }} {{ t.articleCount ?? 0 }}</router-link>
        <span v-if="!blogStore.tags.length" class="muted">暂无标签</span>
      </div>
    </div>
  </aside>
</template>

<script setup>
  import { ref, computed, onMounted } from 'vue';
  import { useBlogStore } from '@/stores';
  import { getArticlePage } from '@/api/article';
  import PixelAvatar from './PixelAvatar.vue';
  import PixelIcon from './PixelIcon.vue';

  const blogStore = useBlogStore();
  const info = computed(() => blogStore.personalInfo);

  const articleTotal = ref(0);
  const rssFeedUrl = '/app-api/junan/feed/rss.xml';

  onMounted(() => {
    getArticlePage({ pageNo: 1, pageSize: 1 })
      .then(res => {
        articleTotal.value = res?.data?.data?.total ?? 0;
      })
      .catch(() => {});
  });
</script>
