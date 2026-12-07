<template>
  <footer class="site-footer">
    <div class="wrap foot">
      <span>&copy; {{ yearText }} Junan. All rights reserved.</span>
      <span v-if="gonganBeian || icpBeian">
        <template v-if="gonganBeian">{{ gonganBeian }} · </template>
        <a v-if="icpBeian" href="https://beian.miit.gov.cn/" target="_blank" rel="noopener noreferrer">{{ icpBeian }}</a>
      </span>
      <span class="links">
        <router-link to="/">主页</router-link>
        <router-link to="/blog">博客</router-link>
        <router-link to="/bookmarks">书签</router-link>
        <router-link to="/cv">简历</router-link>
        <a :href="rssFeedUrl" target="_blank" rel="noopener">RSS</a>
      </span>
    </div>
  </footer>
</template>

<script setup>
  import { ref, computed, onMounted } from 'vue';
  import { getConfigByKey } from '@/api/systemConfig';

  const icpBeian = ref('');
  const gonganBeian = ref('');
  const startYear = ref('');
  const currentYear = new Date().getFullYear();
  const rssFeedUrl = '/app-api/junan/feed/rss.xml';

  const yearText = computed(() => (startYear.value && Number(startYear.value) < currentYear ? `${startYear.value}-${currentYear}` : String(currentYear)));

  onMounted(async () => {
    try {
      const [icp, gongan, start] = await Promise.all([getConfigByKey('icp-beian').catch(() => null), getConfigByKey('gongan-beian').catch(() => null), getConfigByKey('start-time').catch(() => null)]);
      icpBeian.value = icp?.data?.data || '';
      gonganBeian.value = gongan?.data?.data || '';
      const sv = start?.data?.data || '';
      startYear.value = sv ? String(sv).split('-')[0] : '';
    } catch {
      /* 备案信息取不到时页脚只显示版权 */
    }
  });
</script>
