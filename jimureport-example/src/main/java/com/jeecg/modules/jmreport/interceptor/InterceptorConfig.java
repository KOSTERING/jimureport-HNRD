package com.jeecg.modules.jmreport.interceptor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** jwt权限全局拦截控制
 * @BelongsProject qyhx-sso
 * @Author hekf
 * @Date 2023/7/20 10:30
 * @Version 1.0
 */
@Configuration
//@Component
public class InterceptorConfig implements WebMvcConfigurer {

    @Bean
    public JWTInterceptor jwtInterceptor() {
        return new JWTInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor())
//                .excludePathPatterns("/login/**") // 排除的路径
//                .excludePathPatterns("/auth/**")
//                .excludePathPatterns("/**")
                .addPathPatterns("/jmreport/shareView/**"); // 添加验证的路径
    }

}
