package com.junan.boot.module.statistics.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.statistics.controller.admin.vo.ViewLogPageReqVO;
import com.junan.boot.module.statistics.controller.admin.vo.ViewLogRespVO;
import com.junan.boot.module.statistics.controller.app.vo.ViewLogTrackReqVO;

import java.util.List;

/**
 * 浏览日志 Service 接口
 */
public interface ViewLogService {

    /**
     * 记录一条浏览日志（前台埋点）
     *
     * @param reqVO 埋点请求
     * @return 日志编号
     */
    Long trackViewLog(ViewLogTrackReqVO reqVO);

    /**
     * 浏览日志分页
     */
    PageResult<ViewLogRespVO> getViewLogPage(ViewLogPageReqVO pageReqVO);

    /**
     * 批量删除浏览日志
     */
    void deleteViewLog(List<Long> ids);

}
