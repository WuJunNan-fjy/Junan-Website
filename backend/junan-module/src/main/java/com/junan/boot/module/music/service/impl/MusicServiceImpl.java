package com.junan.boot.module.music.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.music.controller.admin.vo.MusicPageReqVO;
import com.junan.boot.module.music.controller.admin.vo.MusicRespVO;
import com.junan.boot.module.music.controller.admin.vo.MusicSaveReqVO;
import com.junan.boot.module.music.controller.app.vo.AppMusicRespVO;
import com.junan.boot.module.music.dal.dataobject.MusicDO;
import com.junan.boot.module.music.dal.mysql.MusicMapper;
import com.junan.boot.module.music.service.MusicService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.music.enums.ErrorCodeConstants.MUSIC_NOT_EXISTS;

/**
 * 音乐 Service 实现
 */
@Slf4j
@Service
@Validated
public class MusicServiceImpl implements MusicService {

    @Resource
    private MusicMapper musicMapper;

    @Override
    public Long createMusic(MusicSaveReqVO createReqVO) {
        MusicDO music = BeanUtils.toBean(createReqVO, MusicDO.class);
        music.setId(null);
        if (music.getSort() == null) {
            music.setSort(0);
        }
        if (music.getIsVisible() == null) {
            music.setIsVisible(1);
        }
        musicMapper.insert(music);
        return music.getId();
    }

    @Override
    public void updateMusic(MusicSaveReqVO updateReqVO) {
        validateMusicExists(updateReqVO.getId());
        MusicDO music = BeanUtils.toBean(updateReqVO, MusicDO.class);
        musicMapper.updateById(music);
    }

    @Override
    public void deleteMusic(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateMusicExists);
        musicMapper.deleteByIds(ids);
    }

    @Override
    public MusicRespVO getMusic(Long id) {
        return BeanUtils.toBean(validateMusicExists(id), MusicRespVO.class);
    }

    @Override
    public PageResult<MusicRespVO> getMusicPage(MusicPageReqVO pageReqVO) {
        PageResult<MusicDO> pageResult = musicMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, MusicRespVO.class);
    }

    @Override
    public List<AppMusicRespVO> getMusicPublicList() {
        List<MusicDO> list = musicMapper.selectPublicList();
        return BeanUtils.toBean(list, AppMusicRespVO.class);
    }

    private MusicDO validateMusicExists(Long id) {
        MusicDO music = musicMapper.selectById(id);
        if (music == null) {
            throw exception(MUSIC_NOT_EXISTS);
        }
        return music;
    }

}
