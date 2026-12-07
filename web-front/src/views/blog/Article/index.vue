<template>
  <div class="article-page">
    <PageBanner :title="bannerTitle" :sub="bannerSub" />

    <div class="wrap">
      <!-- 加载骨架 -->
      <div v-if="loading" class="grid">
        <div class="panel pad">
          <div class="sk-line w60" />
          <div class="sk-line w90" />
          <div class="sk-line w90" />
          <div class="sk-line w40" />
        </div>
        <div></div>
      </div>

      <div v-else-if="article" class="grid">
        <div>
          <article class="panel">
            <div class="article-head">
              <h1 class="article-title">{{ article.title }}</h1>
              <div class="article-meta">
                <span><PixelIcon name="calendar" /> {{ fmtDate(article.publishTime) }}</span>
                <span><PixelIcon name="eye" /> {{ article.viewCount ?? 0 }}</span>
                <span><PixelIcon name="comment" /> {{ flatCommentCount }}</span>
                <span v-if="article.readingTime"><PixelIcon name="clock" /> {{ article.readingTime }} 分钟</span>
              </div>
              <div v-if="tags.length" class="article-tags">
                <router-link v-for="t in tags" :key="t.name" class="tag" :to="`/blog/tag/${t.slug}`"># {{ t.name }}</router-link>
              </div>
            </div>

            <!-- AI 摘要 -->
            <div v-if="article.summary" class="article-summary">
              <PixelIcon name="spark" />
              <div>
                <p>{{ article.summary }}</p>
                <span class="muted ai-tip">该文章摘要由 AI 生成</span>
              </div>
            </div>

            <!-- 正文 -->
            <div class="prose" v-html="contentHtml" />

            <div class="article-foot">
              <span class="action-static"><PixelIcon name="heart" /> {{ article.likeCount ?? 0 }}</span>
              <button class="btn sm" type="button" @click="copyLink"><PixelIcon name="link" /> 复制链接</button>
            </div>

            <div v-if="article.prevArticle || article.nextArticle" class="article-nav">
              <router-link v-if="article.prevArticle" class="btn sm" :to="`/blog/article/${article.prevArticle.slug}`">‹ 上一篇：{{ article.prevArticle.title }}</router-link>
              <router-link v-if="article.nextArticle" class="btn sm nav-next" :to="`/blog/article/${article.nextArticle.slug}`">下一篇：{{ article.nextArticle.title }} ›</router-link>
            </div>
          </article>

          <!-- 评论区 -->
          <section class="panel comments">
            <div class="pad comments-head">
              <div class="side-title"><PixelIcon name="comment" /> 评论 {{ flatCommentCount }}</div>
            </div>

            <template v-if="comments.length">
              <div v-for="c in comments" :key="c.id" class="comment">
                <div class="comment-head">
                  <b>{{ c.nickname }}</b>
                  <span v-if="c.isAdminReply" class="c-badge">博主</span>
                  <span>{{ fmtDate(c.createTime) }}</span>
                  <span v-if="c.location && c.location !== 'Unknown'">{{ c.location }}</span>
                </div>
                <div class="comment-body" v-html="c.contentHtml" />
                <div class="comment-foot">
                  <button type="button" @click="startReply(c)"><PixelIcon name="comment" /> 回复</button>
                </div>

                <div v-if="c.children?.length" class="comment-children">
                  <div v-for="child in c.children" :key="child.id" class="comment">
                    <div class="comment-head">
                      <b>{{ child.nickname }}</b>
                      <span v-if="child.isAdminReply" class="c-badge">博主</span>
                      <span v-if="child.parentNickname">回复 @{{ child.parentNickname }}</span>
                      <span>{{ fmtDate(child.createTime) }}</span>
                    </div>
                    <div class="comment-body" v-html="child.contentHtml" />
                    <div class="comment-foot">
                      <button type="button" @click="startReply(child)"><PixelIcon name="comment" /> 回复</button>
                    </div>
                  </div>
                </div>
              </div>
            </template>
            <div v-else class="empty-tip">暂无评论，来抢沙发</div>

            <!-- 评论表单 -->
            <div class="comment-form">
              <div v-if="replyTarget" class="reply-hint">
                回复
                <b>{{ replyTarget.nickname }}</b>
                <a @click="cancelReply">取消</a>
              </div>
              <div class="form-row">
                <input v-model="commentForm.nickname" class="input" placeholder="昵称 *" />
                <input v-model="commentForm.email" class="input" placeholder="邮箱 / QQ号（选填）" />
              </div>
              <textarea ref="commentTextareaRef" v-model="commentForm.content" class="textarea" placeholder="说点什么…"></textarea>
              <EmojiPanel v-if="emojiOpen" @select="insertCommentEmoji" />
              <div class="form-foot">
                <button class="btn sm" type="button" @click="emojiOpen = !emojiOpen"><PixelIcon name="spark" /> 表情</button>
                <label class="form-check"><input v-model="commentForm.isSecret" type="checkbox" /> 悄悄话</label>
                <label class="form-check"><input v-model="commentForm.isMarkdown" type="checkbox" /> Markdown</label>
                <span class="sp"></span>
                <button class="btn sun" type="button" :disabled="submitting" @click="handleSubmitComment">
                  {{ submitting ? '提交中…' : '发布评论' }}
                </button>
              </div>
            </div>
          </section>
        </div>

        <BlogSidebar>
          <TableOfContents :content-html="article.contentHtml || ''" :title="article.title || ''" />
        </BlogSidebar>
      </div>

      <div v-else class="panel empty-tip">文章不存在</div>
    </div>
  </div>
