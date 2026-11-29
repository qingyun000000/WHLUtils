package cn.whl.payutils.wechatPay.refund;

import cn.whl.payutils.common.RefundQueryIn;
import cn.whl.payutils.wechatPay.vo.WeChatIn;

/**
 * 微信退款查询传入参数
 *
 * @author wuhailong
 */
public class WeChatRefundQueryIn extends WeChatIn implements RefundQueryIn {

    private String transactionId;

    private String outTradeNo;

    private String outRefundNo;

    private String refundId;

    /**
     * 偏移量，默认 0
     */
    private Integer offset;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getOutTradeNo() {
        return outTradeNo;
    }

    public void setOutTradeNo(String outTradeNo) {
        this.outTradeNo = outTradeNo;
    }

    public String getOutRefundNo() {
        return outRefundNo;
    }

    public void setOutRefundNo(String outRefundNo) {
        this.outRefundNo = outRefundNo;
    }

    public String getRefundId() {
        return refundId;
    }

    public void setRefundId(String refundId) {
        this.refundId = refundId;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }
}
