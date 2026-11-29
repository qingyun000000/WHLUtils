package cn.whl.payutils.wechatPay.refund;

import cn.whl.payutils.common.refund.RefundQueryOut;
import cn.whl.payutils.wechatPay.vo.WeChatOut;
import java.math.BigDecimal;
import java.util.List;

/**
 * 微信退款查询返回参数
 *
 * @author wuhailong
 */
public class WeChatRefundQueryOut extends WeChatOut implements RefundQueryOut {

    private String transactionId;

    private String outTradeNo;

    private BigDecimal totalFee;

    private Integer refundCount;

    private List<WeChatRefundDetail> refunds;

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

    public BigDecimal getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(BigDecimal totalFee) {
        this.totalFee = totalFee;
    }

    public Integer getRefundCount() {
        return refundCount;
    }

    public void setRefundCount(Integer refundCount) {
        this.refundCount = refundCount;
    }

    public List<WeChatRefundDetail> getRefunds() {
        return refunds;
    }

    public void setRefunds(List<WeChatRefundDetail> refunds) {
        this.refunds = refunds;
    }
}
