<template>
  <el-config-provider :locale="zhCn">
    <div class="site-root" :class="{ 'is-home': isHome }">
      <SiteHeader />
      <router-view />
      <SiteFooter />

      <button v-show="showBackTop" class="back-to-top" type="button" title="回到顶部" @click="scrollToTop">
        <PixelIcon name="chevron" cls="up" />
      </button>
    </div>
  </el-config-provider>
</template>

<script setup>
  import { ref, computed, onMounted, onUnmounted } from 'vue';
  import { useRoute } from 'vue-router';
  import zhCn from 'element-plus/es/locale/lang/zh-cn';
  import SiteHeader from '@/components/pixel/SiteHeader.vue';
  import SiteFooter from '@/components/pixel/SiteFooter.vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';
  import { useThemeStore, useSceneStore, useBlogStore } from '@/stores';

  const route = useRoute();
  const themeStore = useThemeStore();
  const sceneStore = useSceneStore();
  const blogStore = useBlogStore();

  /* 首页顶栏浮在场景上 */
  const isHome = computed(() => route.name === 'site-home');

  /* 回到顶部 */
  const showBackTop = ref(false);
  const onScroll = () => {
    showBackTop.value = window.scrollY > 400;
  };
  const scrollToTop = () => window.scrollTo({ top: 0, behavior: 'smooth' });

  onMounted(() => {
    themeStore.applyTheme();
    themeStore.startClock();
    sceneStore.start();
    blogStore.init();
    window.addEventListener('scroll', onScroll, { passive: true });
  });

  onUnmounted(() => {
    sceneStore.stop();
    window.removeEventListener('scroll', onScroll);
  });
</script>

<style scoped>
  .site-root {
    min-height: 100vh;
    display: flex;
    flex-direction: column;
  }
  .site-root :deep(.up) {
    transform: rotate(-90deg);
  }
</style>
