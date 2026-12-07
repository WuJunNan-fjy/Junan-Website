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
      <el-form-item label="文章" prop="articleId">
        <el-select
          v-model="queryParams.articleId"
          placeholder="请选择文章"
          clearable
          filterable
          class="!w-240px"
        >
          <el-option
            v-for="item in articleOptions"
            :key="item.id"
            :label="item.title"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="昵称" prop="nickname">
        <el-input
          v-model="queryParams.nickname"
          placeholder="请输入昵称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="审核状态" prop="isApproved">
        <el-select
          v-model="queryParams.isApproved"
          placeholder="请选择状态"
          clearable
          class="!w-240px"
        >
          <el-option label="待审核" :value="0" />
          <el-option label="已通过" :value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="评论时间" prop="createTime">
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
          type="danger"
          :disabled="checkedIds.length === 0"
          @click="handleDeleteBatch"
          v-hasPermi="['junan:article-comment:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list" @selection-change="handleRowCheckboxChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="编号" align="center" prop="id" width="80" />
      <el-table-column label="文章" align="center" prop="articleId" width="180" show-overflow-tooltip>
        <template #default="scope">
          {{ articleTitleMap[scope.row.articleId] || ('#' + scope.row.articleId) }}
        </template>
      </el-table-column>
      <el-table-column label="昵称" align="center" prop="nickname" width="120" />
      <el-table-column
        label="评论内容"
        align="left"
        prop="content"
        min-width="220"
        show-overflow-tooltip
      />
      <el-table-column label="审核状态" align="center" prop="isApproved" width="100">
        <template #default="scope">
          <el-tag v-if="scope.row.isApproved === 1" type="success">已通过</el-tag>
          <el-tag v-else type="warning">待审核</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="管理员" align="center" prop="isAdminReply" width="90">
        <template #default="scope">
          <el-tag v-if="scope.row.isAdminReply === 1" type="primary">回复</el-tag>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="归属地" align="center" prop="location" width="120" show-overflow-tooltip />
      <el-table-column
        label="评论时间"
        align="center"
        prop="createTime"
        width="180"
        :formatter="dateFormatter"
      />
      <el-table-column label="操作" align="center" width="180" fixed="right">
        <template #default="scope">
          <el-button
            link
            :type="scope.row.isApproved === 1 ? 'warning' : 'success'"
            @click="handleApprove(scope.row)"
            v-hasPermi="['junan:article-comment:update']"
          >
            {{ scope.row.isApproved === 1 ? '拒绝' : '通过' }}
          </el-button>
          <el-button link type="info" @click="openDetail(scope.row)">详情</el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['junan:article-comment:delete']"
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

  <!-- 详情弹窗 -->
  <Dialog v-model="detailVisible" title="评论详情" width="640px">
    <el-descriptions :column="1" border>
      <el-descriptions-item label="文章">
        {{ articleTitleMap[detailRow?.articleId ?? 0] || detailRow?.articleId }}
      </el-descriptions-item>
      <el-descriptions-item label="昵称">{{ detailRow?.nickname }}</el-descriptions-item>
      <el-descriptions-item label="邮箱">{{ detailRow?.email || '-' }}</el-descriptions-item>
      <el-descriptions-item label="联系方式">{{ detailRow?.contact || '-' }}</el-descriptions-item>
      <el-descriptions-item label="归属地">{{ detailRow?.location || '-' }}</el-descriptions-item>
      <el-descriptions-item label="系统/浏览器">
        {{ detailRow?.os }} / {{ detailRow?.browser }}
      </el-descriptions-item>
      <el-descriptions-item label="父评论人" v-if="detailRow?.parentNickname">
        {{ detailRow?.parentNickname }}
      </el-descriptions-item>
      <el-descriptions-item label="评论内容">
        <div v-html="detailRow?.contentHtml || detailRow?.content"></div>
      </el-descriptions-item>
      <el-descriptions-item label="评论时间">
        {{ detailRow?.createTime ? formatDate(detailRow.createTime) : '-' }}
      </el-descriptions-item>
    </el-descriptions>
  </Dialog>
</template>
<script lang="ts" setup>
import { dateFormatter, formatDate } from '@/utils/formatTime'
import * as ArticleApi from '@/api/junan/article'

defineOptions({ name: 'JunanArticleComment' })

const message = useMessage() // 消息弹窗

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref<ArticleApi.ArticleCommentVO[]>([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  articleId: undefined,
  nickname: '',
  isApproved: undefined,
  createTime: []
})
const queryFormRef = ref() // 搜索的表单

// 文章下拉与标题映射（后端评论分页返回不含文章标题，前端映射展示）
const articleOptions = ref<ArticleApi.ArticleVO[]>([])
const articleTitleMap = computed<Record<number, string>>(() => {
  const map: Record<number, string> = {}
  articleOptions.value.forEach((item) => (map[item.id] = item.title))
  return map
})

/** 查询评论列表 */
const getList = async () => {
  loading.value = true
  try {
    const { createTime, ...rest } = queryParams
    const data = await ArticleApi.getArticleCommentPage({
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

/** 审核操作（通过/拒绝切换） */
const handleApprove = async (row: ArticleApi.ArticleCommentVO) => {
  const next = row.isApproved === 1 ? 0 : 1
  await ArticleApi.updateArticleComment({ id: row.id, isApproved: next })
  message.success(next === 1 ? '已通过' : '已拒绝')
  await getList()
}

/** 详情操作 */
const detailVisible = ref(false)
const detailRow = ref<ArticleApi.ArticleCommentVO | null>(null)
const openDetail = (row: ArticleApi.ArticleCommentVO) => {
  detailRow.value = row
  detailVisible.value = true
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    await message.delConfirm()
    await ArticleApi.deleteArticleComment([id])
    message.success('删除成功')
    await getList()
  } catch {}
}

/** 批量删除按钮操作 */
const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (rows: ArticleApi.ArticleCommentVO[]) => {
  checkedIds.value = rows.map((row) => row.id)
}

const handleDeleteBatch = async () => {
  try {
    await message.delConfirm()
    await ArticleApi.deleteArticleComment(checkedIds.value)
    checkedIds.value = []
    message.success('删除成功')
    await getList()
  } catch {}
}

/** 初始化 **/
onMounted(async () => {
  await getList()
  // 加载文章下拉（取最近 200 篇）
  const data = await ArticleApi.getArticlePage({ pageNo: 1, pageSize: 200 })
  articleOptions.value = data.list
})
</script>
