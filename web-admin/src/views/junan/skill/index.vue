<template>
  <ContentWrap>
    <!-- 搜索工作栏 -->
    <el-form class="-mb-15px" :model="queryParams" ref="queryFormRef" :inline="true" label-width="68px">
      <el-form-item label="技能名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入技能名称"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="分类" prop="category">
        <el-input
          v-model="queryParams.category"
          placeholder="请输入分类"
          clearable
          @keyup.enter="handleQuery"
          class="!w-240px"
        />
      </el-form-item>
      <el-form-item label="熟练度" prop="proficiency">
        <el-select v-model="queryParams.proficiency" placeholder="请选择" clearable class="!w-240px">
          <el-option label="入门" :value="1" />
          <el-option label="熟练" :value="2" />
          <el-option label="精通" :value="3" />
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
          v-hasPermi="['junan:skill:create']"
        >
          <Icon icon="ep:plus" class="mr-5px" /> 新增
        </el-button>
        <el-button
          type="danger"
          :disabled="checkedIds.length === 0"
          @click="handleDeleteBatch"
          v-hasPermi="['junan:skill:delete']"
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
      <el-table-column label="技能名称" align="left" prop="name" min-width="140" show-overflow-tooltip />
      <el-table-column label="分类" align="center" prop="category" width="120" />
      <el-table-column label="熟练度" align="center" prop="proficiency" width="100">
        <template #default="scope">
          <el-tag v-if="scope.row.proficiency === 1" type="info">入门</el-tag>
          <el-tag v-else-if="scope.row.proficiency === 2" type="warning">熟练</el-tag>
          <el-tag v-else-if="scope.row.proficiency === 3" type="success">精通</el-tag>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column
        label="描述"
        align="left"
        prop="description"
        min-width="200"
        show-overflow-tooltip
      />
      <el-table-column label="排序" align="center" prop="sort" width="80" />
      <el-table-column label="是否可见" align="center" prop="isVisible" width="100">
        <template #default="scope">
          <el-switch
            v-model="scope.row.isVisible"
            :active-value="1"
            :inactive-value="0"
            @change="handleVisibleChange(scope.row)"
            v-hasPermi="['junan:skill:update']"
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
            v-hasPermi="['junan:skill:update']"
          >
            编辑
          </el-button>
          <el-button
            link
            type="danger"
            @click="handleDelete(scope.row.id)"
            v-hasPermi="['junan:skill:delete']"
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
      label-width="80px"
    >
      <el-form-item label="技能名称" prop="name">
        <el-input v-model="formData.name" placeholder="请输入技能名称" maxlength="50" />
      </el-form-item>
      <el-form-item label="分类" prop="category">
        <el-input v-model="formData.category" placeholder="如：前端、后端、工具" maxlength="20" />
      </el-form-item>
      <el-form-item label="熟练度" prop="proficiency">
        <el-select v-model="formData.proficiency" placeholder="请选择熟练度" clearable class="!w-240px">
          <el-option label="入门" :value="1" />
          <el-option label="熟练" :value="2" />
          <el-option label="精通" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="图标" prop="icon">
        <UploadImg v-model="formData.icon" />
      </el-form-item>
      <el-form-item label="描述" prop="description">
        <el-input
          v-model="formData.description"
          type="textarea"
          :rows="3"
          maxlength="255"
          show-word-limit
          placeholder="请输入技能描述"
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

defineOptions({ name: 'JunanSkill' })

const message = useMessage() // 消息弹窗

const loading = ref(true) // 列表的加载中
const total = ref(0) // 列表的总页数
const list = ref<CvApi.SkillVO[]>([]) // 列表的数据
const queryParams = reactive({
  pageNo: 1,
  pageSize: 10,
  name: '',
  category: '',
  proficiency: undefined,
  isVisible: undefined
})
const queryFormRef = ref() // 搜索的表单

/** 查询技能列表 */
const getList = async () => {
  loading.value = true
  try {
    const data = await CvApi.getSkillPage(queryParams)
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
const formData = ref<CvApi.SkillSaveReqVO>({
  id: undefined,
  name: '',
  category: '',
  proficiency: undefined,
  description: '',
  icon: '',
  sort: 0,
  isVisible: 1
})
const formRules = reactive({
  name: [{ required: true, message: '技能名称不能为空', trigger: 'blur' }]
})
const formRef = ref()

const openForm = async (type: string, id?: number) => {
  dialogVisible.value = true
  dialogTitle.value = type === 'create' ? '新增技能' : '编辑技能'
  formType.value = type
  resetForm()
  if (id) {
    formLoading.value = true
    try {
      formData.value = await CvApi.getSkill(id)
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
      await CvApi.createSkill(data)
      message.success('创建成功')
    } else {
      await CvApi.updateSkill(data)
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
    name: '',
    category: '',
    proficiency: undefined,
    description: '',
    icon: '',
    sort: 0,
    isVisible: 1
  }
  formRef.value?.resetFields()
}

/** 显示/隐藏切换 */
const handleVisibleChange = async (row: CvApi.SkillVO) => {
  try {
    await CvApi.updateSkill({ ...row })
    message.success(row.isVisible === 1 ? '已设为可见' : '已设为隐藏')
  } finally {
    await getList()
  }
}

/** 删除按钮操作 */
const handleDelete = async (id: number) => {
  try {
    await message.delConfirm()
    await CvApi.deleteSkill([id])
    message.success('删除成功')
    await getList()
  } catch {}
}

/** 批量删除按钮操作 */
const checkedIds = ref<number[]>([])
const handleRowCheckboxChange = (rows: CvApi.SkillVO[]) => {
  checkedIds.value = rows.map((row) => row.id)
}

const handleDeleteBatch = async () => {
  try {
    await message.delConfirm()
    await CvApi.deleteSkill(checkedIds.value)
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
