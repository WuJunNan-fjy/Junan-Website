<template>
  <div>
    <div class="posts">
      <template v-if="loading">
        <div v-for="i in 3" :key="i" class="post">
          <div class="sk-line w40" />
          <div class="sk-line w90" />
          <div class="sk-line w60" />
        </div>
      </template>
      <template v-else-if="articles.length">
        <PostItem v-for="a in articles" :key="a.id" :article="a" />
      </template>
      <div v-else class="empty-tip">{{ emptyText }}</div>
    </div>

    <div v-if="pages > 1" class="pager">
      <button type="button" :disabled="page <= 1" @click="$emit('page-change', page - 1)">‹</button>
      <button v-for="p in pages" :key="p" type="button" :class="{ on: p === page }" @click="$emit('page-change', p)">{{ p }}</button>
      <button type="button" :disabled="page >= pages" @click="$emit('page-change', page + 1)">›</button>
    </div>
  </div>
</template>

<script setup>
  import { computed } from 'vue';
  import PostItem from './PostItem.vue';

  const props = defineProps({
    articles: { type: Array, default: () => [] },
    total: { type: Number, default: 0 },
    page: { type: Number, default: 1 },
    pageSize: { type: Number, default: 10 },
    loading: { type: Boolean, default: false },
    emptyText: { type: String, default: '没有找到符合条件的文章。' }
  });

  defineEmits(['page-change']);

  const pages = computed(() => Math.max(1, Math.ceil(props.total / props.pageSize)));
</script>

<style scoped>
  .post {
    cursor: default;
  }
</style>
