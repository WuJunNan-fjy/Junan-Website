<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form class="-mb-15px" :model="queryParams" ref="queryFormRef" :inline="true" label-width="68px">
      <el-form-item label="标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入音乐标题"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="歌手" prop="artist">
        <el-input
          v-model="queryParams.artist"
          placeholder="请输入歌手"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="是否可见" prop="isVisible">
        <el-select v-model="queryParams.isVisible" placeholder="请选择" clearable class="!w-240px">
          <el-option label="可见" :value="1" />
          <el-option label="隐藏" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button @click="handleQuery"><Icon icon="ep:search" class="mr-5px" /> 搜索</el-button>
        <el-button @click="resetQuery"><Icon icon="ep:refresh" class="mr-5px" /> 重置</el-button>
        <el-button
          type="primary"
          @click="openForm('create')"
          v-hasPermi="['junan:music:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="danger"
          :disabled="checkedIds.length === 0"
          @click="handleDeleteBatch"
          v-hasPermi="['junan:music:delete']"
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
      <el-table-column label="封面" align="center" prop="coverImage" width="90">
        <template #default="scope">
          <el-image
            v-if="scope.row.coverImage"
            :src="scope.row.coverImage"
            class="h-40px w-40px"
            fit="cover"
            :preview-src-list="[scope.row.coverImage]"
            preview-teleported
          />
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="标题" align="left" prop="title" min-width="160" show-overflow-tooltip />
      <el-table-column label="歌手" align="center" prop="artist" width="140" show-overflow-tooltip />
      <el-table-column label="时长" align="center" prop="duration" width="100">
        <template #default="scope">{{ formatDuration(scope.row.duration) }}</template>
      </el-table-column>
      <el-table-column label="歌词" align="center" prop="hasLyric" width="100">
        <template #default="scope">
          <el-tag v-if="scope.row.hasLyric === 1" type="success">有</el-tag>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="排序" align="center" prop="sort" width="80" />
      <el-table-column label="是否可见" align="center" prop="isVisible" width="100">
        <template #default="scope">
          <el-switch
            v-model="scope.row.isVisible"
            :active-value="1"
            :inactive-value="0"
            @change="handleVisibleChange(scope.row)"
            v-hasPermi="['junan:music:update']"
          />
        </template>
      </el-table-column>
      <el-table-column
        label="创建时间"
        align="center"
        prop="createTime"
        width="180"
        :formatter="dateFormatter"
      />
      <el-table-column label="操作" align="center" width="130" fixed="right">
        <template #default="scope">
          <el-button
            link
            type="primary"
            @click="openForm('update', scope.row.id)"
            v-hasPermi="['junan:music:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['junan:music:delete']"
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

  <!-- 表单弹窗：添加/修改 -->
  <Dialog v-model="dialogVisible" :title="dialogTitle" width="600">
    <el-form
      ref="formRef"
      v-loading="formLoading"
      :model="formData"
      :rules="formRules"
      label-width="90px"
    >
      <el-form-item label="标题" prop="title">
        <el-input v-model="formData.title" placeholder="请输入音乐标题" maxlength="50" />
      </el-form-item>
      <el-form-item label="歌手" prop="artist">
        <el-input v-model="formData.artist" placeholder="请输入歌手" maxlength="50" />
      </el-form-item>
      <el-form-item label="时长(秒)" prop="duration">
        <el-input-number v-model="formData.duration" :min="0" controls-position="right" />
      </el-form-item>
      <el-form-item label="封面" prop="coverImage">
        <UploadImg v-model="formData.coverImage" />
      </el-form-item>
      <el-form-item label="音频地址" prop="musicUrl">
        <el-input v-model="formData.musicUrl" placeholder="请输入音频文件 URL" maxlength="500" />
      </el-form-item>
      <el-form-item label="是否有歌词" prop="hasLyric">
        <el-switch v-model="formData.hasLyric" :active-value="1" :inactive-value="0" />
      </el-form-item>
      <el-form-item v-if="formData.hasLyric === 1" label="歌词类型" prop="lyricType">
        <el-select v-model="formData.lyricType" placeholder="请选择歌词类型" clearable class="!w-240px">
          <el-option label="lrc" value="lrc" />
          <el-option label="json" value="json" />
          <el-option label="txt" value="txt" />
        </el-select>
      </el-form-item>
      <el-form-item v-if="formData.hasLyric === 1" label="歌词地址" prop="lyricUrl">
        <el-input v-model="formData.lyricUrl" placeholder="请输入歌词文件 URL" maxlength="500" />
      </el-form-item>
      <el-form-item label="排序" prop="sort">
        <el-input-number v-model="formData.sort" :min="0" controls-position="right" />
        <span class="ml-10px text-gray-400 text-12px">数字越小越靠前</span>
      </el-form-item>
      <el-form-item label="是否可见" prop="isVisible">
        <el-switch v-model="formData.isVisible" :active-value="1" :inactive-value="0" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button :disabled="formLoading" type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="dialogVisible = false">取 消</el-button>
    </template>
  </Dialog>
