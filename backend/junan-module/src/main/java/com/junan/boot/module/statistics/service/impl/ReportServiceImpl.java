package com.junan.boot.module.statistics.service.impl;

import cn.hutool.core.util.StrUtil;
import com.junan.boot.module.article.dal.dataobject.ArticleDO;
import com.junan.boot.module.article.dal.mysql.ArticleCommentMapper;
import com.junan.boot.module.article.dal.mysql.ArticleMapper;
import com.junan.boot.module.message.dal.mysql.MessageMapper;
import com.junan.boot.module.statistics.controller.admin.vo.ArticleViewTopVO;
import com.junan.boot.module.statistics.controller.admin.vo.DailyViewCountVO;
import com.junan.boot.module.statistics.controller.admin.vo.ProvinceCountVO;
import com.junan.boot.module.statistics.controller.admin.vo.ReportOverviewVO;
import com.junan.boot.module.statistics.dal.mysql.ViewLogMapper;
import com.junan.boot.module.statistics.service.ReportService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@Validated
public class ReportServiceImpl implements ReportService {

    /**
     * 归属地解析失败时的省份占位名
     */
    private static final String UNKNOWN_PROVINCE = "未知";

    @Resource
    private ViewLogMapper viewLogMapper;
    @Resource
    private ArticleMapper articleMapper;
    @Resource
    private ArticleCommentMapper articleCommentMapper;
    @Resource
    private MessageMapper messageMapper;

    @Override
    public ReportOverviewVO getOverview() {
        ReportOverviewVO vo = new ReportOverviewVO();
        vo.setArticleTotalCount(articleMapper.selectCount());
        vo.setArticlePublishedCount(articleMapper.selectCount(ArticleDO::getIsPublished, 1));
        vo.setCommentTotalCount(articleCommentMapper.selectCount());
        vo.setMessageTotalCount(messageMapper.selectCount());
        vo.setTotalViewCount(viewLogMapper.selectTotalArticleViewCount());
        LocalDate today = LocalDate.now();
        vo.setTodayViewCount(viewLogMapper.selectCountSince(today.atStartOfDay()));
        vo.setViewTrend(getViewTrend(today, 7));
        return vo;
    }

    @Override
    public List<ProvinceCountVO> getProvinceDistribution() {
        LocalDateTime begin = LocalDate.now().minusDays(29).atStartOfDay();
        List<String> addresses = viewLogMapper.selectAddressListSince(begin);
        // Java 内聚合：取归属地第一段作为省份
        Map<String, Long> counter = new LinkedHashMap<>();
        for (String address : addresses) {
            String province = parseProvince(address);
            counter.merge(province, 1L, Long::sum);
        }
        List<ProvinceCountVO> result = new ArrayList<>();
        counter.forEach((province, count) -> result.add(new ProvinceCountVO(province, count)));
        result.sort((a, b) -> Long.compare(b.getCount(), a.getCount()));
        return result;
    }

    @Override
    public List<ArticleViewTopVO> getArticleViewTop10() {
        return viewLogMapper.selectArticleViewTop(10);
    }

    /**
     * 近 days 天每日 PV，缺失日期补 0
     */
    private List<DailyViewCountVO> getViewTrend(LocalDate today, int days) {
        LocalDate begin = today.minusDays(days - 1L);
        Map<LocalDate, Long> dailyMap = new LinkedHashMap<>();
        List<DailyViewCountVO> rows = viewLogMapper.selectDailyViewCount(begin.atStartOfDay(),
                today.plusDays(1).atStartOfDay());
        rows.forEach(row -> dailyMap.put(row.getDate(), row.getCount()));
        List<DailyViewCountVO> result = new ArrayList<>(days);
        for (int i = 0; i < days; i++) {
            LocalDate date = begin.plusDays(i);
            result.add(new DailyViewCountVO(date, dailyMap.getOrDefault(date, 0L)));
        }
        return result;
    }

    /**
     * 归属地形如“上海 上海市 静安区”或“美国”，取第一段作为省份；空值归入未知
     */
    private String parseProvince(String address) {
        if (StrUtil.isBlank(address)) {
            return UNKNOWN_PROVINCE;
        }
        return StrUtil.subBefore(address, " ", false);
    }

}
