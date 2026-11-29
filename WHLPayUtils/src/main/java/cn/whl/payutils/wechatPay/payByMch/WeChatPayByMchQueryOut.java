package cn.whl.payutils.wechatPay.payByMch;

import cn.whl.payutils.common.PayByMchQueryOut;
import cn.whl.payutils.wechatPay.vo.WeChatOut;
import java.math.BigDecimal;

/**
 * 微信企业付款查询返回参数
 *
 * @author wuhailong
 */
public class WeChatPayByMchQueryOut extends WeChatOut implements PayByMchQueryOut {

    private String partnerTradeNo;

    private String detailId;

    /**
     * SUCCESS、FAILED、PROCESSING
     */
    private String status;

    private String reason;

    private String openId;

    private String transferName;

    private BigDecimal paymentAmount;

    private String transferTime;

    private String desc;

    public String getPartnerTradeNo() {
        return partnerTradeNo;
    }

    public void setPartnerTradeNo(String partnerTradeNo) {
        this.partnerTradeNo = partnerTradeNo;
    }

    public String getDetailId() {
        return detailId;
    }

    public void setDetailId(String detailId) {
        this.detailId = detailId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public String getTransferName() {
        return transferName;
    }

    public void setTransferName(String transferName) {
        this.transferName = transferName;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getTransferTime() {
        return transferTime;
    }

    public void setTransferTime(String transferTime) {
        this.transferTime = transferTime;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
