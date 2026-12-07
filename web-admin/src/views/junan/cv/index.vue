<template>
  <ContentWrap>
    <el-form
      ref="formRef"
      v-loading="loading"
      :model="formData"
      :rules="formRules"
      label-width="80px"
      class="max-w-600px"
    >
      <el-form-item label="头像" prop="avatar">
        <UploadImg v-model="formData.avatar" />
      </el-form-item>
      <el-form-item label="昵称" prop="nickname">
        <el-input v-model="formData.nickname" placeholder="请输入昵称" maxlength="20" show-word-limit />
      </el-form-item>
      <el-form-item label="个性标签" prop="tag">
        <el-input v-model="formData.tag" placeholder="请输入个性标签" maxlength="30" show-word-limit />
      </el-form-item>
      <el-form-item label="个人简介" prop="description">
        <el-input
          v-model="formData.description"
          type="textarea"
          :rows="4"
          maxlength="500"
          show-word-limit
          placeholder="请输入个人简介"
        />
      </el-form-item>
      <el-form-item label="网站" prop="website">
        <el-input v-model="formData.website" placeholder="请输入个人网站地址" maxlength="100" />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input v-model="formData.email" placeholder="请输入邮箱" maxlength="50" />
      </el-form-item>
      <el-form-item label="GitHub" prop="github">
        <el-input v-model="formData.github" placeholder="请输入 GitHub 地址" maxlength="100" />
      </el-form-item>
      <el-form-item label="所在地" prop="location">
        <el-input v-model="formData.location" placeholder="请输入所在地" maxlength="50" />
      </el-form-item>
      <el-form-item>
        <el-button
          type="primary"
          :disabled="loading"
          @click="submitForm"
          v-hasPermi="['junan:personal-info:update']"
        >
          <Icon icon="ep:check" class="mr-5px" /> 保存
        </el-button>
        <el-button @click="getInfo"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>
</template>
<script lang="ts" setup>
import * as CvApi from '@/api/junan/cv'

defineOptions({ name: 'JunanCvPersonalInfo' })

const message = useMessage() // 消息弹窗

const loading = ref(false) // 表单的加载中
const formData = ref<CvApi.PersonalInfoSaveReqVO>({
  id: undefined,
  nickname: '',
  tag: '',
  description: '',
  avatar: '',
  website: '',
  email: '',
  github: '',
  location: ''
})
const formRules = reactive({
  nickname: [{ required: true, message: '昵称不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref

/** 加载个人信息（单条） */
const getInfo = async () => {
  loading.value = true
  try {
    const data = await CvApi.getPersonalInfo()
    if (data) {
      formData.value = {
        id: data.id,
        nickname: data.nickname || '',
        tag: data.tag || '',
        description: data.description || '',
        avatar: data.avatar || '',
        website: data.website || '',
        email: data.email || '',
        github: data.github || '',
        location: data.location || ''
      }
    }
  } finally {
    loading.value = false
  }
}

/** 保存 */
const submitForm = async () => {
  if (!formRef.value) return
  const valid = await formRef.value.validate()
  if (!valid) return
  loading.value = true
  try {
    await CvApi.updatePersonalInfo(formData.value)
    message.success('保存成功')
    await getInfo()
  } finally {
    loading.value = false
  }
}

/** 初始化 **/
onMounted(() => {
  getInfo()
})
</script>
