<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form
      class="-mb-15px"
      :model="queryParams"
      ref="queryFormRef"
      :inline="true"
      label-width="68px"
    >
      <el-form-item label="文章标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入文章标题"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="分类" prop="categoryId">
        <el-select
          v-model="queryParams.categoryId"
          placeholder="请选择分类"
          clearable
          class="!w-240px"
        >
          <el-option
            v-for="item in categoryList"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="isPublished">
        <el-select
          v-model="queryParams.isPublished"
          placeholder="请选择状态"
          clearable
          class="!w-240px"
        >
          <el-option label="已发布" :value="1" />
          <el-option label="草稿" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item label="是否置顶" prop="isTop">
        <el-select v-model="queryParams.isTop" placeholder="请选择" clearable class="!w-240px">
          <el-option label="置顶" :value="1" />
          <el-option label="不置顶" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item label="创建时间" prop="createTime">
        <el-date-picker
          v-model="queryParams.createTime"
          value-format="YYYY-MM-DD HH:mm:ss"
          type="daterange"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          :default-time="[new Date('1 00:00:00'), new Date('1 23:59:59')]"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          @click="openForm('create')"
          v-hasPermi="['junan:article:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新建文章
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column label="编号" align="center" prop="id" width="80" />
      <el-table-column label="封面" align="center" prop="coverImage" width="100">
        <template #default="scope">
          <el-image
            v-if="scope.row.coverImage"
            :src="scope.row.coverImage"
            class="h-50px w-80px"
            fit="cover"
            :preview-src-list="[scope.row.coverImage]"
            preview-teleported
          />
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column
        label="标题"
        align="left"
        prop="title"
        min-width="200"
        show-overflow-tooltip
      />
      <el-table-column label="分类" align="center" prop="categoryName" width="120">
        <template #default="scope">{{ scope.row.categoryName || '-' }}</template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="isPublished" width="90">
        <template #default="scope">
          <el-tag v-if="scope.row.isPublished === 1" type="success">已发布</el-tag>
          <el-tag v-else type="info">草稿</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="置顶" align="center" prop="isTop" width="80">
        <template #default="scope">
          <el-tag v-if="scope.row.isTop === 1" type="warning">置顶</el-tag>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="浏览" align="center" prop="viewCount" width="80" />
      <el-table-column label="评论" align="center" prop="commentCount" width="80" />
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        width="180"
        :formatter="dateFormatter"
      />
      <el-table-column label="操作" align="center" width="240" fixed="right">
        <template #default="scope">
          <el-button
            link
            type="primary"
            @click="openForm('update', scope.row.id)"
            v-hasPermi="['junan:article:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            :type="scope.row.isPublished === 1 ? 'warning' : 'success'"
            @click="handlePublish(scope.row)"
            v-hasPermi="['junan:article:update']"
          >
            {{ scope.row.isPublished === 1 ? '取消发布' : '发布' }}
          </el-button>
          <el-button
            link
            :type="scope.row.isTop === 1 ? 'warning' : 'primary'"
            @click="handleTop(scope.row)"
            v-hasPermi="['junan:article:update']"
          >
            {{ scope.row.isTop === 1 ? '取消置顶' : '置顶' }}
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['junan:article:delete']"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>

  <!-- 表单弹窗：新建/编辑 -->
  <ArticleForm ref="formRef" @success="getList" />
</template>
<script lang="ts" setup>
import { dateFormatter } from '@/utils/formatTime'
import * as ArticleApi from '@/api/junan/article'
import ArticleForm from './ArticleForm.vue'

defineOptions({ name: 'JunanArticle' })

const message = useMessage() // 消息弹窗

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref<ArticleApi.ArticleVO[]>([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  title: '',
  categoryId: undefined,
  isPublished: undefined,
  isTop: undefined,
  createTime: []
})
const queryFormRef = ref() // 搜索的表单
const categoryList = ref<ArticleApi.ArticleCategoryVO[]>([]) // 分类下拉数据

/** 查询文章列表 */
const getList = async () => {
  loading.value = true
  try {
    const { createTime, ...rest } = queryParams
    const data = await ArticleApi.getArticlePage({
      ...rest,
      beginTime: createTime?.[0],
      endTime: createTime?.[1]
    })
    list.value = data.list
    total.value = data.total
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields()
  handleQuery()
}

/** 新建/编辑操作 */
const formRef = ref()
const openForm = (type: string, id?: number) => {
  formRef.value.open(type, id)
}

/** 发布/取消发布操作 */
const handlePublish = async (row: ArticleApi.ArticleVO) => {
  const next = row.isPublished === 1 ? 0 : 1
  await ArticleApi.publishArticle({ id: row.id, isPublished: next })
  message.success(next === 1 ? '发布成功' : '已取消发布')
  await getList()
}

/** 置顶/取消置顶操作 */
const handleTop = async (row: ArticleApi.ArticleVO) => {
  const next = row.isTop === 1 ? 0 : 1
  await ArticleApi.topArticle({ id: row.id, isTop: next })
  message.success(next === 1 ? '置顶成功' : '已取消置顶')
  await getList()
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    // 删除的二次确认
    await message.delConfirm()
    // 发起删除
    await ArticleApi.deleteArticle([id])
    message.success('删除成功')
    // 刷新列表
    await getList()
  } catch {}
}

/** 初始化 **/
onMounted(async () => {
  await getList()
  categoryList.value = await ArticleApi.getArticleCategoryList()
})
</script>
