package com.junan.boot.module.message.util;

import cn.hutool.core.util.StrUtil;

public class UserAgentUtils {

    public static String getOs(String userAgent) {
        if (StrUtil.containsIgnoreCase(userAgent, "windows")) {
            return "Windows";
        } else if (StrUtil.containsIgnoreCase(userAgent, "mac os")) {
            return "Mac OS";
        } else if (StrUtil.containsIgnoreCase(userAgent, "android")) {
            return "Android";
        } else if (StrUtil.containsIgnoreCase(userAgent, "iphone") || StrUtil.containsIgnoreCase(userAgent, "ipad")) {
            return "iOS";
        } else if (StrUtil.containsIgnoreCase(userAgent, "linux")) {
            return "Linux";
        }
        return "Other";
    }

    public static String getBrowser(String userAgent) {
        if (StrUtil.containsIgnoreCase(userAgent, "edg")) {
            return "Edge";
        } else if (StrUtil.containsIgnoreCase(userAgent, "chrome")) {
            return "Chrome";
        } else if (StrUtil.containsIgnoreCase(userAgent, "firefox")) {
            return "Firefox";
        } else if (StrUtil.containsIgnoreCase(userAgent, "safari")) {
            return "Safari";
        } else if (StrUtil.containsIgnoreCase(userAgent, "opera")) {
            return "Opera";
        }
        return "Other";
    }

}
