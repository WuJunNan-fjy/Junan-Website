import request from '@/utils/request'

/** 获取全部可见经历（教育 / 工作 / 项目） */
export const getExperiences = () => request.get('/junan/experience/list')
