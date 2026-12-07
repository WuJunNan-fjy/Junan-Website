package com.junan.boot.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目的启动类
 */
@SuppressWarnings("SpringComponentScan") // 忽略 IDEA 无法识别 ${junan.info.base-package}
@SpringBootApplication(scanBasePackages = {"${junan.info.base-package}.server", "${junan.info.base-package}.module"})
public class JunanServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(JunanServerApplication.class, args);
//        new SpringApplicationBuilder(JunanServerApplication.class)
//                .applicationStartup(new BufferingApplicationStartup(20480))
//                .run(args);
    }

}
