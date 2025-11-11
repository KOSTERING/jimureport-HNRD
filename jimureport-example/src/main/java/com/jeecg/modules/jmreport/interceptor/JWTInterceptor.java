package com.jeecg.modules.jmreport.interceptor;

/** jwt 权限校验拦截校验
 * @BelongsProject pes-proxy
 * @BelongsPackage com.seeyii.base.interceptor
 * @Author hekf
 * @Date 2022/8/29 20:57
 * @Version 1.0
 */

import cn.hutool.core.util.StrUtil;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.jeecg.modules.jmreport.common.exception.IframeTokenException;
import com.jeecg.modules.jmreport.common.jwt.JWTUtils;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.util.Map;

/** jwt 权限检验
 * @BelongsProject qyhx-sso
 * @BelongsPackage com.seeyii.base.interceptor
 * @Author hekf
 * @Date 2023/7/20 10:58
 * @Version 1.0
 */
public class JWTInterceptor implements HandlerInterceptor {

    private static Logger logger = LoggerFactory.getLogger(JWTInterceptor.class);



    @SneakyThrows
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        //获取请求头中的token
        String iframeToken = request.getHeader("iframe-token");
        if (StrUtil.isEmpty(iframeToken)) {
            throw new IframeTokenException();
        }
        DecodedJWT djwt = JWTUtils.getToken(iframeToken);
        String channel = djwt.getClaim("channel").asString();
        String expires = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(djwt.getExpiresAt().getTime());
        String url = request.getRequestURI();
        String mehtod = request.getMethod();
        logger.info("渠道：{}" , channel);
        logger.info("过期时间：{}" , expires);
        logger.info("请求路径：{}" , url);

        return true;
    }

}

