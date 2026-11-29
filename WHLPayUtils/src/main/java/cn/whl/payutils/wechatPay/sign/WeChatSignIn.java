package cn.whl.payutils.wechatPay.sign;

import cn.whl.payutils.common.sign.SignIn;
import cn.whl.payutils.wechatPay.vo.WeChatIn;

/**
 * 微信委托代扣预签约传入参数
 *
 * @author wuhailong
 */
public class WeChatSignIn extends WeChatIn implements SignIn {

    /**
     * 商户签约协议号
     */
    private String contractCode;

    /**
     * 协议模板 ID
     */
    private String planId;

    /**
     * 请求序列号，为空时自动生成
     */
    private String requestSerial;

    /**
     * 用户在商户侧的账号，用于签约页面展示
     */
    private String contractDisplayAccount;

    /**
     * 签约结果回调地址
     */
    private String notifyUrl;

    private String version = "1.0";

    /**
     * 时间戳，为空时取当前时间
     */
    private String timestamp;

    /**
     * 用户客户端 IP
     */
    private String clientIp;

    /**
     * 签约完成后的跳转地址
     */
    private String returnUrl;

    /**
     * 扩展信息，JSON
     */
    private String contractExt;

    public String getContractCode() {
        return contractCode;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getRequestSerial() {
        return requestSerial;
    }

    public void setRequestSerial(String requestSerial) {
        this.requestSerial = requestSerial;
    }

    public String getContractDisplayAccount() {
        return contractDisplayAccount;
    }

    public void setContractDisplayAccount(String contractDisplayAccount) {
        this.contractDisplayAccount = contractDisplayAccount;
    }

    public String getNotifyUrl() {
        return notifyUrl;
    }

    public void setNotifyUrl(String notifyUrl) {
        this.notifyUrl = notifyUrl;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getClientIp() {
        return clientIp;
    }

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }

    public String getReturnUrl() {
        return returnUrl;
    }

    public void setReturnUrl(String returnUrl) {
        this.returnUrl = returnUrl;
    }

    public String getContractExt() {
        return contractExt;
    }

    public void setContractExt(String contractExt) {
        this.contractExt = contractExt;
    }
}
