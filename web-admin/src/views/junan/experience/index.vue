<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form class="-mb-15px" :model="queryParams" ref="queryFormRef" :inline="true" label-width="68px">
      <el-form-item label="标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入标题"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="请选择类型" clearable class="!w-240px">
          <el-option label="教育经历" :value="0" />
          <el-option label="工作经历" :value="1" />
          <el-option label="项目经历" :value="2" />
        </el-select>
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
          v-hasPermi="['junan:experience:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="danger"
          :disabled="checkedIds.length === 0"
          @click="handleDeleteBatch"
          v-hasPermi="['junan:experience:delete']"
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
      <el-table-column label="类型" align="center" prop="type" width="100">
        <template #default="scope">
          <el-tag v-if="scope.row.type === 0">教育</el-tag>
          <el-tag v-else-if="scope.row.type === 1" type="success">工作</el-tag>
          <el-tag v-else type="warning">项目</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="Logo" align="center" prop="logoUrl" width="90">
        <template #default="scope">
          <el-image
            v-if="scope.row.logoUrl"
            :src="scope.row.logoUrl"
            class="h-40px w-40px"
            fit="cover"
            :preview-src-list="[scope.row.logoUrl]"
            preview-teleported
          />
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="标题" align="left" prop="title" min-width="140" show-overflow-tooltip />
      <el-table-column
        label="副标题"
        align="left"
        prop="subtitle"
        min-width="140"
        show-overflow-tooltip
      />
      <el-table-column label="时间" align="center" width="210">
        <template #default="scope">
          {{ scope.row.startDate || '-' }} ~ {{ scope.row.endDate || '至今' }}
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
            v-hasPermi="['junan:experience:update']"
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
            v-hasPermi="['junan:experience:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['junan:experience:delete']"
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
  <Dialog v-model="dialogVisible" :title="dialogTitle" width="680">
    <el-form
      ref="formRef"
      v-loading="formLoading"
      :model="formData"
      :rules="formRules"
      label-width="80px"
    >
      <el-form-item label="类型" prop="type">
        <el-select v-model="formData.type" placeholder="请选择类型" class="!w-240px">
          <el-option label="教育经历" :value="0" />
          <el-option label="工作经历" :value="1" />
          <el-option label="项目经历" :value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="标题" prop="title">
        <el-input v-model="formData.title" placeholder="如：某某大学 / 某某公司" maxlength="50" show-word-limit />
      </el-form-item>
      <el-form-item label="副标题" prop="subtitle">
        <el-input v-model="formData.subtitle" placeholder="如：专业 / 职位" maxlength="100" />
      </el-form-item>
      <el-form-item label="Logo" prop="logoUrl">
        <UploadImg v-model="formData.logoUrl" />
      </el-form-item>
      <el-form-item label="开始时间" prop="startDate">
        <el-date-picker
          v-model="formData.startDate"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="请选择开始时间"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="结束时间" prop="endDate">
        <el-date-picker
          v-model="formData.endDate"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="留空表示至今"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="内容" prop="content">
        <el-input
          v-model="formData.content"
          type="textarea"
          :rows="5"
          placeholder="请输入经历描述"
        />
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
import * as CvApi from '@/api/junan/cv'

defineOptions({ name: 'JunanExperience' })

const message = useMessage() // 消息弹窗

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref<CvApi.ExperienceVO[]>([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  title: '',
  type: undefined,
  isVisible: undefined
})
const queryFormRef = ref() // 搜索的表单

/** 查询经历列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await CvApi.getExperiencePage(queryParams)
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
const formData = ref<CvApi.ExperienceSaveReqVO>({
  id: undefined,
  type: 0,
  title: '',
  subtitle: '',
  logoUrl: '',
  content: '',
  startDate: '',
  endDate: '',
  sort: 0,
  isVisible: 1
})
const formRules = reactive({
  type: [{ required: true, message: '经历类型不能为空', trigger: 'change' }],
  title: [{ required: true, message: '标题不能为空', trigger: 'blur' }],
  content: [{ required: true, message: '内容不能为空', trigger: 'blur' }],
  startDate: [{ required: true, message: '开始时间不能为空', trigger: 'change' }]
})
const formRef = ref()

const openForm = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新增经历' : '编辑经历'
  formType.value = type
  resetForm()
  if (id) {
    formLoading.value = true
    try {
      formData.value = await CvApi.getExperience(id)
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
      await CvApi.createExperience(data)
      message.success('创建成功')
    } else {
      await CvApi.updateExperience(data)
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
    type: 0,
    title: '',
    subtitle: '',
    logoUrl: '',
    content: '',
    startDate: '',
    endDate: '',
    sort: 0,
    isVisible: 1
  }
  formRef.value?.resetFields()
}

/** 显示/隐藏切换 */
const handleVisibleChange = async (row: CvApi.ExperienceVO) => {
  try {
    await CvApi.updateExperience({ ...row })
    message.success(row.isVisible === 1 ? '已设为可见' : '已设为隐藏')
  } finally {
    await getList()
  }
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    await message.delConfirm()
    await CvApi.deleteExperience([id])
    message.success('删除成功')
    await getList()
  } catch {}
}

/** 批量删除按钮操作 */
const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (rows: CvApi.ExperienceVO[]) => {
  checkedIds.value = rows.map((row) => row.id)
}

const handleDeleteBatch = async () => {
  try {
    await message.delConfirm()
    await CvApi.deleteExperience(checkedIds.value)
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
