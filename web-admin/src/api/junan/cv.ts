import request from '@/config/axios'

/** 分页参数 */
export interface PageParam {
  pageNo?: number
  pageSize?: number
}

// ==================== 个人信息（单条） ====================

/** 个人信息 VO */
export interface PersonalInfoVO {
  id?: number
  nickname: string
  tag?: string
  description?: string
  avatar?: string
  website?: string
  email?: string
  github?: string
  location?: string
  updateTime?: Date
}

/** 个人信息保存参数 */
export interface PersonalInfoSaveReqVO {
  id?: number
  nickname: string
  tag?: string
  description?: string
  avatar?: string
  website?: string
  email?: string
  github?: string
  location?: string
}

// 获取个人信息（单条）
export const getPersonalInfo = () => {
  return request.get({ url: '/junan/personal-info' })
}

// 保存个人信息（不存在则新增）
export const updatePersonalInfo = (data: PersonalInfoSaveReqVO) => {
  return request.put({ url: '/junan/personal-info', data })
}

// ==================== 经历 ====================

/** 经历 VO */
export interface ExperienceVO {
  id: number
  type: number
  title: string
  subtitle: string
  logoUrl: string
  content: string
  startDate: string
  endDate: string
  sort: number
  isVisible: number
  createTime: Date
}

/** 经历分页查询参数 */
export interface ExperiencePageReqVO extends PageParam {
  type?: number
  title?: string
  isVisible?: number
}

/** 经历新增/修改参数 */
export interface ExperienceSaveReqVO {
  id?: number
  type: number
  title: string
  subtitle?: string
  logoUrl?: string
  content: string
  startDate: string
  endDate?: string
  sort?: number
  isVisible?: number
}

// 经历分页
export const getExperiencePage = (params: ExperiencePageReqVO) => {
  return request.get({ url: '/junan/experience/page', params })
}

// 经历详情
export const getExperience = (id: number) => {
  return request.get({ url: '/junan/experience/get?id=' + id })
}

// 新增经历
export const createExperience = (data: ExperienceSaveReqVO) => {
  return request.post({ url: '/junan/experience/create', data })
}

// 修改经历
export const updateExperience = (data: ExperienceSaveReqVO) => {
  return request.put({ url: '/junan/experience/update', data })
}

// 批量删除经历
export const deleteExperience = (ids: number[]) => {
  return request.delete({ url: '/junan/experience/delete?ids=' + ids.join(',') })
}

// ==================== 项目 ====================

/** 项目 VO */
export interface ProjectVO {
  id: number
  name: string
  logo: string
  screenshot: string
  summary: string
  description: string
  techStack: string
  demoUrl: string
  githubUrl: string
  docUrl: string
  tags: string
  sort: number
  isVisible: number
  createTime: Date
}

/** 项目分页查询参数 */
export interface ProjectPageReqVO extends PageParam {
  name?: string
  tag?: string
  isVisible?: number
}

/** 项目新增/修改参数 */
export interface ProjectSaveReqVO {
  id?: number
  name: string
  logo?: string
  screenshot?: string
  summary: string
  description?: string
  techStack?: string
  demoUrl?: string
  githubUrl?: string
  docUrl?: string
  tags?: string
  sort?: number
  isVisible?: number
}

// 项目分页
export const getProjectPage = (params: ProjectPageReqVO) => {
  return request.get({ url: '/junan/project/page', params })
}

// 项目详情
export const getProject = (id: number) => {
  return request.get({ url: '/junan/project/get?id=' + id })
}

// 新增项目
export const createProject = (data: ProjectSaveReqVO) => {
  return request.post({ url: '/junan/project/create', data })
}

// 修改项目
export const updateProject = (data: ProjectSaveReqVO) => {
  return request.put({ url: '/junan/project/update', data })
}

// 批量删除项目
export const deleteProject = (ids: number[]) => {
  return request.delete({ url: '/junan/project/delete?ids=' + ids.join(',') })
}

// ==================== 技能 ====================

/** 技能 VO */
export interface SkillVO {
  id: number
  name: string
  category: string
  proficiency: number
  description: string
  icon: string
  sort: number
  isVisible: number
  createTime: Date
}

/** 技能分页查询参数 */
export interface SkillPageReqVO extends PageParam {
  name?: string
  category?: string
  proficiency?: number
  isVisible?: number
}

/** 技能新增/修改参数 */
export interface SkillSaveReqVO {
  id?: number
  name: string
  category?: string
  proficiency?: number
  description?: string
  icon?: string
  sort?: number
  isVisible?: number
}

// 技能分页
export const getSkillPage = (params: SkillPageReqVO) => {
  return request.get({ url: '/junan/skill/page', params })
}

// 技能详情
export const getSkill = (id: number) => {
  return request.get({ url: '/junan/skill/get?id=' + id })
}

// 新增技能
export const createSkill = (data: SkillSaveReqVO) => {
  return request.post({ url: '/junan/skill/create', data })
}

// 修改技能
export const updateSkill = (data: SkillSaveReqVO) => {
  return request.put({ url: '/junan/skill/update', data })
}

// 批量删除技能
export const deleteSkill = (ids: number[]) => {
  return request.delete({ url: '/junan/skill/delete?ids=' + ids.join(',') })
}

// ==================== 社交账号 ====================

/** 社交账号 VO */
export interface SocialMediaVO {
  id: number
  name: string
  icon: string
  link: string
  sort: number
  isVisible: number
  createTime: Date
}

/** 社交账号分页查询参数 */
export interface SocialMediaPageReqVO extends PageParam {
  name?: string
  isVisible?: number
}

/** 社交账号新增/修改参数 */
export interface SocialMediaSaveReqVO {
  id?: number
  name: string
  icon?: string
  link?: string
  sort?: number
  isVisible?: number
}

// 社交账号分页
export const getSocialMediaPage = (params: SocialMediaPageReqVO) => {
  return request.get({ url: '/junan/social-media/page', params })
}

// 社交账号详情
export const getSocialMedia = (id: number) => {
  return request.get({ url: '/junan/social-media/get?id=' + id })
}

// 新增社交账号
export const createSocialMedia = (data: SocialMediaSaveReqVO) => {
  return request.post({ url: '/junan/social-media/create', data })
}

// 修改社交账号
export const updateSocialMedia = (data: SocialMediaSaveReqVO) => {
  return request.put({ url: '/junan/social-media/update', data })
}

// 批量删除社交账号
export const deleteSocialMedia = (ids: number[]) => {
  return request.delete({ url: '/junan/social-media/delete?ids=' + ids.join(',') })
}
