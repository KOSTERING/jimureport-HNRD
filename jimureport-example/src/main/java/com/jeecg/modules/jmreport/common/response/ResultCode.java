package com.jeecg.modules.jmreport.common.response;

import java.text.SimpleDateFormat;
import java.util.Date;

public enum ResultCode {

    /* 成功 */
    SUCCESS("200", "Success"),
    /* 失败 */
    FAIL("500", "Fail"),

    /* 参考HTTP状态码 */
    REQUEST_PARAMS_NOT_FOUND("201", "Request Params Not Found"), //缺少请求入参
    CHANNEL_PARAMS_IS_NOT_FOUND("301", "Channel Param Is Not Found"), // 缺少渠道号入参
    CHANNEL_IS_NOT_FOUND("302", "Channel Is Not Found"), // 没有查询到相应渠道号信息
    CHANNEL_VERIFY_ERROR("303", "Channel Verify Error"), // 渠道号信息校验错误

    IFRAME_TOKEN_IS_NOT_FOUND("304", "Iframe Token Is Not Found"), // 缺少iframe token入参

    JWT_TOKEN_EXPIRED("701", "JWT Token Expired "),
    JWT_SIGNATURE_VERIFICATION("702", "JWT Signature Verification "),
    JWT_ALGORITHM_MISMATCH("703", "JWT Algorithm Mismatch "),
    JWT_DECODE_EXCEPTION("704", "JWT Decode Exception "),
    JWT_TOKEN_BLACKLIST_EXCEPTION("704", "Token blacklist Exception "),
    ;


    private String code;
    private String message;
    private String time;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTime() {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
    }

    public void setTime(String time) {
        this.time = time;
    }

    ResultCode(String code, String message) {
        this.code = code;
        this.message = message;
    }



}
