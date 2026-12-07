package com.junan.boot.module.music.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 音乐 DO
 * 平移自旧 Music 实体
 */
@TableName("junan_music")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MusicDO extends BaseDO {

    @TableId
    private Long id;

    /** 音乐标题 */
    private String title;
    /** 作者 */
    private String artist;
    /** 时长，单位：秒 */
    private Integer duration;
    /** 封面图片 URL */
    private String coverImage;
    /** 音频文件 URL */
    private String musicUrl;
    /** 歌词文件 URL */
    private String lyricUrl;
    /** 是否有歌词：0-否 1-是 */
    private Integer hasLyric;
    /** 歌词类型：lrc/json/txt */
    private String lyricType;
    /** 排序，越小越靠前 */
    private Integer sort;
    /** 是否可见：0-否 1-是 */
    private Integer isVisible;

}
