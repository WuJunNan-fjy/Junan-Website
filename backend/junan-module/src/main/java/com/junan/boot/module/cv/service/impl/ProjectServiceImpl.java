package com.junan.boot.module.cv.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.cv.controller.admin.vo.ProjectPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.ProjectRespVO;
import com.junan.boot.module.cv.controller.admin.vo.ProjectSaveReqVO;
import com.junan.boot.module.cv.dal.dataobject.ProjectDO;
import com.junan.boot.module.cv.dal.mysql.ProjectMapper;
import com.junan.boot.module.cv.service.ProjectService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.cv.enums.ErrorCodeConstants.PROJECT_NOT_EXISTS;

/**
 * 项目 Service 实现
 */
@Slf4j
@Service
@Validated
public class ProjectServiceImpl implements ProjectService {

    @Resource
    private ProjectMapper projectMapper;

    @Override
    public Long createProject(ProjectSaveReqVO createReqVO) {
        ProjectDO project = BeanUtils.toBean(createReqVO, ProjectDO.class);
        project.setId(null);
        if (project.getSort() == null) {
            project.setSort(0);
        }
        if (project.getIsVisible() == null) {
            project.setIsVisible(1);
        }
        projectMapper.insert(project);
        return project.getId();
    }

    @Override
    public void updateProject(ProjectSaveReqVO updateReqVO) {
        validateProjectExists(updateReqVO.getId());
        ProjectDO project = BeanUtils.toBean(updateReqVO, ProjectDO.class);
        projectMapper.updateById(project);
    }

    @Override
    public void deleteProject(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateProjectExists);
        projectMapper.deleteByIds(ids);
    }

    @Override
    public ProjectRespVO getProject(Long id) {
        return BeanUtils.toBean(validateProjectExists(id), ProjectRespVO.class);
    }

    @Override
    public PageResult<ProjectRespVO> getProjectPage(ProjectPageReqVO pageReqVO) {
        PageResult<ProjectDO> pageResult = projectMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, ProjectRespVO.class);
    }

    @Override
    public List<ProjectRespVO> getProjectPublicList() {
        List<ProjectDO> list = projectMapper.selectPublicList();
        return BeanUtils.toBean(list, ProjectRespVO.class);
    }

    private ProjectDO validateProjectExists(Long id) {
        ProjectDO project = projectMapper.selectById(id);
        if (project == null) {
            throw exception(PROJECT_NOT_EXISTS);
        }
        return project;
    }

}
