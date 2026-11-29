package cn.whl.payutils.wechatPay.pay;

import cn.whl.payutils.common.pay.PayNotifyResult;
import cn.whl.payutils.wechatPay.vo.WeChatNotifyResult;
import java.math.BigDecimal;

/**
 * 微信支付结果回调处理结果
 *
 * @author wuhailong
 */
public class WeChatPayNotifyResult extends WeChatNotifyResult implements PayNotifyResult {

    private String tradeNo;

    private String outTradeNo;

    private BigDecimal payAmt;

    private String payer;

    private String attach;

    private String bankType;

    private BigDecimal cashFee;

    private String feeType;

    private String openId;

    private String timeEnd;

    private String tradeType;

    private String isSubscribe;

    private BigDecimal totalFee;

    @Override
    public String getTradeNo() {
        return tradeNo;
    }

    @Override
    public void setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
    }

    @Override
    public String getOutTradeNo() {
        return outTradeNo;
    }

    @Override
    public void setOutTradeNo(String outTradeNo) {
        this.outTradeNo = outTradeNo;
    }

    @Override
    public BigDecimal getPayAmt() {
        return payAmt;
    }

    @Override
    public void setPayAmt(BigDecimal payAmt) {
        this.payAmt = payAmt;
    }

    @Override
    public String getPayer() {
        return payer;
    }

    @Override
    public void setPayer(String payer) {
        this.payer = payer;
    }

    public String getAttach() {
        return attach;
    }

    public void setAttach(String attach) {
        this.attach = attach;
    }

    public String getBankType() {
        return bankType;
    }

    public void setBankType(String bankType) {
        this.bankType = bankType;
    }

    public BigDecimal getCashFee() {
        return cashFee;
    }

    public void setCashFee(BigDecimal cashFee) {
        this.cashFee = cashFee;
    }

    public String getFeeType() {
        return feeType;
    }

    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public String getTimeEnd() {
        return timeEnd;
    }

    public void setTimeEnd(String timeEnd) {
        this.timeEnd = timeEnd;
    }

    public String getTradeType() {
        return tradeType;
    }

    public void setTradeType(String tradeType) {
        this.tradeType = tradeType;
    }

    public String getIsSubscribe() {
        return isSubscribe;
    }

    public void setIsSubscribe(String isSubscribe) {
        this.isSubscribe = isSubscribe;
    }

    public BigDecimal getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(BigDecimal totalFee) {
        this.totalFee = totalFee;
    }
}
