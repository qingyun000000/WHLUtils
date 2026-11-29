package cn.whl.payutils.alipay.payByMch.vo;

import cn.whl.payutils.alipay.vo.AliPayOut;
import cn.whl.payutils.common.PayByMchOut;

/**
 * 支付宝商家转账返回参数封装
 *
 * @author wuhailong
 */
public class AliPayPayByMchOut extends AliPayOut implements PayByMchOut {

    private String outBizNo;        //商户转账唯一订单号

    private String orderId;         //支付宝转账订单号

    private String payFundOrderId;  //支付宝资金订单号

    private String status;          //转账状态

    private String transDate;       //转账时间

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

    public String getTransDate() {
        return transDate;
    }

    public void setTransDate(String transDate) {
        this.transDate = transDate;
    }

    public String getResultJson() {
        return resultJson;
    }

    public void setResultJson(String resultJson) {
        this.resultJson = resultJson;
    }
}
