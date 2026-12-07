package com.junan.boot.module.cv.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaRespVO;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaSaveReqVO;
import com.junan.boot.module.cv.dal.dataobject.SocialMediaDO;
import com.junan.boot.module.cv.dal.mysql.SocialMediaMapper;
import com.junan.boot.module.cv.service.SocialMediaService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.cv.enums.ErrorCodeConstants.SOCIAL_MEDIA_NOT_EXISTS;

/**
 * 社交媒体 Service 实现
 */
@Slf4j
@Service
@Validated
public class SocialMediaServiceImpl implements SocialMediaService {

    @Resource
    private SocialMediaMapper socialMediaMapper;

    @Override
    public Long createSocialMedia(SocialMediaSaveReqVO createReqVO) {
        SocialMediaDO socialMedia = BeanUtils.toBean(createReqVO, SocialMediaDO.class);
        socialMedia.setId(null);
        if (socialMedia.getSort() == null) {
            socialMedia.setSort(0);
        }
        if (socialMedia.getIsVisible() == null) {
            socialMedia.setIsVisible(1);
        }
        socialMediaMapper.insert(socialMedia);
        return socialMedia.getId();
    }

    @Override
    public void updateSocialMedia(SocialMediaSaveReqVO updateReqVO) {
        validateSocialMediaExists(updateReqVO.getId());
        SocialMediaDO socialMedia = BeanUtils.toBean(updateReqVO, SocialMediaDO.class);
        socialMediaMapper.updateById(socialMedia);
    }

    @Override
    public void deleteSocialMedia(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateSocialMediaExists);
        socialMediaMapper.deleteByIds(ids);
    }

    @Override
    public SocialMediaRespVO getSocialMedia(Long id) {
        return BeanUtils.toBean(validateSocialMediaExists(id), SocialMediaRespVO.class);
    }

    @Override
    public PageResult<SocialMediaRespVO> getSocialMediaPage(SocialMediaPageReqVO pageReqVO) {
        PageResult<SocialMediaDO> pageResult = socialMediaMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, SocialMediaRespVO.class);
    }

    @Override
    public List<SocialMediaRespVO> getSocialMediaPublicList() {
        List<SocialMediaDO> list = socialMediaMapper.selectPublicList();
        return BeanUtils.toBean(list, SocialMediaRespVO.class);
    }

    private SocialMediaDO validateSocialMediaExists(Long id) {
        SocialMediaDO socialMedia = socialMediaMapper.selectById(id);
        if (socialMedia == null) {
            throw exception(SOCIAL_MEDIA_NOT_EXISTS);
        }
        return socialMedia;
    }

}
