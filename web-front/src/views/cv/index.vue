<template>
  <div class="cv-page">
    <PageBanner title="简历" :sub="`${info.nickname || 'Junan'} · ${info.tag || 'Java 全栈开发'}`" />

    <div class="wrap cv-wrap">
      <div v-if="!loaded" class="panel pad">
        <div class="sk-line w60" />
        <div class="sk-line w90" />
        <div class="sk-line w40" />
      </div>

      <div v-else class="panel">
        <!-- 头部 -->
        <div class="cv-head">
          <PixelAvatar />
          <div>
            <div class="article-title cv-name">{{ info.nickname || 'Junan' }}</div>
            <div class="muted">{{ info.tag || 'Java 全栈开发' }}</div>
            <div v-if="info.email || info.github || info.website" class="cv-contact">
              <a v-if="info.email" :href="`mailto:${info.email}`">{{ info.email }}</a>
              <a v-if="info.github" :href="info.github" target="_blank" rel="noopener">GitHub</a>
              <a v-if="info.website" :href="normalizeUrl(info.website)" target="_blank" rel="noopener">{{ info.website.replace(/^https?:\/\//, '') }}</a>
            </div>
          </div>
          <div class="cv-actions">
            <router-link class="btn sm" to="/blog/message"><PixelIcon name="mail" /> 联系</router-link>
            <button class="btn sm sun" type="button" @click="printPage"><PixelIcon name="bookmark" /> 打印</button>
          </div>
        </div>

        <!-- 技能 -->
        <div v-if="skills.length" class="cv-sec">
          <h3>技能</h3>
          <div v-for="(list, category) in skillsByCategory" :key="category" class="cv-skill-group">
            <b>{{ category }}</b>
            <div class="stack">
              <span v-for="s in list" :key="s.id" class="tag" :title="s.description || ''">
                {{ s.name }}
                <i class="cv-level">{{ levelText(s.proficiency) }}</i>
              </span>
            </div>
          </div>
        </div>

        <!-- 精选项目 -->
        <div v-if="projectList.length" class="cv-sec">
          <h3>精选项目</h3>
          <div class="cv-projects">
            <div v-for="p in projectList" :key="p.id" class="panel cv-project">
              <div class="card-title">
                <img v-if="p.logo" :src="p.logo" :alt="p.name" class="cv-logo" />
                {{ p.name }}
              </div>
              <p v-if="p.summary" class="card-ex">{{ p.summary }}</p>
              <div v-if="p.techStack" class="stack">
                <span v-for="tech in splitList(p.techStack)" :key="tech" class="tag">{{ tech }}</span>
              </div>
              <div v-if="p.demoUrl || p.githubUrl || p.docUrl" class="cv-project-links">
                <a v-if="p.demoUrl" class="btn sm sun" :href="p.demoUrl" target="_blank" rel="noopener">在线演示</a>
                <a v-if="p.githubUrl" class="btn sm" :href="p.githubUrl" target="_blank" rel="noopener">GitHub</a>
                <a v-if="p.docUrl" class="btn sm" :href="p.docUrl" target="_blank" rel="noopener">文档</a>
              </div>
            </div>
          </div>
        </div>

        <!-- 工作经历 -->
        <div v-if="work.length" class="cv-sec">
          <h3>工作经历</h3>
          <div v-for="item in work" :key="item.id" class="cv-item">
            <div class="h">
              {{ item.title }}
              <span>{{ dateRange(item) }}</span>
            </div>
            <div class="b">
              <p v-if="item.subtitle">{{ item.subtitle }}</p>
              <ul v-if="item.content">
                <li v-for="(line, idx) in lines(item.content)" :key="idx" v-html="formatHighlight(line)" />
              </ul>
            </div>
          </div>
        </div>

        <!-- 教育经历 -->
        <div v-if="education.length" class="cv-sec">
          <h3>教育经历</h3>
          <div v-for="item in education" :key="item.id" class="cv-item">
            <div class="h">
              {{ item.title }}
              <span>{{ dateRange(item) }}</span>
            </div>
            <div class="b">
              <p v-if="item.subtitle">{{ item.subtitle }}</p>
              <ul v-if="item.content">
                <li v-for="(line, idx) in lines(item.content)" :key="idx">{{ line.replace(/^·\s*/, '') }}</li>
              </ul>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
  import { ref, computed, onMounted } from 'vue';
  import { getPersonalInfo } from '@/api/personalInfo';
  import { getExperiences } from '@/api/experience';
  import { getSkills } from '@/api/skill';
  import { getProjectList } from '@/api/project';
  import { formatDate } from '@/utils/date';
  import PageBanner from '@/components/pixel/PageBanner.vue';
  import PixelAvatar from '@/components/pixel/PixelAvatar.vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  const info = ref({});
  const experiences = ref([]);
  const skills = ref([]);
  const projectList = ref([]);
  const loaded = ref(false);

  /* 按 type 拆分经历：0 教育 / 1 工作 / 2 项目 */
  const education = computed(() => experiences.value.filter(e => e.type === 0));
  const work = computed(() => experiences.value.filter(e => e.type === 1));

  /* 技能按分类分组（其他合并到工具） */
  const skillsByCategory = computed(() => {
    const groups = {};
    skills.value.forEach(s => {
      const cat = normalizeCategory(s.category || '其他');
      if (!groups[cat]) groups[cat] = [];
      groups[cat].push(s);
    });
    return groups;
  });

  const normalizeCategory = category => (category === '其他' ? '工具' : category);

  /* 熟练度以后端 tinyint 枚举为准：1-入门 / 2-熟练 / 3-精通 */
  const levelText = p => (p === 3 ? '精通' : p === 2 ? '熟练' : '入门');

  const splitList = text =>
    String(text)
      .split(',')
      .map(s => s.trim())
      .filter(Boolean);

  const lines = text =>
    String(text)
      .split('\n')
      .map(l => l.trim())
      .filter(Boolean);

  /* 将 **text** 加粗 */
  const formatHighlight = text => text.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>');

  /* 后端 LocalDate 可能为数组或字符串 */
  const fmtDate = d => {
    if (!d) return '至今';
    return formatDate(d).slice(0, 7).replace('-', '.');
  };
  const dateRange = e => `${fmtDate(e.startDate)} ~ ${fmtDate(e.endDate)}`;

  const normalizeUrl = url => (/^https?:\/\//.test(url) ? url : `https://${url}`);

  const printPage = () => window.print();

  onMounted(async () => {
    try {
      const [infoRes, expRes, skillRes, projectRes] = await Promise.all([getPersonalInfo(), getExperiences(), getSkills(), getProjectList()]);
      info.value = infoRes.data.data ?? {};
      experiences.value = expRes.data.data ?? [];
      skills.value = skillRes.data.data ?? [];
      projectList.value = projectRes.data.data ?? [];
    } catch (e) {
      console.error('简历数据加载失败', e);
    }
    loaded.value = true;
  });
</script>

<style scoped>
  .cv-wrap {
    padding-top: 36px;
    padding-bottom: 56px;
  }
  .cv-name {
    font-size: 24px;
  }
  .cv-contact {
    display: flex;
    gap: 14px;
    flex-wrap: wrap;
    margin-top: 6px;
    font-size: 12.5px;
    color: var(--sky);
  }
  .cv-contact a:hover {
    text-decoration: underline;
  }
  .cv-actions {
    margin-left: auto;
    display: flex;
    gap: 10px;
    flex-wrap: wrap;
  }
  .cv-level {
    font-style: normal;
    color: var(--muted);
    margin-left: 4px;
  }
  .cv-logo {
    width: 22px;
    height: 22px;
    object-fit: cover;
    border: 2px solid var(--line);
  }
</style>

<style>
  @media print {
    .site-header,
    .site-footer,
    .back-to-top,
    .banner {
      display: none !important;
    }
    body {
      background: #fff;
    }
  }
</style>