</template>

<script setup>
  import { ref, computed, watch, nextTick, onMounted } from 'vue';
  import { useRoute } from 'vue-router';
  import { useVisitorStore, useBlogStore } from '@/stores';
  import { getArticleBySlug } from '@/api/article';
  import { getCommentTree, submitComment } from '@/api/comment';
  import { formatDateTime } from '@/utils/date';
  import PageBanner from '@/components/pixel/PageBanner.vue';
  import BlogSidebar from '@/components/pixel/BlogSidebar.vue';
  import TableOfContents from '@/components/pixel/TableOfContents.vue';
  import EmojiPanel from '@/components/pixel/EmojiPanel.vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  const route = useRoute();
  const visitorStore = useVisitorStore();
  const blogStore = useBlogStore();
  const fmtDate = formatDateTime;

  const article = ref(null);
  const loading = ref(true);

  /* 评论（新后端仅支持拉取已审核评论树、提交待审核评论） */
  const comments = ref([]);
  const commentForm = ref({ nickname: '', email: '', content: '', isSecret: false, isMarkdown: true });
  const replyTarget = ref(null);
  const submitting = ref(false);
  const emojiOpen = ref(false);
  const commentTextareaRef = ref(null);

  const bannerTitle = computed(() => article.value?.categoryName || '文章');
  const bannerSub = computed(() => (article.value ? fmtDate(article.value.publishTime) : ''));

  const tags = computed(() => (article.value?.tagNames || []).map(name => ({ name, slug: blogStore.getTagSlugByName(name) })));

  const contentHtml = computed(() => {
    if (!article.value?.contentHtml) return '';
    return article.value.contentHtml.replace(/<img(?!\s+loading=)/gi, '<img loading="lazy"');
  });

  const flatCommentCount = computed(() => {
    let count = 0;
    const walk = list => {
      list.forEach(c => {
        count++;
        if (c.children?.length) walk(c.children);
      });
    };
    walk(comments.value);
    return count;
  });

  /* 插入 emoji 到评论文本框光标位置 */
  const insertCommentEmoji = char => {
    const ta = commentTextareaRef.value;
    if (!ta) {
      commentForm.value.content += char;
      return;
    }
    const start = ta.selectionStart;
    const end = ta.selectionEnd;
    const val = commentForm.value.content;
    commentForm.value.content = val.slice(0, start) + char + val.slice(end);
    nextTick(() => {
      const pos = start + char.length;
      ta.setSelectionRange(pos, pos);
      ta.focus();
    });
  };

  const loadComments = async () => {
    if (!article.value) return;
    try {
      const res = await getCommentTree(article.value.id);
      comments.value = res.data.data ?? [];
    } catch {
      comments.value = [];
    }
  };

  const loadArticle = async slug => {
    loading.value = true;
    try {
      const res = await getArticleBySlug(slug);
      article.value = res.data.data;
      document.title = `${article.value.title} - Junan`;
      loadComments();
    } catch {
      article.value = null;
    } finally {
      loading.value = false;
    }
  };

  const handleSubmitComment = async () => {
    const nick = commentForm.value.nickname.trim() || visitorStore.nickname;
    const email = commentForm.value.email.trim();
    const content = commentForm.value.content.trim();
    if (!nick || !content) {
      ElMessage.warning('请填写昵称和内容');
      return;
    }
    submitting.value = true;
    try {
      await submitComment({
        articleId: article.value.id,
        // 回复时带上被回复评论 id；根评论为 null（rootId 由后端推导）
        parentId: replyTarget.value?.id ?? null,
        nickname: nick,
        email: email || '',
        contact: '',
        content,
        isMarkdown: commentForm.value.isMarkdown ? 1 : 0,
        isSecret: commentForm.value.isSecret ? 1 : 0
      });
      // 提交成功后把昵称/邮箱持久化到本地，便于下次自动回填
      visitorStore.nickname = nick;
      visitorStore.email = email;
      // 清空内容框，保留昵称/邮箱；不本地插入未审核评论
      commentForm.value.content = '';
      replyTarget.value = null;
      emojiOpen.value = false;
      ElMessage.success('评论成功，待审核通过后显示');
    } finally {
      submitting.value = false;
    }
  };

  const startReply = c => {
    replyTarget.value = c;
    commentForm.value.nickname = visitorStore.nickname;
    commentForm.value.email = visitorStore.email;
    nextTick(() => commentTextareaRef.value?.focus());
  };
  const cancelReply = () => {
    replyTarget.value = null;
  };

  const copyLink = async () => {
    try {
      await navigator.clipboard.writeText(window.location.href);
      ElMessage.success('链接已复制');
    } catch {
      ElMessage.error('复制失败');
    }
  };

  watch(
    () => route.params.slug,
    slug => {
      if (slug) loadArticle(slug);
    }
  );

  onMounted(async () => {
    // 用本地持久化的访客昵称/邮箱自动回填
    commentForm.value.nickname = visitorStore.nickname;
    commentForm.value.email = visitorStore.email;
    await blogStore.init();
    loadArticle(route.params.slug);
  });
