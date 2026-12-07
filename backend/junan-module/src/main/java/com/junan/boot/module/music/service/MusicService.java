package com.junan.boot.module.music.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.music.controller.admin.vo.MusicPageReqVO;
import com.junan.boot.module.music.controller.admin.vo.MusicRespVO;
import com.junan.boot.module.music.controller.admin.vo.MusicSaveReqVO;
import com.junan.boot.module.music.controller.app.vo.AppMusicRespVO;

import java.util.List;

/**
 * 音乐 Service 接口
 */
public interface MusicService {

    Long createMusic(MusicSaveReqVO createReqVO);

    void updateMusic(MusicSaveReqVO updateReqVO);

    void deleteMusic(List<Long> ids);

    MusicRespVO getMusic(Long id);

    PageResult<MusicRespVO> getMusicPage(MusicPageReqVO pageReqVO);

    /**
     * 获得公开可见的音乐列表（按 sort 排序）
     */
    List<AppMusicRespVO> getMusicPublicList();

}
