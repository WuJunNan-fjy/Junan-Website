import request from '@/utils/request'

/** 获取可见音乐列表 */
export const getMusicList = () => request.get('/junan/music/list')
