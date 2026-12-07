<template>
  <section class="banner">
    <PixelScene kind="banner" />
    <div class="banner-text">
      <div class="wrap">
        <h1>{{ title }}</h1>
        <p v-if="sub">{{ sub }}</p>
      </div>
    </div>
  </section>
</template>

<script setup>
  import PixelScene from './PixelScene.vue';

  defineProps({
    title: { type: String, default: '' },
    sub: { type: String, default: '' }
  });
</script>
