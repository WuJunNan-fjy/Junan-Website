<template>
  <div v-if="headings.length" class="panel pad">
    <div class="side-title">目录</div>
    <nav class="toc">
      <a v-for="h in headings" :key="h.id" :class="[h.level > 2 ? 'lv3' : 'lv2', { on: activeId === h.id }]" @click="scrollTo(h.id)">{{ h.text }}</a>
    </nav>
  </div>
</template>

<script setup>
  import { ref, watch, nextTick, onMounted, onUnmounted } from 'vue';

  const props = defineProps({
    /** 正文 HTML，变化时重新提取标题 */
    contentHtml: { type: String, default: '' },
    /** 文章标题：正文里若重复出现同名标题则不计入目录 */
    title: { type: String, default: '' }
  });

  const headings = ref([]);
  const activeId = ref('');

  const normalize = s => String(s || '').replace(/\\/g, '').replace(/\s+/g, '');

  const extractHeadings = () => {
    nextTick(() => {
      const el = document.querySelector('.prose');
      if (!el) {
        headings.value = [];
        return;
      }
      const list = [];
      el.querySelectorAll('h1, h2, h3, h4').forEach((node, idx) => {
        const text = node.textContent?.trim() || '';
        // 忽略 markdown 分割线等伪标题，只保留真实标题；正文里重复的文章标题不进目录
        // （标题里可能带 markdown 转义反斜杠，比较前先归一化）
        if (!text || /^-+$/.test(text) || normalize(text) === normalize(props.title)) return;
        const id = node.id || `heading-${idx}`;
        node.id = id;
        list.push({ id, text, level: parseInt(node.tagName.charAt(1), 10) });
      });
      headings.value = list;
      activeId.value = list.length ? list[0].id : '';
      handleScroll();
    });
  };

  const handleScroll = () => {
    const offset = 100;
    for (let i = headings.value.length - 1; i >= 0; i--) {
      const el = document.getElementById(headings.value[i].id);
      if (el && el.getBoundingClientRect().top <= offset) {
        activeId.value = headings.value[i].id;
        return;
      }
    }
    if (headings.value.length) activeId.value = headings.value[0].id;
  };

  const scrollTo = id => {
    const el = document.getElementById(id);
    if (el) el.scrollIntoView({ behavior: 'smooth', block: 'start' });
  };

  watch(() => props.contentHtml, extractHeadings);
  onMounted(() => {
    extractHeadings();
    window.addEventListener('scroll', handleScroll, { passive: true });
  });
  onUnmounted(() => window.removeEventListener('scroll', handleScroll));
</script>
