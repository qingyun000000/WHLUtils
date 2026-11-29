package cn.whl.payutils.wechatPay.vo;

import cn.whl.payutils.wechatPay.utils.SignType;

/**
 * 微信支付传入参数公共部分
 *
 * @author wuhailong
 */
public class WeChatIn extends WeChat {

    private String appId;

    private String mchId;

    /**
     * API 密钥（签名用）
     */
    private String key;

    /**
     * 微信支付网关地址，可按需覆盖
     */
    private String gatewayUrl = "https://api.mch.weixin.qq.com";

    /**
     * 商户 API 证书（PKCS12），退款、企业付款等接口要求
     */
    private String certPath;

    /**
     * 证书密码，默认与商户号相同
     */
    private String certPassword;

    /**
     * 签名类型：MD5 或 HMAC-SHA256
     */
    private String signType = "MD5";

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getMchId() {
        return mchId;
    }

    public void setMchId(String mchId) {
        this.mchId = mchId;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getGatewayUrl() {
        return gatewayUrl;
    }

    public void setGatewayUrl(String gatewayUrl) {
        this.gatewayUrl = gatewayUrl;
    }

    public String getCertPath() {
        return certPath;
    }

    public void setCertPath(String certPath) {
        this.certPath = certPath;
    }

    public String getCertPassword() {
        return certPassword;
    }

    public void setCertPassword(String certPassword) {
        this.certPassword = certPassword;
    }

    public String getSignType() {
        return signType;
    }

    public void setSignType(String signType) {
        this.signType = signType;
    }

    /**
     * 证书密码，未设置时使用商户号
     */
    public String getEffectiveCertPassword() {
        if (certPassword == null || certPassword.isEmpty()) {
            return mchId;
        }
        return certPassword;
    }

    /**
     * 签名类型枚举
     */
    public SignType getSignTypeEnum() {
        if (signType != null && SignType.HMACSHA256.name().equalsIgnoreCase(signType.replace("-", ""))) {
            return SignType.HMACSHA256;
        }
        return SignType.MD5;
    }

    /**
     * 网关地址，去掉末尾斜杠
     */
    public String getEffectiveGatewayUrl() {
        if (gatewayUrl == null || gatewayUrl.trim().isEmpty()) {
            return "https://api.mch.weixin.qq.com";
        }
        return gatewayUrl.endsWith("/") ? gatewayUrl.substring(0, gatewayUrl.length() - 1) : gatewayUrl;
    }
}
