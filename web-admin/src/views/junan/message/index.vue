<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form class="-mb-15px" :model="queryParams" ref="queryFormRef" :inline="true" label-width="68px">
      <el-form-item label="昵称" prop="nickname">
        <el-input
          v-model="queryParams.nickname"
          placeholder="请输入昵称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable class="!w-240px">
          <el-option
            v-for="item in statusOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="danger"
          :disabled="checkedIds.length === 0"
          @click="handleDeleteBatch"
          v-hasPermi="['junan:message:delete']"
        >
          <Icon icon="ep:delete" class="mr-5px" /> 批量删除
        </el-button>
        <el-button
          type="success"
          :disabled="checkedIds.length === 0"
          @click="handleReadedBatch"
          v-hasPermi="['junan:message:update']"
        >
          <Icon icon="ep:view" class="mr-5px" /> 标记已读
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表 -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list" @selection-change="handleRowCheckboxChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="编号" align="center" prop="id" width="80" />
      <el-table-column label="昵称" align="center" prop="nickname" width="120" />
      <el-table-column label="联系方式" align="center" prop="contact" width="140" />
      <el-table-column label="留言内容" align="left" prop="content" min-width="200" show-overflow-tooltip />
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template #default="scope">
          <el-tag :type="statusTagType(scope.row.status)">{{ statusLabel(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="IP" align="center" prop="ip" width="130" />
      <el-table-column label="归属地" align="center" prop="address" width="140" show-overflow-tooltip />
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        width="180"
        :formatter="dateFormatter"
      />
      <el-table-column label="操作" align="center" width="160">
        <template #default="scope">
          <el-button link type="primary" @click="openReply(scope.row)" v-hasPermi="['junan:message:reply']">
            回复
          </el-button>
          <el-button link type="info" @click="preview(scope.row)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>
    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>

  <!-- 回复弹窗 -->
  <Dialog v-model="replyVisible" title="回复留言">
    <el-form :model="replyForm" label-width="80px">
      <el-form-item label="原留言">
        <div class="text-gray-600" v-html="replyRow?.contentHtml || replyRow?.content"></div>
      </el-form-item>
      <el-form-item label="回复内容" required>
        <el-input v-model="replyForm.reply" type="textarea" :rows="4" placeholder="请输入回复内容" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="replyVisible = false">取消</el-button>
      <el-button type="primary" @click="submitReply">确定</el-button>
    </template>
  </Dialog>

  <!-- 详情弹窗 -->
  <Dialog v-model="detailVisible" title="留言详情" width="640px">
    <el-descriptions :column="1" border>
      <el-descriptions-item label="昵称">{{ detailRow?.nickname }}</el-descriptions-item>
      <el-descriptions-item label="联系方式">{{ detailRow?.contact }}</el-descriptions-item>
      <el-descriptions-item label="邮箱">{{ detailRow?.email }}</el-descriptions-item>
      <el-descriptions-item label="IP">{{ detailRow?.ip }}</el-descriptions-item>
      <el-descriptions-item label="系统/浏览器">{{ detailRow?.os }} / {{ detailRow?.browser }}</el-descriptions-item>
      <el-descriptions-item label="内容">
        <div v-html="detailRow?.contentHtml || detailRow?.content"></div>
      </el-descriptions-item>
      <el-descriptions-item label="回复" v-if="detailRow?.reply">
        <div v-html="detailRow?.replyHtml || detailRow?.reply"></div>
      </el-descriptions-item>
    </el-descriptions>
  </Dialog>
</template>

<script lang="ts" setup>
import { dateFormatter } from '@/utils/formatTime'
import { useMessage } from '@/hooks/web/useMessage'
import * as MessageApi from '@/api/junan'

const message = useMessage() // 消息弹窗
const loading = ref(false)
const list = ref<any[]>([])
const total = ref(0)
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  nickname: undefined,
  status: undefined
})
const queryFormRef = ref()

const statusOptions = [
  { value: 0, label: '未读', tag: 'warning' },
  { value: 1, label: '已读', tag: 'info' },
  { value: 2, label: '已回复', tag: 'success' },
  { value: 3, label: '已删除', tag: 'danger' }
]
const statusLabel = (v: number) => statusOptions.find((i) => i.value === v)?.label || '未知'
const statusTagType = (v: number) => (statusOptions.find((i) => i.value === v)?.tag as any) || 'info'

const getList = async () => {
  loading.value = true
  try {
    const res = await MessageApi.getMessagePage(queryParams)
    list.value = res.list
    total.value = res.total
  } finally {
    loading.value = false
  }
}

const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

const resetQuery = () => {
  queryFormRef.value?.resetFields()
  handleQuery()
}

// 回复
const replyVisible = ref(false)
const replyRow = ref<any>(null)
const replyForm = reactive({ id: 0, reply: '' })
const openReply = (row: any) => {
  replyRow.value = row
  replyForm.id = row.id
  replyForm.reply = ''
  replyVisible.value = true
}
const submitReply = async () => {
  if (!replyForm.reply.trim()) {
    message.warning('回复内容不能为空')
    return
  }
  await MessageApi.replyMessage({ id: replyForm.id, reply: replyForm.reply })
  message.success('回复成功')
  replyVisible.value = false
  getList()
}

// 详情
const detailVisible = ref(false)
const detailRow = ref<any>(null)
const preview = (row: any) => {
  detailRow.value = row
  detailVisible.value = true
}

// 批量操作
const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: MessageApi.MessageVO[]) => {
  checkedIds.value = records.map((item) => item.id)
}

const handleDeleteBatch = async () => {
  try {
    await message.delConfirm()
    await MessageApi.deleteMessage(checkedIds.value)
    checkedIds.value = []
    message.success('删除成功')
    await getList()
  } catch {}
}

const handleReadedBatch = async () => {
  await MessageApi.updateMessageReaded(checkedIds.value)
  checkedIds.value = []
  message.success('操作成功')
  await getList()
}

onMounted(() => {
  getList()
})
</script>
