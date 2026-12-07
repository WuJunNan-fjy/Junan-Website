import request from '@/utils/request'

/** 获取可见技能列表 */
export const getSkills = () => request.get('/junan/skill/list')
