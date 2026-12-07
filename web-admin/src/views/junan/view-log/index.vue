<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form class="-mb-15px" :model="queryParams" ref="queryFormRef" :inline="true" label-width="68px">
      <el-form-item label="页面路径" prop="pagePath">
        <el-input
          v-model="queryParams.pagePath"
          placeholder="请输入页面路径"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="浏览时间" prop="createTime">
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
          v-hasPermi="['junan:view-log:delete']"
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
      <el-table-column label="页面路径" align="left" prop="pagePath" min-width="180" show-overflow-tooltip />
      <el-table-column label="页面标题" align="left" prop="pageTitle" min-width="160" show-overflow-tooltip />
      <el-table-column label="归属地" align="center" prop="address" width="140" show-overflow-tooltip />
      <el-table-column label="系统" align="center" prop="os" width="100" />
      <el-table-column label="浏览器" align="center" prop="browser" width="100" />
      <el-table-column label="IP" align="center" prop="ip" width="130" />
      <el-table-column
        label="浏览时间"
        align="center"
        prop="createTime"
        width="180"
        :formatter="dateFormatter"
      />
    </el-table>
    <Pagination
      :total="total"
      v-model:page="queryParams.pageNo"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />
  </ContentWrap>
</template>

<script lang="ts" setup>
import { dateFormatter } from '@/utils/formatTime'
import { useMessage } from '@/hooks/web/useMessage'
import * as StatisticsApi from '@/api/junan/statistics'

defineOptions({ name: 'JunanViewLogIndex' })

const message = useMessage() // 消息弹窗
const loading = ref(false)
const list = ref<StatisticsApi.ViewLogVO[]>([])
const total = ref(0)
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  pagePath: undefined as string | undefined,
  createTime: [] as string[]
})
const queryFormRef = ref()

const getList = async () => {
  loading.value = true
  try {
    const { createTime, ...rest } = queryParams
    const data = await StatisticsApi.getViewLogPage({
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

const handleQuery = () => {
  queryParams.pageNo = 1
  getList()
}

const resetQuery = () => {
  queryFormRef.value?.resetFields()
  queryParams.createTime = []
  handleQuery()
}

// 批量删除
const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (records: StatisticsApi.ViewLogVO[]) => {
  checkedIds.value = records.map((item) => item.id)
}

const handleDeleteBatch = async () => {
  try {
    await message.delConfirm()
    await StatisticsApi.deleteViewLog(checkedIds.value)
    checkedIds.value = []
    message.success('删除成功')
    await getList()
  } catch {}
}

onMounted(() => {
  getList()
})
</script>
