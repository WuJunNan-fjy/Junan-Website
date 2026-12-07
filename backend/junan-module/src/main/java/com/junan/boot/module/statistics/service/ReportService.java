package com.junan.boot.module.statistics.service;

import com.junan.boot.module.statistics.controller.admin.vo.ArticleViewTopVO;
import com.junan.boot.module.statistics.controller.admin.vo.ProvinceCountVO;
import com.junan.boot.module.statistics.controller.admin.vo.ReportOverviewVO;

import java.util.List;

/**
 * 数据报表 Service 接口
 */
public interface ReportService {

    /**
     * 总览数据：文章/评论/留言计数 + 总浏览量 + 今日 PV + 近 7 天 PV 趋势
     */
    ReportOverviewVO getOverview();

    /**
     * 近 30 天 PV 按归属地省份分布
     */
    List<ProvinceCountVO> getProvinceDistribution();

    /**
     * 文章浏览量排行前 10
     */
    List<ArticleViewTopVO> getArticleViewTop10();

}
