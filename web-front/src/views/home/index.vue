<template>
  <div class="home-page">
    <!-- ============ Hero ============ -->
    <section class="hero">
      <PixelScene kind="hero" />
      <div class="hero-text">
        <div class="wrap">
          <span class="hero-eyebrow"><PixelIcon name="spark" /> {{ role }}</span>
          <h1>做题十年，<br />写代码四年。</h1>
          <p class="hero-sub">{{ intro }}</p>
          <div class="cta">
            <router-link class="btn sun" to="/blog"><PixelIcon name="arrow" /> 看看文章</router-link>
            <router-link class="btn on-dark" to="/blog/about"><PixelIcon name="user" /> 关于我</router-link>
          </div>
        </div>
      </div>

      <!-- 背景切换器：四季 + 晴空，默认自动轮播 -->
      <div class="bg-switch">
        <span class="bg-label">背景</span>
        <button v-for="b in BACKGROUNDS" :key="b.id" class="bg-opt" :class="{ on: b.id === sceneStore.bgId }" type="button" @click="sceneStore.pick(b.id)">{{ b.label }}</button>
        <button class="bg-opt" :class="{ on: sceneStore.auto }" type="button" title="四季背景自动轮播" @click="sceneStore.toggleAuto">自动</button>
      </div>

      <button class="btn sm on-dark anim-toggle" type="button" @click="sceneStore.toggleAnim">
        <PixelIcon :name="sceneStore.anim ? 'pause' : 'play'" />
        {{ sceneStore.anim ? '暂停动画' : '开启动画' }}
      </button>
    </section>

    <div class="wrap">
      <!-- ============ 统计条 ============ -->
      <div class="stats-row">
        <div class="panel stat"><b>{{ articleTotal }}</b><span>文章</span></div>
        <div class="panel stat"><b>{{ blogStore.categories.length }}</b><span>分类</span></div>
        <div class="panel stat"><b>{{ blogStore.tags.length }}</b><span>标签</span></div>
        <div class="panel stat"><b>{{ messageCount }}</b><span>留言</span></div>
      </div>

      <!-- ============ 最新文章 ============ -->
      <section class="sec">
        <div class="sec-title">
          最新文章
          <router-link class="more" to="/blog">全部 <PixelIcon name="arrow" /></router-link>
        </div>
        <div v-if="articles.length" class="card-grid">
          <router-link v-for="a in articles" :key="a.id" class="panel card" :to="`/blog/article/${a.slug}`">
            <div class="card-meta">
              <span>{{ fmtDate(a.publishTime) }}</span>
              <span v-if="a.categoryName" class="chip">{{ a.categoryName }}</span>
            </div>
            <h3 class="card-title">{{ a.title }}</h3>
            <p v-if="a.summary" class="card-ex">{{ a.summary }}</p>
          </router-link>
        </div>
        <div v-else class="panel empty-tip">还没有发布文章</div>
      </section>

      <!-- ============ 社交 ============ -->
      <section v-if="socials.length" class="sec">
        <div class="sec-title">社交</div>
        <div class="card-grid">
          <a v-for="(s, i) in socials" :key="s.id" class="panel link-card" :href="s.link" target="_blank" rel="noreferrer">
            <span class="link-avatar" :style="{ background: AVATAR_COLORS[i % AVATAR_COLORS.length] }">{{ s.name ? s.name.charAt(0) : '?' }}</span>
            <span>
              <div class="n">{{ s.name }}</div>
              <div class="d">{{ hostOf(s.link) }}</div>
            </span>
          </a>
        </div>
      </section>

      <!-- ============ 逛逛 ============ -->
      <section class="sec" style="padding-bottom: 56px">
        <div class="sec-title">逛逛</div>
        <div class="card-grid">
          <router-link v-for="t in TILES" :key="t.to" class="panel card" :to="t.to">
            <div class="card-title"><PixelIcon :name="t.icon" :scale="2" /> {{ t.name }}</div>
            <p class="card-ex">{{ t.desc }}</p>
          </router-link>
        </div>
      </section>
    </div>
  </div>
</template>

<script setup>
  import { ref, computed, onMounted } from 'vue';
  import { getArticlePage } from '@/api/article';
  import { getMessageList } from '@/api/message';
  import { getSocialMediaList } from '@/api/socialMedia';
  import { useBlogStore, useSceneStore, BACKGROUNDS } from '@/stores';
  import { formatDateTime } from '@/utils/date';
  import PixelScene from '@/components/pixel/PixelScene.vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  const blogStore = useBlogStore();
  const sceneStore = useSceneStore();
  const fmtDate = formatDateTime;

  const articles = ref([]);
  const articleTotal = ref(0);
  const messageCount = ref(0);
  const socials = ref([]);

  const AVATAR_COLORS = ['#2C92E4', '#46A53A', '#F6B93B', '#FF79B4', '#72C448'];

  const TILES = [
    { to: '/blog/archive', name: '归档', desc: '按年月翻旧账', icon: 'calendar' },
    { to: '/blog/links', name: '友链', desc: '朋友们的小站', icon: 'link' },
    { to: '/blog/message', name: '留言', desc: '随便聊两句', icon: 'comment' },
    { to: '/bookmarks', name: '书签', desc: '常用网站收藏', icon: 'bookmark' },
    { to: '/cv', name: '简历', desc: '经历与技能', icon: 'user' },
    { to: '/blog/about', name: '关于', desc: '这个博客的故事', icon: 'spark' }
  ];

  const info = computed(() => blogStore.personalInfo || {});
  const role = computed(() => info.value.tag || 'Java 全栈开发｜后端工程师');
  const intro = computed(() => info.value.description || '做题十年，写代码四年 —— 技术沉淀、踩坑心得、生活碎片与胡言乱语。');

  const hostOf = link => {
    try {
      return new URL(link).hostname.replace(/^www\./, '');
    } catch {
      return link;
    }
  };

  onMounted(async () => {
    await blogStore.init();
    const [artRes, msgRes, socRes] = await Promise.allSettled([getArticlePage({ pageNo: 1, pageSize: 3 }), getMessageList(), getSocialMediaList()]);
    if (artRes.status === 'fulfilled') {
      articles.value = artRes.value.data.data?.list ?? [];
      articleTotal.value = artRes.value.data.data?.total ?? 0;
    }
    if (msgRes.status === 'fulfilled') {
      messageCount.value = (msgRes.value.data.data ?? []).length;
    }
    if (socRes.status === 'fulfilled') {
      socials.value = socRes.value.data.data ?? [];
    }
  });
</script>
