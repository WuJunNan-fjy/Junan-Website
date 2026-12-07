package com.junan.boot.module.cv.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.cv.controller.admin.vo.ProjectPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.ProjectRespVO;
import com.junan.boot.module.cv.controller.admin.vo.ProjectSaveReqVO;

import java.util.List;

/**
 * 项目 Service 接口
 */
public interface ProjectService {

    Long createProject(ProjectSaveReqVO createReqVO);

    void updateProject(ProjectSaveReqVO updateReqVO);

    void deleteProject(List<Long> ids);

    ProjectRespVO getProject(Long id);

    PageResult<ProjectRespVO> getProjectPage(ProjectPageReqVO pageReqVO);

    /**
     * 获得公开可见的项目列表（按 sort 排序）
     */
    List<ProjectRespVO> getProjectPublicList();

}
