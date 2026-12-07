import request from '@/utils/request'

/** 一次性获取全部公开配置（configKey -> configValue） */
export const getConfigMap = () => request.get('/junan/system-config/map')

/** 按 key 获取配置（在前端 map 中查找，保持旧调用方式） */
export const getConfigByKey = async key => {
  const res = await getConfigMap()
  const map = res?.data?.data || {}
  return { ...res, data: { ...res.data, data: map[key] ?? null } }
}

/** 兼容旧 Home 工程命名 */
export const getSystemConfigAPI = getConfigByKey
