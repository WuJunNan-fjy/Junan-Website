<template>
  <ContentWrap title="给我留言">
    <el-form :model="form" :rules="rules" ref="formRef" label-width="80px" class="max-w-600px">
      <el-form-item label="昵称" prop="nickname">
        <el-input v-model="form.nickname" placeholder="请输入昵称（选填）" />
      </el-form-item>
      <el-form-item label="联系方式" prop="contact">
        <el-input v-model="form.contact" placeholder="微信 / QQ / 手机（选填）" />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input v-model="form.email" placeholder="邮箱（选填，用于接收回复）" />
      </el-form-item>
      <el-form-item label="留言内容" prop="content">
        <el-input
          v-model="form.content"
          type="textarea"
          :rows="5"
          placeholder="说点什么吧～"
          maxlength="2000"
          show-word-limit
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" :loading="submitting" @click="submit">提交留言</el-button>
        <el-button @click="resetForm">重置</el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>
</template>

<script lang="ts" setup>
import { useMessage } from '@/hooks/web/useMessage'
import * as MessageApi from '@/api/junan'

const message = useMessage() // 消息弹窗
const formRef = ref()
const submitting = ref(false)
const form = reactive({
  type: 'message',
  nickname: '',
  contact: '',
  email: '',
  content: '',
  contentHtml: ''
})

const rules = {
  content: [{ required: true, message: '留言内容不能为空', trigger: 'blur' }]
}

const submit = async () => {
  await formRef.value?.validate()
  submitting.value = true
  try {
    // 这里演示直接以纯文本提交；若前端用 Markdown 编辑器渲染，可把 HTML 放入 contentHtml
    await MessageApi.submitMessage({ ...form })
    message.success('留言提交成功，感谢你的反馈！')
    resetForm()
  } finally {
    submitting.value = false
  }
}

const resetForm = () => {
  formRef.value?.resetFields()
  form.content = ''
}
</script>
