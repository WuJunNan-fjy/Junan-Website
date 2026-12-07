<template>
  <div class="wrap err">
    <div class="err-code">403</div>
    <p>这个页面需要登录后才能访问。</p>
    <router-link class="btn sun" to="/"><PixelIcon name="home" /> 回到主页</router-link>
    <router-link class="btn err-second" to="/blog"><PixelIcon name="arrow" /> 去看文章</router-link>
  </div>
</template>

<script setup>
  import { onMounted } from 'vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  onMounted(() => {
    document.title = '403 - 访问受限';
  });
</script>

<style scoped>
  .err-second {
    margin-left: 10px;
  }
</style>
