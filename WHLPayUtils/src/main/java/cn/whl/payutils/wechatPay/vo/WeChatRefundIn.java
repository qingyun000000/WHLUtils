package cn.whl.payutils.wechatPay.refund;

import cn.whl.payutils.common.refund.RefundIn;
import cn.whl.payutils.wechatPay.vo.WeChatIn;
import java.math.BigDecimal;

/**
 * 微信退款传入参数
 *
 * @author wuhailong
 */
public class WeChatRefundIn extends WeChatIn implements RefundIn {

    /**
     * 微信订单号，与商户订单号二选一
     */
    private String transactionId;

    /**
     * 商户订单号，与微信订单号二选一
     */
    private String outTradeNo;

    /**
     * 商户退款单号，必填
     */
    private String outRefundNo;

    /**
     * 订单总金额，单位：元
     */
    private BigDecimal totalFee;

    /**
     * 退款金额，单位：元
     */
    private BigDecimal refundFee;

    private String refundFeeType = "CNY";

    private String refundDesc;

    private String refundAccount;

    /**
     * 退款结果回调地址
     */
    private String notifyUrl;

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

    public BigDecimal getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(BigDecimal totalFee) {
        this.totalFee = totalFee;
    }

    public BigDecimal getRefundFee() {
        return refundFee;
    }

    public void setRefundFee(BigDecimal refundFee) {
        this.refundFee = refundFee;
    }

    public String getRefundFeeType() {
        return refundFeeType;
    }

    public void setRefundFeeType(String refundFeeType) {
        this.refundFeeType = refundFeeType;
    }

    public String getRefundDesc() {
        return refundDesc;
    }

    public void setRefundDesc(String refundDesc) {
        this.refundDesc = refundDesc;
    }

    public String getRefundAccount() {
        return refundAccount;
    }

    public void setRefundAccount(String refundAccount) {
        this.refundAccount = refundAccount;
    }

    public String getNotifyUrl() {
        return notifyUrl;
    }

    public void setNotifyUrl(String notifyUrl) {
        this.notifyUrl = notifyUrl;
    }
}
