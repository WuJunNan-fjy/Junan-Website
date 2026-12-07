import request from '@/utils/request'

/** 获取可见项目列表 */
export const getProjectList = () => request.get('/junan/project/list')
