package com.jeecg.modules;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDateTime;

/**
 * 积木报表独立服务启动类
 */
@SpringBootApplication(scanBasePackages = {"org.jeecg", "com.jeecg"})
@EnableAutoConfiguration(exclude={MongoAutoConfiguration.class})
@Slf4j
public class JimuReportApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext application = SpringApplication.run(JimuReportApplication.class, args);
        Environment env = application.getEnvironment();
        String port = env.getProperty("server.port");
        String path = env.containsProperty("server.servlet.context-path")?env.getProperty("server.servlet.context-path"):"";
        String currentEncoding = System.getProperty("file.encoding", "UTF-8");
        if(!currentEncoding.equalsIgnoreCase("UTF-8")){
            // 默认编码不是UTF-8设置为UTF-8
            System.setProperty("file.encoding", "UTF-8");
        }
        System.out.println("\n----------------------------------------------------------\n\t" +
                "JimuReport 积木报表平台 is running!  Access URL:\n\t" +
                "报表工作台: \t\thttp://localhost:" + port + path + "/jmreport/list\n\t" +
                "BI大屏工作台: \t\thttp://localhost:" + port + path + "/drag/list\n\t" +
                "----------------------------------------------------------");
    }

    @Bean
    public ApplicationRunner databaseConnectivityChecker(Environment env) {
        return args -> {
            String url = env.getProperty("spring.datasource.url");
            String username = env.getProperty("spring.datasource.username");
            String password = env.getProperty("spring.datasource.password");
            String[] profiles = env.getActiveProfiles();
            String activeEnv = profiles.length > 0 ? String.join(",", profiles) : "default";

            log.info("🛰️ 启动数据库连接检测线程...");
            log.info("🌱 当前运行环境: {}", activeEnv);
            log.info("📡 JDBC URL: {}", url);
            log.info("👤 用户: {}", username);
            log.info("---------------------------------------------");

            new Thread(() -> {
                boolean lastStatus = false;
                while (true) {
                    try (Connection conn = DriverManager.getConnection(url, username, password)) {
                        if (!conn.isClosed() && !lastStatus) {
                            log.info("[{}] ({}) ✅ 数据库连接成功: {}", LocalDateTime.now(), activeEnv, url);
                            lastStatus = true;
                        }
                    } catch (SQLException e) {
                        if (lastStatus) {
                            log.error("[{}] ({}) ❌ 数据库连接中断，原因：{}", LocalDateTime.now(), activeEnv, e.getMessage());
                        } else {
                            log.warn("[{}] ({}) ❌ 数据库不可用，原因：{}", LocalDateTime.now(), activeEnv, e.getMessage());
                        }
                        lastStatus = false;
                    }

                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        log.error("⚠️ 检测线程中断：{}", e.getMessage());
                        break;
                    }
                }
            }, "DB-Connection-Monitor").start();
        };
    }

}
