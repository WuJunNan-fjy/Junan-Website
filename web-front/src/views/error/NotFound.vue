<template>
  <div class="wrap err">
    <div class="err-code">404</div>
    <p>你访问的页面不存在，或者已经被搬走了。</p>
    <router-link class="btn sun" to="/"><PixelIcon name="home" /> 回到主页</router-link>
    <router-link class="btn err-second" to="/blog"><PixelIcon name="arrow" /> 去看文章</router-link>
  </div>
</template>

<script setup>
  import { onMounted } from 'vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  onMounted(() => {
    document.title = '404 - 页面不存在';
  });
</script>

<style scoped>
  .err-second {
    margin-left: 10px;
  }
</style>
