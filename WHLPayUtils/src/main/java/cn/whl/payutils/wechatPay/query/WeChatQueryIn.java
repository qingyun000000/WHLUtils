package cn.whl.payutils.wechatPay.query;

import cn.whl.payutils.common.QueryIn;
import cn.whl.payutils.wechatPay.vo.WeChatIn;

/**
 * 微信订单查询传入参数
 *
 * @author wuhailong
 */
public class WeChatQueryIn extends WeChatIn implements QueryIn {

    /**
     * 商户订单号，与微信订单号二选一
     */
    private String outTradeNo;

    /**
     * 微信订单号，与商户订单号二选一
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
