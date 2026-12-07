<template>
  <div class="avatar">
    <PixelIcon :name="frame" :scale="5" />
  </div>
</template>

<script setup>
  import { ref, computed, onMounted, onUnmounted } from 'vue';
  import PixelIcon from './PixelIcon.vue';

  /* 眨眼 + 挥手序列（配合 CSS 的上下浮动） */
  const SEQ = ['person', 'person', 'person', 'person', 'person_blink', 'person', 'person', 'person', 'person_wave', 'person_wave', 'person', 'person', 'person', 'person', 'person'];

  const idx = ref(0);
  const frame = computed(() => SEQ[idx.value]);

  let timer = null;
  onMounted(() => {
    timer = setInterval(() => {
      idx.value = (idx.value + 1) % SEQ.length;
    }, 260);
  });
  onUnmounted(() => clearInterval(timer));
</script>
