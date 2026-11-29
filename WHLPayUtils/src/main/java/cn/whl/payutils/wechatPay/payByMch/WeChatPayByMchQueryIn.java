package cn.whl.payutils.wechatPay.payByMch;

import cn.whl.payutils.common.PayByMchQueryIn;
import cn.whl.payutils.wechatPay.vo.WeChatIn;

/**
 * 微信企业付款查询传入参数
 *
 * @author wuhailong
 */
public class WeChatPayByMchQueryIn extends WeChatIn implements PayByMchQueryIn {

    /**
     * 商户转账单号
     */
    private String outTradeNo;

    public String getOutTradeNo() {
        return outTradeNo;
    }

    public void setOutTradeNo(String outTradeNo) {
        this.outTradeNo = outTradeNo;
    }
}
