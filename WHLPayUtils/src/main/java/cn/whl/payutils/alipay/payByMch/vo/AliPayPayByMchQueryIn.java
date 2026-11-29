package cn.whl.payutils.alipay.payByMch.vo;

import cn.whl.payutils.alipay.vo.AliPayIn;
import cn.whl.payutils.common.PayByMchQueryIn;

/**
 * 支付宝商家转账查询传入参数封装
 *
 * @author wuhailong
 */
public class AliPayPayByMchQueryIn extends AliPayIn implements PayByMchQueryIn {

    private String outBizNo;        //商户转账唯一订单号

    private String orderId;         //支付宝转账订单号

    private String payFundOrderId;  //支付宝资金订单号

    private String productCode;     //业务产品码

    private String bizScene;        //业务场景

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

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getBizScene() {
        return bizScene;
    }

    public void setBizScene(String bizScene) {
        this.bizScene = bizScene;
    }
}