</template>
<script lang="ts" setup>
import { dateFormatter } from '@/utils/formatTime'
import * as MiscApi from '@/api/junan/misc'

defineOptions({ name: 'JunanMusic' })

const message = useMessage() // 消息弹窗

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref<MiscApi.MusicVO[]>([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  title: '',
  artist: '',
  isVisible: undefined
})
const queryFormRef = ref() // 搜索的表单

/** 时长格式化（秒 -> mm:ss） */
const formatDuration = (seconds?: number) => {
  if (!seconds && seconds !== 0) return '-'
  const m = Math.floor(seconds / 60)
  const s = seconds % 60
  return `${m}:${String(s).padStart(2, '0')}`
}

/** 查询音乐列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await MiscApi.getMusicPage(queryParams)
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

/** 添加/修改操作 */
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formLoading = ref(false)
const formType = ref('')
const formData = ref<MiscApi.MusicSaveReqVO>({
  id: undefined,
  title: '',
  artist: '',
  duration: undefined,
  coverImage: '',
  musicUrl: '',
  lyricUrl: '',
  hasLyric: 0,
  lyricType: '',
  sort: 0,
  isVisible: 1
})
const formRules = reactive({
  title: [{ required: true, message: '音乐标题不能为空', trigger: 'blur' }],
  musicUrl: [{ required: true, message: '音频文件不能为空', trigger: 'blur' }]
})
const formRef = ref()

const openForm = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新增音乐' : '编辑音乐'
  formType.value = type
  resetForm()
  if (id) {
    formLoading.value = true
    try {
      formData.value = await MiscApi.getMusic(id)
    } finally {
      formLoading.value = false
    }
  }
}

const submitForm = async () => {
  if (!formRef.value) return
  const valid = await formRef.value.validate()
  if (!valid) return
  formLoading.value = true
  try {
    const data = formData.value
    if (formType.value === 'create') {
      await MiscApi.createMusic(data)
      message.success('创建成功')
    } else {
      await MiscApi.updateMusic(data)
      message.success('修改成功')
    }
    dialogVisible.value = false
    await getList()
  } finally {
    formLoading.value = false
  }
}

const resetForm = () => {
  formData.value = {
    id: undefined,
    title: '',
    artist: '',
    duration: undefined,
    coverImage: '',
    musicUrl: '',
    lyricUrl: '',
    hasLyric: 0,
    lyricType: '',
    sort: 0,
    isVisible: 1
  }
  formRef.value?.resetFields()
}

/** 显示/隐藏切换 */
const handleVisibleChange = async (row: MiscApi.MusicVO) => {
  try {
    await MiscApi.updateMusic({ ...row })
    message.success(row.isVisible === 1 ? '已设为可见' : '已设为隐藏')
  } finally {
    await getList()
  }
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    await message.delConfirm()
    await MiscApi.deleteMusic([id])
    message.success('删除成功')
    await getList()
  } catch {}
}

/** 批量删除按钮操作 */
const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (rows: MiscApi.MusicVO[]) => {
  checkedIds.value = rows.map((row) => row.id)
}

const handleDeleteBatch = async () => {
  try {
    await message.delConfirm()
    await MiscApi.deleteMusic(checkedIds.value)
    checkedIds.value = []
    message.success('删除成功')
    await getList()
  } catch {}
}

/** 初始化 **/
onMounted(() => {
  getList()
})
</script>
