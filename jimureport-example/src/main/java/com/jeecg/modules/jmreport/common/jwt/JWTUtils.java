package com.jeecg.modules.jmreport.common.jwt;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

import java.util.Calendar;
import java.util.Map;

/** jwt工具类
 * @BelongsProject pes-proxy
 * @BelongsPackage com.seeyii.base.common.jtw
 * @Author hekf
 * @Date 2022/8/29 10:14
 * @Version 1.0
 */
public class JWTUtils {


    private static String SECRET = "seeyii_sz!@#$%^&*1006"; // 加密密钥
    private static int TTl = 120; // 超时时间，分钟


    /**
     * 生成token
     * @param map  //传入用户信息、payload有效载荷
     * @author hekf
     * @date 2022/8/29 19:58
     * @return 返回token
     */
    public static String getToken(Map<String,String> map){
        JWTCreator.Builder builder = JWT.create();
        map.forEach((k,v)->{
            builder.withClaim(k,v);
        });
        Calendar instance = Calendar.getInstance();
        instance.add(Calendar.MINUTE, TTl); // 两小时有效
        builder.withExpiresAt(instance.getTime());
        return builder.sign(Algorithm.HMAC256(SECRET)).toString();
    }
    /**
     * 验证token
     * @param token
     * @return
     */
    public static void verify(String token){
        JWT.require(Algorithm.HMAC256(SECRET)).build().verify(token);
    }
    /**
     * 验证token
     * @param token
     * @return
     */
//    public static DecodedJWT verify(String token) {
//        //如果有任何验证异常，此处都会抛出异常
//        return JWT.require(Algorithm.HMAC256(SECRET)).build().verify(token);
//    }

    /**
     * 获取token中payload
     * @param token
     * @return
     */
    public static DecodedJWT getToken(String token){
        return JWT.require(Algorithm.HMAC256(SECRET)).build().verify(token);
    }



}
