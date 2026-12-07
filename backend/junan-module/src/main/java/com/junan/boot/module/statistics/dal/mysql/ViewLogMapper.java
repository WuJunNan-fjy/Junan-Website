package com.junan.boot.module.statistics.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.statistics.controller.admin.vo.ArticleViewTopVO;
import com.junan.boot.module.statistics.controller.admin.vo.DailyViewCountVO;
import com.junan.boot.module.statistics.controller.admin.vo.ViewLogPageReqVO;
import com.junan.boot.module.statistics.dal.dataobject.ViewLogDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 浏览日志 Mapper
 *
 * 报表类查询（跨表统计）统一收敛在本 Mapper，使用 @Select 原生 SQL（注意需手写 deleted = 0）
 */
@Mapper
public interface ViewLogMapper extends BaseMapperX<ViewLogDO> {

    default PageResult<ViewLogDO> selectPage(ViewLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ViewLogDO>()
                .likeIfPresent(ViewLogDO::getPagePath, reqVO.getPagePath())
                .betweenIfPresent(ViewLogDO::getCreateTime, reqVO.getBeginTime(), reqVO.getEndTime())
                .orderByDesc(ViewLogDO::getId));
    }

    /**
     * 统计指定时间范围内的浏览量
     */
    default Long selectCountSince(LocalDateTime begin) {
        return selectCount(new LambdaQueryWrapperX<ViewLogDO>()
                .ge(ViewLogDO::getCreateTime, begin));
    }

    /**
     * 查询指定时间范围内的每日 PV（按日期 GROUP BY）
     */
    @Select("SELECT DATE(create_time) AS date, COUNT(*) AS count FROM junan_view_log " +
            "WHERE create_time >= #{begin} AND create_time < #{end} AND deleted = 0 " +
            "GROUP BY DATE(create_time) ORDER BY date ASC")
    List<DailyViewCountVO> selectDailyViewCount(@Param("begin") LocalDateTime begin, @Param("end") LocalDateTime end);

    /**
     * 查询指定时间之后的全部归属地（供省份分布聚合，避免全表拉取）
     */
    @Select("SELECT address FROM junan_view_log WHERE create_time >= #{begin} AND deleted = 0 LIMIT 50000")
    List<String> selectAddressListSince(@Param("begin") LocalDateTime begin);

    /**
     * 文章总浏览量（junan_article.view_count 求和）
     */
    @Select("SELECT IFNULL(SUM(view_count), 0) FROM junan_article WHERE deleted = 0")
    Long selectTotalArticleViewCount();

    /**
     * 文章浏览量排行（按 view_count 倒序取前 limit 篇已发布文章）
     */
    @Select("SELECT id, title, view_count AS viewCount FROM junan_article " +
            "WHERE deleted = 0 AND is_published = 1 ORDER BY view_count DESC LIMIT #{limit}")
    List<ArticleViewTopVO> selectArticleViewTop(@Param("limit") int limit);

}
