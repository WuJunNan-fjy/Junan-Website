<template>
  <div class="message-page">
    <PageBanner title="留言板" sub="随便聊两句，看到都会回" />

    <div class="wrap">
      <div class="grid">
        <div>
          <!-- 留言表单 -->
          <div class="panel comment-form msg-form">
            <div class="side-title">写留言</div>
            <div class="form-row">
              <input v-model="form.nickname" class="input" placeholder="昵称 *" />
              <input v-model="form.email" class="input" placeholder="邮箱 / QQ号（选填）" />
            </div>
            <textarea ref="msgTextareaRef" v-model="form.content" class="textarea" placeholder="想说什么都可以…"></textarea>
            <EmojiPanel v-if="emojiOpen" @select="insertMsgEmoji" />
            <div class="form-foot">
              <button class="btn sm" type="button" @click="emojiOpen = !emojiOpen"><PixelIcon name="spark" /> 表情</button>
              <span class="sp"></span>
              <button class="btn sun" type="button" :disabled="submitting" @click="handleSubmit">{{ submitting ? '提交中…' : '发布留言' }}</button>
            </div>
          </div>

          <!-- 留言列表 -->
          <div class="panel">
            <template v-if="loading">
              <div class="sk-line w60" />
              <div class="sk-line w90" />
              <div class="sk-line w40" />
            </template>

            <template v-else-if="messages.length">
              <div v-for="msg in messages" :key="msg.id" class="msg">
                <div class="comment-head">
                  <b>{{ msg.nickname }}</b>
                  <span>{{ fmtDate(msg.createTime) }}</span>
                  <span v-if="msg.address && msg.address !== 'Unknown'">{{ msg.address }}</span>
                </div>
                <div class="comment-body" v-html="msg.contentHtml || msg.content" />

                <!-- 博主回复 -->
                <div v-if="msg.replyHtml || msg.reply" class="msg-reply">
                  <span class="msg-reply-badge">博主回复</span>
                  <div v-html="msg.replyHtml || msg.reply" />
                </div>
              </div>
            </template>

            <div v-else class="empty-tip">还没有留言，来写第一条吧</div>
          </div>
        </div>

        <BlogSidebar />
      </div>
    </div>
  </div>
</template>

<script setup>
  import { ref, onMounted, nextTick } from 'vue';
  import { getMessageList, submitMessage } from '@/api/message';
  import { useVisitorStore } from '@/stores';
  import { formatDateTime } from '@/utils/date';
  import PageBanner from '@/components/pixel/PageBanner.vue';
  import BlogSidebar from '@/components/pixel/BlogSidebar.vue';
  import EmojiPanel from '@/components/pixel/EmojiPanel.vue';
  import PixelIcon from '@/components/pixel/PixelIcon.vue';

  const visitorStore = useVisitorStore();
  const fmtDate = formatDateTime;

  /* 留言为平铺列表（新后端仅返回已回复留言） */
  const messages = ref([]);
  const loading = ref(false);

  const form = ref({ nickname: '', email: '', content: '' });
  const submitting = ref(false);
  const emojiOpen = ref(false);
  const msgTextareaRef = ref(null);

  /* 插入 emoji 到留言文本框光标位置 */
  const insertMsgEmoji = char => {
    const ta = msgTextareaRef.value;
    if (!ta) {
      form.value.content += char;
      return;
    }
    const start = ta.selectionStart;
    const end = ta.selectionEnd;
    const val = form.value.content;
    form.value.content = val.slice(0, start) + char + val.slice(end);
    nextTick(() => {
      const pos = start + char.length;
      ta.setSelectionRange(pos, pos);
      ta.focus();
    });
  };

  /* 纯文本转安全 HTML：先转义特殊字符，再把换行转为 <br> */
  const plainTextToHtml = text =>
    text
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;')
      .replace(/'/g, '&#39;')
      .replace(/\r?\n/g, '<br>');

  const load = async () => {
    loading.value = true;
    try {
      const res = await getMessageList();
      messages.value = res.data.data ?? [];
    } catch {
      messages.value = [];
    } finally {
      loading.value = false;
    }
  };

  const handleSubmit = async () => {
    const nick = form.value.nickname.trim();
    const content = form.value.content.trim();
    if (!nick) return ElMessage.warning('请输入昵称');
    if (!content) return ElMessage.warning('请输入内容');
    submitting.value = true;
    try {
      await submitMessage({
        // 留言板默认留言类型（与数据库默认空串一致）
        type: '',
        nickname: nick,
        contact: '',
        content,
        contentHtml: plainTextToHtml(content),
        email: form.value.email.trim()
      });
      ElMessage.success('留言成功，待回复后展示');
      // 提交成功后持久化昵称/邮箱，便于下次自动回填
      visitorStore.nickname = nick;
      visitorStore.email = form.value.email.trim();
      // 清空表单（不本地插入未审核留言）
      form.value.content = '';
      emojiOpen.value = false;
    } catch {
      /* 错误提示由请求拦截器统一处理 */
    } finally {
      submitting.value = false;
    }
  };

  onMounted(() => {
    // 用本地持久化的访客昵称/邮箱自动回填
    form.value.nickname = visitorStore.nickname || '';
    form.value.email = visitorStore.email || '';
    load();
  });
</script>

<style scoped>
  .msg-form {
    margin-bottom: 22px;
  }
</style>
