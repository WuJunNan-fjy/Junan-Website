<template>
  <canvas ref="canvasRef" :class="kind === 'hero' ? 'hero-img' : 'banner-img'" width="384" height="216" />
</template>

<script setup>
  import { ref, watch, onMounted, onUnmounted } from 'vue';
  import { createHeroScene } from '@/utils/heroScene';
  import { useSceneStore } from '@/stores';

  defineProps({
    /** hero：首页大图；banner：子页面横幅 */
    kind: { type: String, default: 'hero' }
  });

  const sceneStore = useSceneStore();
  const canvasRef = ref(null);

  let scene = null;
  let token = 0;

  const mount = () => {
    const current = ++token;
    scene?.stop();
    scene = null;
    const src = sceneStore.src;
    const mode = sceneStore.mode;
    const fx = sceneStore.fx;
    const image = new Image();
    image.onload = () => {
      if (current !== token || !canvasRef.value) return;
      scene = createHeroScene(canvasRef.value, image, mode, { paused: !sceneStore.anim, fx });
    };
    image.src = src;
  };

  onMounted(mount);
  watch(() => [sceneStore.src, sceneStore.mode, sceneStore.fx], mount);
  watch(
    () => sceneStore.anim,
    v => scene?.setPaused(!v)
  );
  onUnmounted(() => {
    token++;
    scene?.stop();
    scene = null;
  });
</script>
