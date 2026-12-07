package com.junan.boot.module.statistics.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Validator;
import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.StrUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.framework.common.util.servlet.ServletUtils;
import com.junan.boot.framework.ip.core.Area;
import com.junan.boot.framework.ip.core.utils.AreaUtils;
import com.junan.boot.framework.ip.core.utils.IPUtils;
import com.junan.boot.module.message.util.UserAgentUtils;
import com.junan.boot.module.statistics.controller.admin.vo.ViewLogPageReqVO;
import com.junan.boot.module.statistics.controller.admin.vo.ViewLogRespVO;
import com.junan.boot.module.statistics.controller.app.vo.ViewLogTrackReqVO;
import com.junan.boot.module.statistics.dal.dataobject.ViewLogDO;
import com.junan.boot.module.statistics.dal.mysql.ViewLogMapper;
import com.junan.boot.module.statistics.service.ViewLogService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.module.statistics.enums.ErrorCodeConstants.VIEW_LOG_NOT_EXISTS;
import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;

@Slf4j
@Service
@Validated
public class ViewLogServiceImpl implements ViewLogService {

    @Resource
    private ViewLogMapper viewLogMapper;

    @Override
    public Long trackViewLog(ViewLogTrackReqVO reqVO) {
        ViewLogDO viewLog = ViewLogDO.builder()
                .pagePath(reqVO.getPagePath())
                .pageTitle(reqVO.getPageTitle())
                .referer(reqVO.getReferer())
                .build();
        String ip = ServletUtils.getClientIP();
        viewLog.setIp(ip);
        // 解析 IP 归属地（公网 IPv4 才可解析，失败不影响记录）
        viewLog.setAddress(getAddress(ip));
        String ua = ServletUtils.getUserAgent();
        if (StrUtil.isNotBlank(ua)) {
            viewLog.setOs(UserAgentUtils.getOs(ua));
            viewLog.setBrowser(UserAgentUtils.getBrowser(ua));
        }
        viewLogMapper.insert(viewLog);
        return viewLog.getId();
    }

    @Override
    public PageResult<ViewLogRespVO> getViewLogPage(ViewLogPageReqVO pageReqVO) {
        PageResult<ViewLogDO> pageResult = viewLogMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, ViewLogRespVO.class);
    }

    @Override
    public void deleteViewLog(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        List<ViewLogDO> viewLogs = viewLogMapper.selectByIds(ids);
        if (CollUtil.isEmpty(viewLogs) || viewLogs.size() != ids.size()) {
            throw exception(VIEW_LOG_NOT_EXISTS);
        }
        viewLogMapper.deleteByIds(ids);
    }

    /**
     * 解析 IP 归属地；内网/非法 IP 或解析异常时返回空
     */
    private String getAddress(String ip) {
        if (StrUtil.isBlank(ip) || !Validator.isIpv4(ip) || NetUtil.isInnerIP(ip)) {
            return null;
        }
        try {
            Area area = IPUtils.getArea(ip);
            return area == null ? null : AreaUtils.format(area.getId());
        } catch (Exception e) {
            log.warn("[getAddress][IP({}) 归属地解析失败: {}]", ip, e.getMessage());
            return null;
        }
    }

}
