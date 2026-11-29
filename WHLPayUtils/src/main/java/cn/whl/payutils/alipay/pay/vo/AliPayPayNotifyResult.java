package cn.whl.payutils.alipay.pay.vo;

import cn.whl.payutils.alipay.vo.AliPayNotifyResult;
import java.math.BigDecimal;
import cn.whl.payutils.common.pay.PayNotifyResult;

/**
 * 阿里支付支付回调结果参数封装
 * @author wuhailong
 */
public class AliPayPayNotifyResult extends AliPayNotifyResult implements PayNotifyResult{
    
    private String tradeNo; 
    
    private String outTradeNo;
    
    private BigDecimal payAmt;
    
    private String payer;
    
    private String tradeStatus;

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

    public String getTradeStatus() {
        return tradeStatus;
    }

    public void setTradeStatus(String tradeStatus) {
        this.tradeStatus = tradeStatus;
    }
    
}
