<template>
  <Dialog v-model="dialogVisible" :title="dialogTitle" width="900">
    <el-form
      ref="formRef"
      v-loading="formLoading"
      :model="formData"
      :rules="formRules"
      label-width="80px"
    >
      <el-form-item label="标题" prop="title">
        <el-input v-model="formData.title" placeholder="请输入文章标题" />
      </el-form-item>
      <el-form-item label="Slug" prop="slug">
        <el-input v-model="formData.slug" placeholder="留空则根据标题自动生成" />
      </el-form-item>
      <el-form-item label="摘要" prop="summary">
        <el-input
          v-model="formData.summary"
          type="textarea"
          :rows="3"
          maxlength="500"
          show-word-limit
          placeholder="请输入文章摘要"
        />
      </el-form-item>
      <el-form-item label="封面" prop="coverImage">
        <UploadImg v-model="formData.coverImage" />
      </el-form-item>
      <el-form-item label="分类" prop="categoryId">
        <el-select v-model="formData.categoryId" placeholder="请选择分类" clearable class="!w-240px">
          <el-option
            v-for="item in categoryList"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="标签" prop="tagIds">
        <el-select
          v-model="formData.tagIds"
          placeholder="请选择标签"
          multiple
          clearable
          class="!w-400px"
        >
          <el-option v-for="item in tagList" :key="item.id" :label="item.name" :value="item.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="正文" prop="contentHtml">
        <Editor v-model="formData.contentHtml" height="350px" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button :disabled="formLoading" type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script lang="ts" setup>
import * as ArticleApi from '@/api/junan/article'

defineOptions({ name: 'JunanArticleForm' })

const message = useMessage() // 消息弹窗

const dialogVisible = ref(false) // 弹窗的是否展示
const dialogTitle = ref('') // 弹窗的标题
const formLoading = ref(false) // 表单的加载中
const formType = ref('') // 表单的类型：create - 新增；update - 修改
const formData = ref<ArticleApi.ArticleSaveReqVO>({
  id: undefined,
  title: '',
  slug: '',
  summary: '',
  coverImage: '',
  contentHtml: '',
  categoryId: undefined,
  tagIds: []
})
const formRules = reactive({
  title: [{ required: true, message: '文章标题不能为空', trigger: 'blur' }]
})
const formRef = ref() // 表单 Ref
const categoryList = ref<ArticleApi.ArticleCategoryVO[]>([]) // 分类下拉数据
const tagList = ref<ArticleApi.ArticleTagVO[]>([]) // 标签下拉数据

/** 打开弹窗 */
const open = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新建文章' : '编辑文章'
  formType.value = type
  resetForm()
  // 加载分类、标签下拉数据
  categoryList.value = await ArticleApi.getArticleCategoryList()
  tagList.value = await ArticleApi.getArticleTagList()
  // 修改时，设置数据
  if (id) {
    formLoading.value = true
    try {
      formData.value = await ArticleApi.getArticle(id)
    } finally {
      formLoading.value = false
    }
  }
}
defineExpose({ open }) // 提供 open 方法，用于打开弹窗

/** 提交表单 */
const emit = defineEmits(['success']) // 定义 success 事件，用于操作成功后的回调
const submitForm = async () => {
  // 校验表单
  if (!formRef.value) return
  const valid = await formRef.value.validate()
  if (!valid) return
  // 提交请求
  formLoading.value = true
  try {
    const data = { ...formData.value, contentMarkdown: undefined } as ArticleApi.ArticleSaveReqVO
    if (formType.value === 'create') {
      await ArticleApi.createArticle(data)
      message.success('创建成功')
    } else {
      await ArticleApi.updateArticle(data)
      message.success('修改成功')
    }
    dialogVisible.value = false
    // 发送操作成功的事件
    emit('success')
  } finally {
    formLoading.value = false
  }
}

/** 重置表单 */
const resetForm = () => {
  formData.value = {
    id: undefined,
    title: '',
    slug: '',
    summary: '',
    coverImage: '',
    contentHtml: '',
    categoryId: undefined,
    tagIds: []
  }
  formRef.value?.resetFields()
}
</script>
