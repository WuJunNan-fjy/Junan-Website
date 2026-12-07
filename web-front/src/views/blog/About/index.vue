<template>
  <div class="about-page">
    <PageBanner title="关于" sub="这个博客的故事" />

    <div class="wrap">
      <div class="grid">
        <div class="panel pad about">
          <div class="side-title">我是谁</div>
          <p>{{ info.nickname || 'Junan' }}，{{ info.tag || 'Java + Vue 全栈开发者' }}。{{ info.description }}</p>
          <p>这个博客主要记录我在实际项目里踩过的坑和沉淀下来的做法，偏向后端与工程化，偶尔也写点生活碎片。</p>

          <div class="side-title gap">时间线</div>
          <div class="timeline">
            <div v-for="t in TIMELINE" :key="t.y" class="tl-item">
              <span class="y">{{ t.y }}</span>
              <span class="t">{{ t.t }}</span>
            </div>
          </div>

          <div class="side-title gap">常用技术</div>
          <div class="stack">
            <span v-for="s in STACK" :key="s" class="tag">{{ s }}</span>
          </div>

          <div class="side-title gap">联系我</div>
          <div class="contact-list">
            <div v-if="info.email" class="tl-item">
              <span class="y">邮箱</span>
              <a class="t link" :href="`mailto:${info.email}`">{{ info.email }}</a>
            </div>
            <div v-if="info.github" class="tl-item">
              <span class="y">GitHub</span>
              <a class="t link" :href="info.github" target="_blank" rel="noopener">{{ info.github }}</a>
            </div>
            <div class="tl-item">
              <span class="y">留言板</span>
              <router-link class="t link" to="/blog/message">去留言板看看 →</router-link>
            </div>
          </div>

          <div class="side-title gap">版权声明</div>
          <p>
            本博客所有原创文章采用
            <b>CC BY-NC-SA 4.0</b>
            协议。转载请注明来源，禁止商业使用。
          </p>

          <div class="cta">
            <router-link class="btn sun" to="/cv"><PixelIcon name="user" /> 看简历</router-link>
            <router-link class="btn" to="/blog/message"><PixelIcon name="mail" /> 留言</router-link>
            <router-link class="btn" to="/blog/links"><PixelIcon name="link" /> 友链</router-link>
          </div>
        </div>

        <BlogSidebar />
      </div>
    </div>
  </div>
</template>

<script setup>
  import { computed, onMounted } from 'vue';
  import { useBlogStore } from '@/stores';
  import PageBanner from '@/components/pixel/PageBanner.vue';
  import BlogSidebar from '@/components/pixel/BlogSidebar.vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  const blogStore = useBlogStore();
  const info = computed(() => blogStore.personalInfo || {});

  const TIMELINE = [
    { y: '2026', t: '重建博客，换成现在这套像素风' },
    { y: '2024', t: '开始写 Agent 相关项目，记录工程实践' },
    { y: '2022', t: '做 OA / 流程 / 文档类企业系统' },
    { y: '2019', t: '开始写代码' }
  ];

  const STACK = ['Java', 'Spring Boot', 'MyBatis', 'Vue 3', 'React', 'TypeScript', 'MySQL', 'Redis', 'Electron', 'Three.js'];

  onMounted(() => blogStore.init());
</script>

<style scoped>
  .gap {
    margin-top: 24px;
  }
  .link {
    color: var(--sky);
  }
  .link:hover {
    text-decoration: underline;
  }
  .cta {
    margin-top: 24px;
    display: flex;
    gap: 12px;
    flex-wrap: wrap;
  }
</style>
