package cn.whl.payutils.wechatPay.create;

import cn.whl.payutils.common.create.CreateOut;
import cn.whl.payutils.wechatPay.vo.WeChatOut;
import java.util.Map;

/**
 * 微信支付统一下单返回参数
 *
 * @author wuhailong
 */
public class WeChatCrateOut extends WeChatOut implements CreateOut {

    private String tradeType;

    private String prepayId;

    /**
     * NATIVE 支付二维码链接
     */
    private String codeUrl;

    /**
     * MWEB 支付跳转链接
     */
    private String mwebUrl;

    private String outTradeNo;

    private String deviceInfo;

    /**
     * JSAPI / APP 调起支付所需参数（已签名）
     */
    private Map<String, String> payParams;

    public String getTradeType() {
        return tradeType;
    }

    public void setTradeType(String tradeType) {
        this.tradeType = tradeType;
    }

    public String getPrepayId() {
        return prepayId;
    }

    public void setPrepayId(String prepayId) {
        this.prepayId = prepayId;
    }

    public String getCodeUrl() {
        return codeUrl;
    }

    public void setCodeUrl(String codeUrl) {
        this.codeUrl = codeUrl;
    }

    public String getMwebUrl() {
        return mwebUrl;
    }

    public void setMwebUrl(String mwebUrl) {
        this.mwebUrl = mwebUrl;
    }

    public String getOutTradeNo() {
        return outTradeNo;
    }

    public void setOutTradeNo(String outTradeNo) {
        this.outTradeNo = outTradeNo;
    }

    public String getDeviceInfo() {
        return deviceInfo;
    }

    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public Map<String, String> getPayParams() {
        return payParams;
    }

    public void setPayParams(Map<String, String> payParams) {
        this.payParams = payParams;
    }
}
