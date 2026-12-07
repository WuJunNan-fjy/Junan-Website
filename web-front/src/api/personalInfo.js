import request from '@/utils/request'

/** 获取博主个人信息（全站单条） */
export const getPersonalInfo = () => request.get('/junan/personal-info')

/** 兼容旧 Home 工程命名 */
export const getPersonalInfoAPI = getPersonalInfo
