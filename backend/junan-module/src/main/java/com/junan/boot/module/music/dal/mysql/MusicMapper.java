package com.junan.boot.module.music.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.music.controller.admin.vo.MusicPageReqVO;
import com.junan.boot.module.music.dal.dataobject.MusicDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 音乐 Mapper
 */
@Mapper
public interface MusicMapper extends BaseMapperX<MusicDO> {

    default PageResult<MusicDO> selectPage(MusicPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MusicDO>()
                .likeIfPresent(MusicDO::getTitle, reqVO.getTitle())
                .likeIfPresent(MusicDO::getArtist, reqVO.getArtist())
                .eqIfPresent(MusicDO::getIsVisible, reqVO.getIsVisible())
                .orderByAsc(MusicDO::getSort)
                .orderByDesc(MusicDO::getId));
    }

    /**
     * 查询公开可见的音乐列表（按 sort 升序）
     */
    default List<MusicDO> selectPublicList() {
        return selectList(new LambdaQueryWrapperX<MusicDO>()
                .eq(MusicDO::getIsVisible, 1)
                .orderByAsc(MusicDO::getSort)
                .orderByDesc(MusicDO::getId));
    }

}
