package cn.whl.payutils.wechatPay.close;

import cn.whl.payutils.common.CloseIn;
import cn.whl.payutils.wechatPay.vo.WeChatIn;

/**
 * 微信关闭订单传入参数
 *
 * @author wuhailong
 */
public class WeChatCloseIn extends WeChatIn implements CloseIn {

    /**
     * 商户订单号，必填
     */
    private String outTradeNo;

    /**
     * 微信订单号，可选
     */
    private String transactionId;

    public String getOutTradeNo() {
        return outTradeNo;
    }

    public void setOutTradeNo(String outTradeNo) {
        this.outTradeNo = outTradeNo;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}
