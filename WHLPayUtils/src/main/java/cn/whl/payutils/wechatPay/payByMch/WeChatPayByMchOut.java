package cn.whl.payutils.wechatPay.payByMch;

import cn.whl.payutils.common.PayByMchOut;
import cn.whl.payutils.wechatPay.vo.WeChatOut;

/**
 * 微信企业付款返回参数
 *
 * @author wuhailong
 */
public class WeChatPayByMchOut extends WeChatOut implements PayByMchOut {

    private String partnerTradeNo;

    private String paymentNo;

    private String paymentTime;

    public String getPartnerTradeNo() {
        return partnerTradeNo;
    }

    public void setPartnerTradeNo(String partnerTradeNo) {
        this.partnerTradeNo = partnerTradeNo;
    }

    public String getPaymentNo() {
        return paymentNo;
    }

    public void setPaymentNo(String paymentNo) {
        this.paymentNo = paymentNo;
    }

    public String getPaymentTime() {
        return paymentTime;
    }

    public void setPaymentTime(String paymentTime) {
        this.paymentTime = paymentTime;
    }
}
