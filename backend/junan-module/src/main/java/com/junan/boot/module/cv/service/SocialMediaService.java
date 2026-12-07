package com.junan.boot.module.cv.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaRespVO;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaSaveReqVO;

import java.util.List;

/**
 * 社交媒体 Service 接口
 */
public interface SocialMediaService {

    Long createSocialMedia(SocialMediaSaveReqVO createReqVO);

    void updateSocialMedia(SocialMediaSaveReqVO updateReqVO);

    void deleteSocialMedia(List<Long> ids);

    SocialMediaRespVO getSocialMedia(Long id);

    PageResult<SocialMediaRespVO> getSocialMediaPage(SocialMediaPageReqVO pageReqVO);

    /**
     * 获得公开可见的社交媒体列表（按 sort 排序）
     */
    List<SocialMediaRespVO> getSocialMediaPublicList();

}
