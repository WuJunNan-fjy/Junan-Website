<template>
  <!-- 统计卡片 -->
  <el-row :gutter="20">
    <el-col v-for="item in cards" :key="item.label" :lg="4" :md="8" :sm="12" :xs="12">
      <el-card class="mb-20px" shadow="hover">
        <div class="flex items-center justify-between">
          <div>
            <div class="text-14px text-gray-500 mb-6px">{{ item.label }}</div>
            <CountTo
              :duration="2000"
              :start-val="0"
              :end-val="item.value"
              class="text-22px font-700"
            />
          </div>
          <Icon :size="36" :icon="item.icon" class="text-gray-400" />
        </div>
      </el-card>
    </el-col>
  </el-row>

  <!-- 图表 -->
  <el-row :gutter="20">
    <el-col :lg="14" :md="24" :sm="24" :xs="24">
      <el-card class="mb-20px" shadow="hover">
        <template #header>近 7 天 PV 趋势</template>
        <Echart :height="320" :options="trendOptions" />
      </el-card>
    </el-col>
    <el-col :lg="10" :md="24" :sm="24" :xs="24">
      <el-card class="mb-20px" shadow="hover">
        <template #header>近 30 天省份分布</template>
        <Echart :height="320" :options="provinceOptions" />
      </el-card>
    </el-col>
  </el-row>

  <!-- 文章浏览排行 Top10 -->
  <ContentWrap title="文章浏览量排行 Top10">
    <el-table v-loading="loading" :data="articleTop">
      <el-table-column label="排名" align="center" type="index" width="70" />
      <el-table-column label="文章标题" align="left" prop="title" min-width="240" show-overflow-tooltip />
      <el-table-column label="浏览量" align="center" prop="viewCount" width="120" />
    </el-table>
  </ContentWrap>
</template>

<script lang="ts" setup>
import type { EChartsOption } from 'echarts'
import * as StatisticsApi from '@/api/junan/statistics'

defineOptions({ name: 'JunanReportIndex' })

const loading = ref(false)
const overview = ref<StatisticsApi.ReportOverviewVO>()
const articleTop = ref<StatisticsApi.ArticleViewTopVO[]>([])
const provinces = ref<StatisticsApi.ProvinceCountVO[]>([])

const cards = computed(() => [
  { label: '文章总数', value: overview.value?.articleTotalCount ?? 0, icon: 'ep:document' },
  { label: '已发布文章', value: overview.value?.articlePublishedCount ?? 0, icon: 'ep:success-filled' },
  { label: '评论总数', value: overview.value?.commentTotalCount ?? 0, icon: 'ep:chat-line-square' },
  { label: '留言总数', value: overview.value?.messageTotalCount ?? 0, icon: 'ep:chat-dot-round' },
  { label: '总浏览量', value: overview.value?.totalViewCount ?? 0, icon: 'ep:view' },
  { label: '今日 PV', value: overview.value?.todayViewCount ?? 0, icon: 'ep:histogram' }
])

const trendOptions = computed<EChartsOption>(() => {
  const trend = overview.value?.viewTrend ?? []
  return {
    tooltip: { trigger: 'axis' },
    grid: { left: 20, right: 20, bottom: 20, top: 40, containLabel: true },
    xAxis: { type: 'category', boundaryGap: false, data: trend.map((i) => i.date) },
    yAxis: { type: 'value', minInterval: 1 },
    series: [
      {
        name: 'PV',
        type: 'line',
        smooth: true,
        areaStyle: { opacity: 0.15 },
        data: trend.map((i) => i.count),
        animationDuration: 1600
      }
    ]
  }
})

const provinceOptions = computed<EChartsOption>(() => {
  const list = provinces.value.slice(0, 10)
  return {
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    grid: { left: 20, right: 20, bottom: 20, top: 40, containLabel: true },
    xAxis: { type: 'category', data: list.map((i) => i.province), axisLabel: { rotate: 30 } },
    yAxis: { type: 'value', minInterval: 1 },
    series: [
      {
        name: 'PV',
        type: 'bar',
        barMaxWidth: 32,
        data: list.map((i) => i.count),
        animationDuration: 1600
      }
    ]
  }
})

const getAll = async () => {
  loading.value = true
  try {
    const [overviewData, provinceData, topData] = await Promise.all([
      StatisticsApi.getReportOverview(),
      StatisticsApi.getProvinceDistribution(),
      StatisticsApi.getArticleViewTop10()
    ])
    overview.value = overviewData
    provinces.value = provinceData
    articleTop.value = topData
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  getAll()
})
</script>
