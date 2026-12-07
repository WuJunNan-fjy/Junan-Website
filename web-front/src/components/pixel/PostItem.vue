<template>
  <div class="post" @click="goArticle">
    <div class="post-meta">
      <span>{{ fmtDate(article.publishTime) }}</span>
      <router-link v-if="categorySlug" class="chip" :to="`/blog/category/${categorySlug}`" @click.stop>{{ article.categoryName }}</router-link>
      <span v-else-if="article.categoryName" class="chip">{{ article.categoryName }}</span>
      <router-link v-for="t in tags" :key="t.name" class="post-tag" :to="`/blog/tag/${t.slug}`" @click.stop>#{{ t.name }}</router-link>
      <span v-if="article.isTop" class="post-top">置顶</span>
    </div>
    <h3 class="post-title">{{ article.title }}</h3>
    <p v-if="article.summary" class="post-ex">{{ article.summary }}</p>
    <div class="post-stats">
      <span><PixelIcon name="comment" /> {{ article.commentCount ?? 0 }}</span>
      <span><PixelIcon name="eye" /> {{ article.viewCount ?? 0 }}</span>
      <span v-if="article.readingTime"><PixelIcon name="clock" /> {{ article.readingTime }} 分钟</span>
    </div>
  </div>
</template>

<script setup>
  import { computed } from 'vue';
  import { useRouter } from 'vue-router';
  import { useBlogStore } from '@/stores';
  import { formatDateTime } from '@/utils/date';
  import PixelIcon from './PixelIcon.vue';

  const props = defineProps({
    article: { type: Object, required: true }
  });

  const router = useRouter();
  const blogStore = useBlogStore();
  const fmtDate = formatDateTime;

  const categorySlug = computed(() => (props.article.categoryName ? blogStore.getCategorySlugByName(props.article.categoryName) : ''));
  const tags = computed(() =>
    (props.article.tagNames || []).slice(0, 2).map(name => ({
      name,
      slug: blogStore.getTagSlugByName(name)
    }))
  );

  const goArticle = () => router.push(`/blog/article/${props.article.slug}`);
</script>

<style scoped>
  .post {
    cursor: pointer;
  }
  .post-tag:hover {
    color: var(--sky);
  }
  .post-top {
    display: inline-flex;
    align-items: center;
    height: 22px;
    padding: 0 8px;
    font-size: 12px;
    font-weight: 600;
    background: var(--sun);
    color: #1b2233;
    border: 2px solid var(--line);
  }
</style>
