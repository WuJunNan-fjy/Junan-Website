<template>
  <div class="links-page">
    <PageBanner title="友链" sub="朋友们的小站，欢迎互换" />

    <div class="wrap links-wrap">
      <template v-if="loading">
        <div class="card-grid">
          <div v-for="i in 6" :key="i" class="panel link-card">
            <span class="link-avatar" style="background: var(--line-soft)"></span>
            <span style="flex: 1">
              <div class="sk-line w60" style="margin: 0 0 8px" />
              <div class="sk-line w90" style="margin: 0" />
            </span>
          </div>
        </div>
      </template>

      <div v-else-if="links.length" class="card-grid">
        <a v-for="(link, i) in links" :key="link.id" class="panel link-card" :href="link.url" target="_blank" rel="noopener noreferrer">
          <span class="link-avatar" :style="{ background: AVATAR_COLORS[i % AVATAR_COLORS.length] }">
            <img v-if="link.avatarUrl" :src="link.avatarUrl" :alt="link.name" loading="lazy" />
            <template v-else>{{ link.name ? link.name.charAt(0) : '?' }}</template>
          </span>
          <span>
            <div class="n">{{ link.name }}</div>
            <div class="d">{{ link.description }}</div>
          </span>
        </a>
      </div>

      <div v-else class="panel empty-tip">暂无友链</div>

      <div class="panel pad apply">
        <div class="side-title">申请友链</div>
        <p class="muted">在留言板留下你的站点名称、地址和一句话简介，我会尽快加上。</p>
        <div class="apply-cta">
          <router-link class="btn sun" to="/blog/message"><PixelIcon name="comment" /> 去留言</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
  import { ref, onMounted } from 'vue';
  import { getFriendLinks } from '@/api/friendLink';
  import PageBanner from '@/components/pixel/PageBanner.vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  const links = ref([]);
  const loading = ref(false);

  const AVATAR_COLORS = ['#2C92E4', '#46A53A', '#F6B93B', '#FF79B4', '#72C448'];

  const load = async () => {
    loading.value = true;
    try {
      const res = await getFriendLinks();
      links.value = res.data.data ?? [];
    } catch {
      links.value = [];
    } finally {
      loading.value = false;
    }
  };

  onMounted(load);
</script>

<style scoped>
  .links-wrap {
    padding-top: 36px;
    padding-bottom: 56px;
  }
  .apply {
    margin-top: 22px;
  }
  .apply-cta {
    margin-top: 14px;
  }
</style>
