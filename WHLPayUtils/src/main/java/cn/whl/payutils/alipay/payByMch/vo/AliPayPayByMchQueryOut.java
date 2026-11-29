package cn.whl.payutils.alipay.payByMch.vo;

import cn.whl.payutils.alipay.vo.AliPayOut;
import cn.whl.payutils.common.PayByMchQueryOut;
import java.math.BigDecimal;

/**
 * 支付宝商家转账查询返回参数封装
 *
 * @author wuhailong
 */
public class AliPayPayByMchQueryOut extends AliPayOut implements PayByMchQueryOut {

    private String outBizNo;        //商户转账唯一订单号

    private String orderId;         //支付宝转账订单号

    private String payFundOrderId;  //支付宝资金订单号

    private String status;          //转账状态

    private BigDecimal transAmount; //转账金额

    private BigDecimal orderFee;    //手续费

    private String failReason;      //失败原因

    private String errorCode;       //错误码

    private String payDate;         //支付时间

    private String arrivalTimeEnd;  //预计到账时间

    private String resultJson;      //response.body的Json串

    public String getOutBizNo() {
        return outBizNo;
    }

    public void setOutBizNo(String outBizNo) {
        this.outBizNo = outBizNo;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPayFundOrderId() {
        return payFundOrderId;
    }

    public void setPayFundOrderId(String payFundOrderId) {
        this.payFundOrderId = payFundOrderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getTransAmount() {
        return transAmount;
    }

    public void setTransAmount(BigDecimal transAmount) {
        this.transAmount = transAmount;
    }

    public BigDecimal getOrderFee() {
        return orderFee;
    }

    public void setOrderFee(BigDecimal orderFee) {
        this.orderFee = orderFee;
    }

    public String getFailReason() {
        return failReason;
    }

    public void setFailReason(String failReason) {
        this.failReason = failReason;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getPayDate() {
        return payDate;
    }

    public void setPayDate(String payDate) {
        this.payDate = payDate;
    }

    public String getArrivalTimeEnd() {
        return arrivalTimeEnd;
    }

    public void setArrivalTimeEnd(String arrivalTimeEnd) {
        this.arrivalTimeEnd = arrivalTimeEnd;
    }

    public String getResultJson() {
        return resultJson;
    }

    public void setResultJson(String resultJson) {
        this.resultJson = resultJson;
    }
}
