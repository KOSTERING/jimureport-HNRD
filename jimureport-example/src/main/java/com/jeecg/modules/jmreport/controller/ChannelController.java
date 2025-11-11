package com.jeecg.modules.jmreport.controller;

import cn.hutool.core.util.StrUtil;
import com.jeecg.modules.jmreport.common.jwt.JWTUtils;
import com.jeecg.modules.jmreport.common.response.ResponseData;
import com.jeecg.modules.jmreport.common.response.ResultCode;
import com.jeecg.modules.jmreport.common.response.ResultGenerator;
import com.jeecg.modules.jmreport.common.rsa.RSAUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 积木报表-设置默认首页跳转
 */
@RestController
@RequestMapping("/channel")
public class ChannelController {
    private Logger logger = LoggerFactory.getLogger(ChannelController.class);

    @Autowired
    ResultGenerator resultGenerator;



    /**
     * channel 渠道号
     * ciphertext 加密后的渠道密文
     *
     * @return
     */
    @PostMapping(value = "/auth/getJimuIframeToken")
    public ResponseData getAuthChannelToken(String channel, String ciphertext){
        if (StrUtil.isEmpty(channel) || StrUtil.isEmpty(ciphertext) ) {
            return resultGenerator.freeResult(ResultCode.CHANNEL_PARAMS_IS_NOT_FOUND,"缺少渠道号入参");
        }
        // 根据传入的渠道号查询相应渠道信息
        /*Map dataMap = authService.queryChannel(channel);
        if(dataMap == null) {
            return resultGenerator.freeResult(ResultCode.SUCCESS, "没有相应渠道信息，请确认。");
        }
        // 对相应渠道号进行加密对比、校验
        String channelDe = RSAUtil.decrypt(ciphertext, dataMap.get("privateKey").toString());
        if(!channelDe.equals(channel)) {
            return resultGenerator.freeResult(ResultCode.SUCCESS, "校验失败");
        }*/

        // 目前先写代码里，后续调整写入表中
        if(!"hnrd".equals(channel)){
            return resultGenerator.freeResult(ResultCode.CHANNEL_IS_NOT_FOUND, "没有查询到相应渠道号信息");
        }
        String privateKey = "MIIBVQIBADANBgkqhkiG9w0BAQEFAASCAT8wggE7AgEAAkEA2kuoibGlx4azjHgLX0u5sGdoFKOsNgQrYHYJkpoBeDdBVDljfmtgBaciTd3+DjYlNITRgS22Z0qMZuiDZUI/2wIDAQABAkAa1xaf54HUqJFHAjOTwgHQ2MYJU56G/bg/ogPHTLxFhXt430g4+dj5/Qm8UA7zBLFYM0IFQOQnTLZhmaRzsTTBAiEA3dkuR/v6rrY9VtdpX+IG0AEIcdakj5mNhQpbweh7+jECIQD75nbmINdv7vXH3JHekTlMBeizhZcmKYZ1Zteqwu7LywIgcoqIf7gU1RHYl7a+fDfqBokSAByveEjyrYcMmxBaunECIQDKXQ39uDp6oMTwh6Dj5VTbXw/fUJ3puYhcPn9ZnnpKWwIhAMnoKkoAD7LcqMwIw4CL1HpwCo65cGrgbORCsU9Eyajd";
        String channelDe = RSAUtil.decrypt(ciphertext, privateKey);
        if(!channelDe.equals(channel)) {
            return resultGenerator.freeResult(ResultCode.CHANNEL_VERIFY_ERROR, "渠道号信息校验错误");
        }

        // 发放token
        Map<String, String> map = new HashMap<>();
        map.put("channel", channel);
        String token = JWTUtils.getToken(map);
        map.put("iframe-token",token); //成功返回token信息

        return resultGenerator.successResult(map);
    }

}