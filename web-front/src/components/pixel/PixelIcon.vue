<template>
  <svg
    v-if="rects.length"
    class="px"
    :class="cls"
    :width="w * scale"
    :height="h * scale"
    :viewBox="`0 0 ${w} ${h}`"
    shape-rendering="crispEdges"
    aria-hidden="true"
  >
    <rect v-for="(r, i) in rects" :key="i" :x="r.x" :y="r.y" width="1" height="1" :fill="r.fill" />
  </svg>
</template>

<script setup>
  import { computed } from 'vue';
  import { PX_ICONS, pxRects } from '@/utils/pixelIcons';

  const props = defineProps({
    name: { type: String, required: true },
    /** 整数倍缩放，保证像素网格对齐 */
    scale: { type: Number, default: 1 },
    cls: { type: String, default: '' }
  });

  const rows = computed(() => PX_ICONS[props.name] || []);
  const w = computed(() => (rows.value[0] ? rows.value[0].length : 0));
  const h = computed(() => rows.value.length);
  const rects = computed(() => pxRects(props.name));
</script>
