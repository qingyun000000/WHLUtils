package cn.whl.payutils.alipay.vo;

import java.util.Map;

/**
 * alipay异步回调参数 公共参数部分
 *
 * @author wuhailong
 */
public class AliPayNotifyIn extends AliPayIn {

    private String notify_time;

    private String notify_type;

    private String notify_id;

    private String app_id;

    private String charset;

    private String version;

    private String sign_type;

    private String sign;

    /**
     * 原始回调参数，验签时使用。处理回调时应把 request 中的全部参数放入该 Map。
     */
    private Map<String, String> params;

    public String getNotify_time() {
        return notify_time;
    }

    public void setNotify_time(String notify_time) {
        this.notify_time = notify_time;
    }

    public String getNotify_type() {
        return notify_type;
    }

    public void setNotify_type(String notify_type) {
        this.notify_type = notify_type;
    }

    public String getNotify_id() {
        return notify_id;
    }

    public void setNotify_id(String notify_id) {
        this.notify_id = notify_id;
    }

    public String getApp_id() {
        return app_id;
    }

    public void setApp_id(String app_id) {
        this.app_id = app_id;
    }

    public String getCharset() {
        return charset;
    }

    public void setCharset(String charset) {
        this.charset = charset;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getSign_type() {
        return sign_type;
    }

    public void setSign_type(String sign_type) {
        this.sign_type = sign_type;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public Map<String, String> getParams() {
        return params;
    }

    public void setParams(Map<String, String> params) {
        this.params = params;
    }
}
