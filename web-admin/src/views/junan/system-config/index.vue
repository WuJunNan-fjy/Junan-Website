<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form class="-mb-15px" :model="queryParams" :inline="true" label-width="68px">
      <el-form-item label="配置类型">
        <el-input
          v-model="queryParams.configType"
          placeholder="请输入配置类型"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          :disabled="dirtyCount === 0 || saving"
          :loading="saving"
          @click="handleSaveBatch"
          v-hasPermi="['junan:system-config:update']"
        >
          <Icon icon="ep:check" class="mr-5px" /> 保存修改（{{ dirtyCount }}）
        </el-button>
      </el-form-item>
    </el-form>
  </ContentWrap>

  <!-- 列表（行内编辑） -->
  <ContentWrap>
    <el-table v-loading="loading" :data="list">
      <el-table-column label="编号" align="center" prop="id" width="80" />
      <el-table-column label="配置键" align="left" prop="configKey" width="200" show-overflow-tooltip />
      <el-table-column label="配置值" align="left" prop="configValue" min-width="260">
        <template #default="scope">
          <el-input v-model="scope.row.configValue" placeholder="请输入配置值" />
        </template>
      </el-table-column>
      <el-table-column label="配置类型" align="center" prop="configType" width="120">
        <template #default="scope">{{ scope.row.configType || '-' }}</template>
      </el-table-column>
      <el-table-column
        label="描述"
        align="left"
        prop="description"
        min-width="180"
        show-overflow-tooltip
      />
      <el-table-column
        label="更新时间"
        align="center"
        prop="updateTime"
        width="180"
        :formatter="dateFormatter"
      />
    </el-table>
  </ContentWrap>
</template>
<script lang="ts" setup>
import { dateFormatter } from '@/utils/formatTime'
import * as MiscApi from '@/api/junan/misc'

defineOptions({ name: 'JunanSystemConfig' })

const message = useMessage() // 消息弹窗

const loading = ref(true) // 列表的加载中
const saving = ref(false) // 保存的加载中
const list = ref<MiscApi.SystemConfigVO[]>([]) // 列表的数据
const originalValues = ref<Record<number, string>>({}) // 原始值（用于脏数据检测）
const queryParams = reactive({
  configType: ''
})

/** 脏数据数量（配置值发生修改的行数） */
const dirtyCount = computed(
  () =>
    list.value.filter((item) => originalValues.value[item.id] !== (item.configValue ?? '')).length
)

/** 查询配置列表 */
const getList = async () => {
  loading.value = true
  try {
    list.value = await MiscApi.getSystemConfigList(queryParams.configType || undefined)
    originalValues.value = {}
    list.value.forEach((item) => {
      originalValues.value[item.id] = item.configValue ?? ''
    })
  } finally {
    loading.value = false
  }
}

/** 搜索按钮操作 */
const handleQuery = () => {
  getList()
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryParams.configType = ''
  getList()
}

/** 批量保存（仅提交有修改的行） */
const handleSaveBatch = async () => {
  const changed = list.value.filter(
    (item) => originalValues.value[item.id] !== (item.configValue ?? '')
  )
  if (changed.length === 0) {
    message.warning('没有需要保存的修改')
    return
  }
  saving.value = true
  try {
    const data: MiscApi.SystemConfigSaveReqVO[] = changed.map((item) => ({
      id: item.id,
      configKey: item.configKey,
      configValue: item.configValue,
      configType: item.configType,
      description: item.description
    }))
    await MiscApi.updateSystemConfigBatch(data)
    message.success('保存成功')
    await getList()
  } finally {
    saving.value = false
  }
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