</script>

<style scoped>
  .article-summary {
    display: flex;
    gap: 10px;
    align-items: flex-start;
    margin: 22px 28px 0;
    padding: 12px 16px;
    border: 2px solid var(--line);
    border-left: 4px solid var(--sky);
    background: color-mix(in srgb, var(--sky) 10%, transparent);
    font-size: 13.5px;
    color: var(--ink-2);
  }
  .article-summary .ai-tip {
    display: block;
    margin-top: 4px;
    font-size: 12px;
    text-align: right;
  }
  .article-foot {
    display: flex;
    align-items: center;
    gap: 12px;
    padding: 0 28px 22px;
  }
  .action-static {
    display: inline-flex;
    align-items: center;
    gap: 5px;
    font-size: 13px;
    color: var(--muted);
  }
  .article-nav {
    display: flex;
    justify-content: space-between;
    gap: 12px;
    padding: 0 28px 26px;
    flex-wrap: wrap;
  }
  .article-nav .nav-next {
    margin-left: auto;
  }
  .comments-head {
    border-bottom: 2px solid var(--line);
  }
  .comments-head .side-title {
    margin: 0;
  }
  .comment-children .comment {
    padding: 12px 0;
    border-bottom: 2px dashed var(--line-soft);
  }
  .comment-children .comment:last-child {
    border-bottom: 0;
    padding-bottom: 0;
  }
  .reply-hint {
    display: flex;
    align-items: center;
    gap: 6px;
    margin-bottom: 12px;
    padding: 8px 12px;
    border: 2px solid var(--line);
    background: var(--bg);
    font-size: 13px;
  }
  .reply-hint a {
    margin-left: auto;
    color: var(--muted);
    cursor: pointer;
  }
  .reply-hint a:hover {
    color: var(--sky);
  }

  @media (max-width: 900px) {
    .article-summary {
      margin: 18px 20px 0;
    }
    .article-foot,
    .article-nav {
      padding-left: 20px;
      padding-right: 20px;
    }
  }
</style>
